// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ow5 extends be9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ rw5 n;

    public ow5(rw5 rw5Var, Context context) {
        this.n = rw5Var;
        this.c = context;
    }

    @Override // ie9
    public final void A(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof wx5) {
            ((wx5) view).a.getImageReceiver().c();
        }
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
        } else {
            Timer timer2 = new Timer();
            this.f = timer2;
            timer2.schedule(new k03(this, str, b), 200L, 300L);
        }
    }

    @Override // ie9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // ie9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // ie9
    public final void f() {
        super.f();
        rw5 rw5Var = this.n;
        ow5 ow5Var = rw5Var.s;
        if (ow5Var == null || rw5Var.y) {
            return;
        }
        rw5Var.r.setVisibility(ow5Var.b() == 2 ? 0 : 4);
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        kx2 kx2Var;
        CharSequence charSequence;
        if (ef9Var.f == 0) {
            wx5 wx5Var = (wx5) ef9Var.a;
            boolean z = this.h;
            rw5 rw5Var = this.n;
            if (z) {
                kx2Var = (kx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                kx2Var = (kx2) rw5Var.w.get(i - 2);
                charSequence = null;
            }
            wx5Var.a(kx2Var, charSequence);
            boolean containsKey = rw5Var.E.containsKey(kx2Var.b);
            ii2 ii2Var = wx5Var.e;
            if (ii2Var != null) {
                ii2Var.a(containsKey, false);
            }
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            ksb ksbVar = new ksb(context);
            int i2 = svb.G6;
            ksbVar.g(i2, i2);
            ksbVar.u(fg6.M0(2131745100, null), "", false, R.drawable.msg_shareout, false);
            view = ksbVar;
        } else {
            view = i == 2 ? new xja(context, (to9) null) : new wx5(context, true);
        }
        return new md9(view);
    }
}
