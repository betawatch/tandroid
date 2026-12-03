// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class bw5 extends lc9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ ew5 n;

    public bw5(ew5 ew5Var, Context context) {
        this.n = ew5Var;
        this.c = context;
    }

    @Override // sc9
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof jx5) {
            ((jx5) view).a.getImageReceiver().c();
        }
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
        } else {
            Timer timer2 = new Timer();
            this.f = timer2;
            timer2.schedule(new g03(this, str, b), 200L, 300L);
        }
    }

    @Override // sc9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // sc9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // sc9
    public final void f() {
        super.f();
        ew5 ew5Var = this.n;
        bw5 bw5Var = ew5Var.s;
        if (bw5Var == null || ew5Var.y) {
            return;
        }
        ew5Var.r.setVisibility(bw5Var.b() == 2 ? 0 : 4);
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        gx2 gx2Var;
        CharSequence charSequence;
        if (pd9Var.f == 0) {
            jx5 jx5Var = (jx5) pd9Var.a;
            boolean z = this.h;
            ew5 ew5Var = this.n;
            if (z) {
                gx2Var = (gx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                gx2Var = (gx2) ew5Var.w.get(i - 2);
                charSequence = null;
            }
            jx5Var.a(gx2Var, charSequence);
            boolean containsKey = ew5Var.E.containsKey(gx2Var.b);
            ei2 ei2Var = jx5Var.e;
            if (ei2Var != null) {
                ei2Var.a(containsKey, false);
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            qqb qqbVar = new qqb(context);
            int i2 = wtb.G6;
            qqbVar.g(i2, i2);
            qqbVar.u(qf6.M0(2131745139, null), "", false, R.drawable.msg_shareout, false);
            view = qqbVar;
        } else {
            view = i == 2 ? new fia(context, (ep9) null) : new jx5(context, true);
        }
        return new wb9(view);
    }
}
