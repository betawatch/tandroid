// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jw5 extends sd9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ mw5 n;

    public jw5(mw5 mw5Var, Context context) {
        this.n = mw5Var;
        this.c = context;
    }

    @Override // yd9
    public final void A(ue9 ue9Var) {
        View view = ue9Var.a;
        if (view instanceof rx5) {
            ((rx5) view).a.getImageReceiver().c();
        }
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            ef4.g(e, true);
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

    @Override // yd9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // yd9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // yd9
    public final void f() {
        super.f();
        mw5 mw5Var = this.n;
        jw5 jw5Var = mw5Var.s;
        if (jw5Var == null || mw5Var.y) {
            return;
        }
        mw5Var.r.setVisibility(jw5Var.b() == 2 ? 0 : 4);
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        fx2 fx2Var;
        CharSequence charSequence;
        if (ue9Var.f == 0) {
            rx5 rx5Var = (rx5) ue9Var.a;
            boolean z = this.h;
            mw5 mw5Var = this.n;
            if (z) {
                fx2Var = (fx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                fx2Var = (fx2) mw5Var.w.get(i - 2);
                charSequence = null;
            }
            rx5Var.a(fx2Var, charSequence);
            boolean containsKey = mw5Var.E.containsKey(fx2Var.b);
            di2 di2Var = rx5Var.e;
            if (di2Var != null) {
                di2Var.a(containsKey, false);
            }
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            dsb dsbVar = new dsb(context);
            int i2 = lvb.G6;
            dsbVar.g(i2, i2);
            dsbVar.u(ag6.M0(2131745099, null), "", false, R.drawable.msg_shareout, false);
            view = dsbVar;
        } else {
            view = i == 2 ? new mja(context, (io9) null) : new rx5(context, true);
        }
        return new dd9(view);
    }
}
