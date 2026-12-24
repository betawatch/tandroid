// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class d56 extends to9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ g56 n;

    public d56(g56 g56Var, Context context) {
        this.n = g56Var;
        this.c = context;
    }

    @Override // zo9
    public final void A(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof l66) {
            ((l66) view).a.getImageReceiver().c();
        }
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
        } else {
            Timer timer2 = new Timer();
            this.f = timer2;
            timer2.schedule(new g33(this, str, b), 200L, 300L);
        }
    }

    @Override // zo9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // zo9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // zo9
    public final void f() {
        super.f();
        g56 g56Var = this.n;
        d56 d56Var = g56Var.s;
        if (d56Var == null || g56Var.y) {
            return;
        }
        g56Var.r.setVisibility(d56Var.b() == 2 ? 0 : 4);
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        g03 g03Var;
        CharSequence charSequence;
        if (vp9Var.f == 0) {
            l66 l66Var = (l66) vp9Var.a;
            boolean z = this.h;
            g56 g56Var = this.n;
            if (z) {
                g03Var = (g03) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                g03Var = (g03) g56Var.w.get(i - 2);
                charSequence = null;
            }
            l66Var.a(g03Var, charSequence);
            boolean containsKey = g56Var.H.containsKey(g03Var.b);
            fl2 fl2Var = l66Var.e;
            if (fl2Var != null) {
                fl2Var.a(containsKey, false);
            }
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            c5c c5cVar = new c5c(context);
            int i2 = l8c.A6;
            c5cVar.g(i2, i2);
            c5cVar.u(xo6.M0(2131744980, null), "", false, R.drawable.msg_shareout, false);
            view = c5cVar;
        } else {
            view = i == 2 ? new qva(context, (dg9) null) : new l66(context, true);
        }
        return new eo9(view);
    }
}
