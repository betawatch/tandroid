// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rx5 extends xe9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ ux5 n;

    public rx5(ux5 ux5Var, Context context) {
        this.n = ux5Var;
        this.c = context;
    }

    @Override // df9
    public final void A(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof zy5) {
            ((zy5) view).a.getImageReceiver().c();
        }
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return zf9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
        } else {
            Timer timer2 = new Timer();
            this.f = timer2;
            timer2.schedule(new m03(this, str, b), 200L, 300L);
        }
    }

    @Override // df9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // df9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // df9
    public final void f() {
        super.f();
        ux5 ux5Var = this.n;
        rx5 rx5Var = ux5Var.s;
        if (rx5Var == null || ux5Var.y) {
            return;
        }
        ux5Var.r.setVisibility(rx5Var.b() == 2 ? 0 : 4);
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        mx2 mx2Var;
        CharSequence charSequence;
        if (zf9Var.f == 0) {
            zy5 zy5Var = (zy5) zf9Var.a;
            boolean z = this.h;
            ux5 ux5Var = this.n;
            if (z) {
                mx2Var = (mx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                mx2Var = (mx2) ux5Var.w.get(i - 2);
                charSequence = null;
            }
            zy5Var.a(mx2Var, charSequence);
            boolean containsKey = ux5Var.E.containsKey(mx2Var.b);
            mi2 mi2Var = zy5Var.e;
            if (mi2Var != null) {
                mi2Var.a(containsKey, false);
            }
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            btb btbVar = new btb(context);
            int i2 = jwb.G6;
            btbVar.g(i2, i2);
            btbVar.u(jh6.M0(2131745077, null), "", false, R.drawable.msg_shareout, false);
            view = btbVar;
        } else {
            view = i == 2 ? new mka(context, (gp9) null) : new zy5(context, true);
        }
        return new ie9(view);
    }
}
