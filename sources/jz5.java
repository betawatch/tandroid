// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jz5 extends bh9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ mz5 n;

    public jz5(mz5 mz5Var, Context context) {
        this.n = mz5Var;
        this.c = context;
    }

    @Override // gh9
    public final void A(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof m06) {
            ((m06) view).a.getImageReceiver().c();
        }
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return ci9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            ug4.g(e, true);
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

    @Override // gh9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // gh9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // gh9
    public final void f() {
        super.f();
        mz5 mz5Var = this.n;
        jz5 jz5Var = mz5Var.s;
        if (jz5Var == null || mz5Var.y) {
            return;
        }
        mz5Var.r.setVisibility(jz5Var.b() == 2 ? 0 : 4);
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        gx2 gx2Var;
        CharSequence charSequence;
        if (ci9Var.f == 0) {
            m06 m06Var = (m06) ci9Var.a;
            boolean z = this.h;
            mz5 mz5Var = this.n;
            if (z) {
                gx2Var = (gx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                gx2Var = (gx2) mz5Var.w.get(i - 2);
                charSequence = null;
            }
            m06Var.a(gx2Var, charSequence);
            boolean containsKey = mz5Var.H.containsKey(gx2Var.b);
            ki2 ki2Var = m06Var.e;
            if (ki2Var != null) {
                ki2Var.a(containsKey, false);
            }
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            pie pieVar = new pie(context);
            int i2 = yle.A6;
            pieVar.g(i2, i2);
            pieVar.u(fj6.M0(2131744950, null), "", false, R.drawable.msg_shareout, false);
            view = pieVar;
        } else {
            view = i == 2 ? new tma(context, (y69) null) : new m06(context, true);
        }
        return new mg9(view);
    }
}
