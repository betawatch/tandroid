// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sy5 extends fg9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ vy5 n;

    public sy5(vy5 vy5Var, Context context) {
        this.n = vy5Var;
        this.c = context;
    }

    @Override // lg9
    public final void A(hh9 hh9Var) {
        View view = hh9Var.a;
        if (view instanceof a06) {
            ((a06) view).a.getImageReceiver().c();
        }
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return hh9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
        } else {
            Timer timer2 = new Timer();
            this.f = timer2;
            timer2.schedule(new z03(this, str, b), 200L, 300L);
        }
    }

    @Override // lg9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // lg9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // lg9
    public final void f() {
        super.f();
        vy5 vy5Var = this.n;
        sy5 sy5Var = vy5Var.s;
        if (sy5Var == null || vy5Var.y) {
            return;
        }
        vy5Var.r.setVisibility(sy5Var.b() == 2 ? 0 : 4);
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        yx2 yx2Var;
        CharSequence charSequence;
        if (hh9Var.f == 0) {
            a06 a06Var = (a06) hh9Var.a;
            boolean z = this.h;
            vy5 vy5Var = this.n;
            if (z) {
                yx2Var = (yx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                yx2Var = (yx2) vy5Var.w.get(i - 2);
                charSequence = null;
            }
            a06Var.a(yx2Var, charSequence);
            boolean containsKey = vy5Var.E.containsKey(yx2Var.b);
            yi2 yi2Var = a06Var.e;
            if (yi2Var != null) {
                yi2Var.a(containsKey, false);
            }
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            avb avbVar = new avb(context);
            int i2 = gyb.A6;
            avbVar.g(i2, i2);
            avbVar.u(ki6.M0(2131745061, null), "", false, R.drawable.msg_shareout, false);
            view = avbVar;
        } else {
            view = i == 2 ? new cma(context, (ss9) null) : new a06(context, true);
        }
        return new qf9(view);
    }
}
