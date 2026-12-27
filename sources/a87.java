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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class a87 extends cr {
    public x87 H;
    public final long I;
    public long J;
    public final c1 K;
    public final z87 f;
    public final b77 h;
    public final Context n;
    public r87 r;
    public ArrayList s;
    public z77 w;
    public RecyclerView x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a87(Context context) {
        super(r3, r0 == 0 ? wzg.e(r3) : r0);
        ContextThemeWrapper a = wzg.a(context, false);
        int g = wzg.g(a, R.attr.mediaRouteTheme);
        this.r = r87.c;
        this.K = new c1(this, (byte) 8);
        Context context2 = getContext();
        this.f = z87.d(context2);
        this.h = new b77(this, (byte) 2);
        this.n = context2;
        this.I = context2.getResources().getInteger(R.integer.mr_update_routes_delay_ms);
    }

    public final void e() {
        if (this.H == null && this.y) {
            this.f.getClass();
            z87.b();
            ArrayList arrayList = new ArrayList(z87.c().j);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                x87 x87Var = (x87) arrayList.get(i);
                if (x87Var.d() || !x87Var.g || !x87Var.h(this.r)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, d77.c);
            long uptimeMillis = SystemClock.uptimeMillis() - this.J;
            long j = this.I;
            if (uptimeMillis < j) {
                c1 c1Var = this.K;
                c1Var.removeMessages(1);
                c1Var.sendMessageAtTime(c1Var.obtainMessage(1, arrayList), this.J + j);
            } else {
                this.J = SystemClock.uptimeMillis();
                this.s.clear();
                this.s.addAll(arrayList);
                this.w.D();
            }
        }
    }

    public final void f(r87 r87Var) {
        if (r87Var == null) {
            no6.j("selector must not be null");
            return;
        }
        if (this.r.equals(r87Var)) {
            return;
        }
        this.r = r87Var;
        if (this.y) {
            z87 z87Var = this.f;
            b77 b77Var = this.h;
            z87Var.h(b77Var);
            z87Var.a(r87Var, b77Var, 1);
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

    @Override // cr, bv2, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_picker_dialog);
        View decorView = getWindow().getDecorView();
        Context context = this.n;
        decorView.setBackgroundColor(context.getColor(wzg.h(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
        this.s = new ArrayList();
        ((ImageButton) findViewById(R.id.mr_picker_close_button)).setOnClickListener(new h6(this, (byte) 9));
        this.w = new z77(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_picker_list);
        this.x = recyclerView;
        recyclerView.setAdapter(this.w);
        this.x.setLayoutManager(new vh6());
        getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : vzg.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        this.f.h(this.h);
        this.K.removeMessages(1);
    }
}
