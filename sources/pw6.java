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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class pw6 extends dp {
    public nx6 E;
    public final long F;
    public long G;
    public final d1 H;
    public final px6 f;
    public final pv6 h;
    public final Context n;
    public hx6 r;
    public ArrayList s;
    public ow6 w;
    public RecyclerView x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pw6(Context context) {
        super(r3, r0 == 0 ? kwe.e(r3) : r0);
        ContextThemeWrapper a = kwe.a(context, false);
        int g = kwe.g(a, R.attr.mediaRouteTheme);
        this.r = hx6.c;
        this.H = new d1(this, (byte) 8);
        Context context2 = getContext();
        this.f = px6.d(context2);
        this.h = new pv6(this, (byte) 2);
        this.n = context2;
        this.F = context2.getResources().getInteger(R.integer.mr_update_routes_delay_ms);
    }

    public final void e() {
        if (this.E == null && this.y) {
            this.f.getClass();
            px6.b();
            ArrayList arrayList = new ArrayList(px6.c().j);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                nx6 nx6Var = (nx6) arrayList.get(i);
                if (nx6Var.d() || !nx6Var.g || !nx6Var.h(this.r)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, rv6.c);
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

    public final void f(hx6 hx6Var) {
        if (hx6Var == null) {
            kr5.i("selector must not be null");
            return;
        }
        if (this.r.equals(hx6Var)) {
            return;
        }
        this.r = hx6Var;
        if (this.y) {
            px6 px6Var = this.f;
            pv6 pv6Var = this.h;
            px6Var.h(pv6Var);
            px6Var.a(hx6Var, pv6Var, 1);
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

    @Override // dp, ar2, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_picker_dialog);
        View decorView = getWindow().getDecorView();
        Context context = this.n;
        decorView.setBackgroundColor(context.getColor(kwe.h(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
        this.s = new ArrayList();
        ((ImageButton) findViewById(R.id.mr_picker_close_button)).setOnClickListener(new g6(this, (byte) 9));
        this.w = new ow6(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_picker_list);
        this.x = recyclerView;
        recyclerView.setAdapter(this.w);
        this.x.setLayoutManager(new a66());
        getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : jwe.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        this.f.h(this.h);
        this.H.removeMessages(1);
    }
}
