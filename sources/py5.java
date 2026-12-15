// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class py5 extends cg9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ sy5 n;

    public py5(sy5 sy5Var, Context context) {
        this.n = sy5Var;
        this.c = context;
    }

    @Override // ig9
    public final void A(eh9 eh9Var) {
        View view = eh9Var.a;
        if (view instanceof xz5) {
            ((xz5) view).a.getImageReceiver().c();
        }
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return eh9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            bg4.g(e, true);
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

    @Override // ig9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // ig9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // ig9
    public final void f() {
        super.f();
        sy5 sy5Var = this.n;
        py5 py5Var = sy5Var.s;
        if (py5Var == null || sy5Var.y) {
            return;
        }
        sy5Var.r.setVisibility(py5Var.b() == 2 ? 0 : 4);
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        yx2 yx2Var;
        CharSequence charSequence;
        if (eh9Var.f == 0) {
            xz5 xz5Var = (xz5) eh9Var.a;
            boolean z = this.h;
            sy5 sy5Var = this.n;
            if (z) {
                yx2Var = (yx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                yx2Var = (yx2) sy5Var.w.get(i - 2);
                charSequence = null;
            }
            xz5Var.a(yx2Var, charSequence);
            boolean containsKey = sy5Var.E.containsKey(yx2Var.b);
            yi2 yi2Var = xz5Var.e;
            if (yi2Var != null) {
                yi2Var.a(containsKey, false);
            }
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            wub wubVar = new wub(context);
            int i2 = cyb.A6;
            wubVar.g(i2, i2);
            wubVar.u(hi6.M0(2131745061, null), "", false, R.drawable.msg_shareout, false);
            view = wubVar;
        } else {
            view = i == 2 ? new zla(context, (ps9) null) : new xz5(context, true);
        }
        return new nf9(view);
    }
}
