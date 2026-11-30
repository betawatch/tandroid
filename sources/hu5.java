// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hu5 extends qa9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ ku5 n;

    public hu5(ku5 ku5Var, Context context) {
        this.n = ku5Var;
        this.c = context;
    }

    @Override // xa9
    public final void A(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof pv5) {
            ((pv5) view).a.getImageReceiver().c();
        }
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
        } else {
            Timer timer2 = new Timer();
            this.f = timer2;
            timer2.schedule(new ty2(this, str, b), 200L, 300L);
        }
    }

    @Override // xa9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // xa9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // xa9
    public final void f() {
        super.f();
        ku5 ku5Var = this.n;
        hu5 hu5Var = ku5Var.s;
        if (hu5Var == null || ku5Var.y) {
            return;
        }
        ku5Var.r.setVisibility(hu5Var.b() == 2 ? 0 : 4);
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        tv2 tv2Var;
        CharSequence charSequence;
        if (ub9Var.f == 0) {
            pv5 pv5Var = (pv5) ub9Var.a;
            boolean z = this.h;
            ku5 ku5Var = this.n;
            if (z) {
                tv2Var = (tv2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                tv2Var = (tv2) ku5Var.w.get(i - 2);
                charSequence = null;
            }
            pv5Var.a(tv2Var, charSequence);
            boolean containsKey = ku5Var.E.containsKey(tv2Var.b);
            yg2 yg2Var = pv5Var.e;
            if (yg2Var != null) {
                yg2Var.a(containsKey, false);
            }
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            pob pobVar = new pob(context);
            int i2 = xrb.G6;
            pobVar.g(i2, i2);
            pobVar.u(xd6.M0(2131745147, null), "", false, R.drawable.msg_shareout, false);
            view = pobVar;
        } else {
            view = i == 2 ? new kga(context, (jl9) null) : new pv5(context, true);
        }
        return new ba9(view);
    }
}
