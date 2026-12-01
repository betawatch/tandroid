// default package

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.ImageButton;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class oy6 extends cp {
    public mz6 E;
    public final long F;
    public long G;
    public final d1 H;
    public final oz6 f;
    public final px6 h;
    public final Context n;
    public gz6 r;
    public ArrayList s;
    public ny6 w;
    public RecyclerView x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public oy6(Context context) {
        super(r3, r0 == 0 ? lze.e(r3) : r0);
        ContextThemeWrapper a = lze.a(context, false);
        int g = lze.g(a, R.attr.mediaRouteTheme);
        this.r = gz6.c;
        this.H = new d1(this, (byte) 8);
        Context context2 = getContext();
        this.f = oz6.d(context2);
        this.h = new px6(this, (byte) 2);
        this.n = context2;
        this.F = context2.getResources().getInteger(R.integer.mr_update_routes_delay_ms);
    }

    public final void e() {
        if (this.E == null && this.y) {
            this.f.getClass();
            oz6.b();
            ArrayList arrayList = new ArrayList(oz6.c().j);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                mz6 mz6Var = (mz6) arrayList.get(i);
                if (mz6Var.d() || !mz6Var.g || !mz6Var.h(this.r)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, rx6.c);
            long uptimeMillis = SystemClock.uptimeMillis() - this.G;
            long j = this.F;
            if (uptimeMillis < j) {
                d1 d1Var = this.H;
                d1Var.removeMessages(1);
                d1Var.sendMessageAtTime(d1Var.obtainMessage(1, arrayList), this.G + j);
            } else {
                this.G = SystemClock.uptimeMillis();
                this.s.clear();
                this.s.addAll(arrayList);
                this.w.D();
            }
        }
    }

    public final void f(gz6 gz6Var) {
        if (gz6Var == null) {
            te6.i("selector must not be null");
            return;
        }
        if (this.r.equals(gz6Var)) {
            return;
        }
        this.r = gz6Var;
        if (this.y) {
            oz6 oz6Var = this.f;
            px6 px6Var = this.h;
            oz6Var.h(px6Var);
            oz6Var.a(gz6Var, px6Var, 1);
        }
        e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y = true;
        this.f.a(this.r, this.h, 1);
        e();
    }

    @Override // cp, ur2, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_picker_dialog);
        View decorView = getWindow().getDecorView();
        Context context = this.n;
        decorView.setBackgroundColor(context.getColor(lze.h(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
        this.s = new ArrayList();
        ((ImageButton) findViewById(R.id.mr_picker_close_button)).setOnClickListener(new g6(this, (byte) 9));
        this.w = new ny6(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_picker_list);
        this.x = recyclerView;
        recyclerView.setAdapter(this.w);
        this.x.setLayoutManager(new a86());
        getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : kze.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        this.f.h(this.h);
        this.H.removeMessages(1);
    }
}
