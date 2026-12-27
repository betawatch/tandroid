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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class o87 extends cr {
    public l97 H;
    public final long I;
    public long J;
    public final c1 K;
    public final n97 f;
    public final p77 h;
    public final Context n;
    public f97 r;
    public ArrayList s;
    public n87 w;
    public RecyclerView x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o87(Context context) {
        super(r3, r0 == 0 ? k1h.e(r3) : r0);
        ContextThemeWrapper a = k1h.a(context, false);
        int g = k1h.g(a, R.attr.mediaRouteTheme);
        this.r = f97.c;
        this.K = new c1(this, (byte) 8);
        Context context2 = getContext();
        this.f = n97.d(context2);
        this.h = new p77(this, (byte) 2);
        this.n = context2;
        this.I = context2.getResources().getInteger(R.integer.mr_update_routes_delay_ms);
    }

    public final void e() {
        if (this.H == null && this.y) {
            this.f.getClass();
            n97.b();
            ArrayList arrayList = new ArrayList(n97.c().j);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                l97 l97Var = (l97) arrayList.get(i);
                if (l97Var.d() || !l97Var.g || !l97Var.h(this.r)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, r77.c);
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

    public final void f(f97 f97Var) {
        if (f97Var == null) {
            po6.j("selector must not be null");
            return;
        }
        if (this.r.equals(f97Var)) {
            return;
        }
        this.r = f97Var;
        if (this.y) {
            n97 n97Var = this.f;
            p77 p77Var = this.h;
            n97Var.h(p77Var);
            n97Var.a(f97Var, p77Var, 1);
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

    @Override // cr, cv2, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_picker_dialog);
        View decorView = getWindow().getDecorView();
        Context context = this.n;
        decorView.setBackgroundColor(context.getColor(k1h.h(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
        this.s = new ArrayList();
        ((ImageButton) findViewById(R.id.mr_picker_close_button)).setOnClickListener(new h6(this, (byte) 9));
        this.w = new n87(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_picker_list);
        this.x = recyclerView;
        recyclerView.setAdapter(this.w);
        this.x.setLayoutManager(new xh6());
        getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : g1h.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        this.f.h(this.h);
        this.K.removeMessages(1);
    }
}
