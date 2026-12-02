// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class fv5 extends tb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ iv5 n;

    public fv5(iv5 iv5Var, Context context) {
        this.n = iv5Var;
        this.c = context;
    }

    @Override // cc9
    public final void A(zc9 zc9Var) {
        View view = zc9Var.a;
        if (view instanceof nw5) {
            ((nw5) view).a.getImageReceiver().c();
        }
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return zc9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
        } else {
            Timer timer2 = new Timer();
            this.f = timer2;
            timer2.schedule(new mz2(this, str, b), 200L, 300L);
        }
    }

    @Override // cc9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // cc9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // cc9
    public final void f() {
        super.f();
        iv5 iv5Var = this.n;
        fv5 fv5Var = iv5Var.s;
        if (fv5Var == null || iv5Var.y) {
            return;
        }
        iv5Var.r.setVisibility(fv5Var.b() == 2 ? 0 : 4);
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        mw2 mw2Var;
        CharSequence charSequence;
        if (zc9Var.f == 0) {
            nw5 nw5Var = (nw5) zc9Var.a;
            boolean z = this.h;
            iv5 iv5Var = this.n;
            if (z) {
                mw2Var = (mw2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                mw2Var = (mw2) iv5Var.w.get(i - 2);
                charSequence = null;
            }
            nw5Var.a(mw2Var, charSequence);
            boolean containsKey = iv5Var.E.containsKey(mw2Var.b);
            qh2 qh2Var = nw5Var.e;
            if (qh2Var != null) {
                qh2Var.a(containsKey, false);
            }
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            xpb xpbVar = new xpb(context);
            int i2 = etb.G6;
            xpbVar.g(i2, i2);
            xpbVar.u(ue6.M0(2131745142, null), "", false, R.drawable.msg_shareout, false);
            view = xpbVar;
        } else {
            view = i == 2 ? new pha(context, (nm9) null) : new nw5(context, true);
        }
        return new eb9(view);
    }
}
