// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class aw5 extends lc9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ dw5 n;

    public aw5(dw5 dw5Var, Context context) {
        this.n = dw5Var;
        this.c = context;
    }

    @Override // sc9
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof ix5) {
            ((ix5) view).a.getImageReceiver().c();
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
            timer2.schedule(new f03(this, str, b), 200L, 300L);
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
        dw5 dw5Var = this.n;
        aw5 aw5Var = dw5Var.s;
        if (aw5Var == null || dw5Var.y) {
            return;
        }
        dw5Var.r.setVisibility(aw5Var.b() == 2 ? 0 : 4);
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        fx2 fx2Var;
        CharSequence charSequence;
        if (pd9Var.f == 0) {
            ix5 ix5Var = (ix5) pd9Var.a;
            boolean z = this.h;
            dw5 dw5Var = this.n;
            if (z) {
                fx2Var = (fx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                fx2Var = (fx2) dw5Var.w.get(i - 2);
                charSequence = null;
            }
            ix5Var.a(fx2Var, charSequence);
            boolean containsKey = dw5Var.E.containsKey(fx2Var.b);
            di2 di2Var = ix5Var.e;
            if (di2Var != null) {
                di2Var.a(containsKey, false);
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            qqb qqbVar = new qqb(context);
            int i2 = xtb.G6;
            qqbVar.g(i2, i2);
            qqbVar.u(pf6.M0(2131745142, null), "", false, R.drawable.msg_shareout, false);
            view = qqbVar;
        } else {
            view = i == 2 ? new fia(context, (dn9) null) : new ix5(context, true);
        }
        return new wb9(view);
    }
}
