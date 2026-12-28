// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hz5 extends jf9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ kz5 n;

    public hz5(kz5 kz5Var, Context context) {
        this.n = kz5Var;
        this.c = context;
    }

    @Override // of9
    public final void A(kg9 kg9Var) {
        View view = kg9Var.a;
        if (view instanceof l06) {
            ((l06) view).a.getImageReceiver().c();
        }
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return kg9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
        } else {
            Timer timer2 = new Timer();
            this.f = timer2;
            timer2.schedule(new d03(this, str, b), 200L, 300L);
        }
    }

    @Override // of9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // of9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // of9
    public final void f() {
        super.f();
        kz5 kz5Var = this.n;
        hz5 hz5Var = kz5Var.s;
        if (hz5Var == null || kz5Var.y) {
            return;
        }
        kz5Var.r.setVisibility(hz5Var.b() == 2 ? 0 : 4);
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        ex2 ex2Var;
        CharSequence charSequence;
        if (kg9Var.f == 0) {
            l06 l06Var = (l06) kg9Var.a;
            boolean z = this.h;
            kz5 kz5Var = this.n;
            if (z) {
                ex2Var = (ex2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                ex2Var = (ex2) kz5Var.w.get(i - 2);
                charSequence = null;
            }
            l06Var.a(ex2Var, charSequence);
            boolean containsKey = kz5Var.H.containsKey(ex2Var.b);
            ji2 ji2Var = l06Var.e;
            if (ji2Var != null) {
                ji2Var.a(containsKey, false);
            }
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            tfe tfeVar = new tfe(context);
            int i2 = aje.A6;
            tfeVar.g(i2, i2);
            tfeVar.u(ki6.M0(2131744983, null), "", false, R.drawable.msg_shareout, false);
            view = tfeVar;
        } else {
            view = i == 2 ? new yka(context, (g59) null) : new l06(context, true);
        }
        return new ue9(view);
    }
}
