// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class et5 extends k99 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ ht5 n;

    public et5(ht5 ht5Var, Context context) {
        this.n = ht5Var;
        this.c = context;
    }

    @Override // r99
    public final void A(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof mu5) {
            ((mu5) view).a.getImageReceiver().c();
        }
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
        } else {
            Timer timer2 = new Timer();
            this.f = timer2;
            timer2.schedule(new ry2(this, str, b), 200L, 300L);
        }
    }

    @Override // r99
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // r99
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // r99
    public final void f() {
        super.f();
        ht5 ht5Var = this.n;
        et5 et5Var = ht5Var.s;
        if (et5Var == null || ht5Var.y) {
            return;
        }
        ht5Var.r.setVisibility(et5Var.b() == 2 ? 0 : 4);
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        rv2 rv2Var;
        CharSequence charSequence;
        if (na9Var.f == 0) {
            mu5 mu5Var = (mu5) na9Var.a;
            boolean z = this.h;
            ht5 ht5Var = this.n;
            if (z) {
                rv2Var = (rv2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                rv2Var = (rv2) ht5Var.w.get(i - 2);
                charSequence = null;
            }
            mu5Var.a(rv2Var, charSequence);
            boolean containsKey = ht5Var.E.containsKey(rv2Var.b);
            xg2 xg2Var = mu5Var.e;
            if (xg2Var != null) {
                xg2Var.a(containsKey, false);
            }
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            hnb hnbVar = new hnb(context);
            int i2 = pqb.G6;
            hnbVar.g(i2, i2);
            hnbVar.u(sc6.M0(2131745147, null), "", false, R.drawable.msg_shareout, false);
            view = hnbVar;
        } else {
            view = i == 2 ? new efa(context, (ck9) null) : new mu5(context, true);
        }
        return new v89(view);
    }
}
