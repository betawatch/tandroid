// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ny5 extends zf9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ qy5 n;

    public ny5(qy5 qy5Var, Context context) {
        this.n = qy5Var;
        this.c = context;
    }

    @Override // fg9
    public final void A(bh9 bh9Var) {
        View view = bh9Var.a;
        if (view instanceof vz5) {
            ((vz5) view).a.getImageReceiver().c();
        }
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return bh9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            zf4.g(e, true);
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

    @Override // fg9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // fg9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // fg9
    public final void f() {
        super.f();
        qy5 qy5Var = this.n;
        ny5 ny5Var = qy5Var.s;
        if (ny5Var == null || qy5Var.y) {
            return;
        }
        qy5Var.r.setVisibility(ny5Var.b() == 2 ? 0 : 4);
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        yx2 yx2Var;
        CharSequence charSequence;
        if (bh9Var.f == 0) {
            vz5 vz5Var = (vz5) bh9Var.a;
            boolean z = this.h;
            qy5 qy5Var = this.n;
            if (z) {
                yx2Var = (yx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                yx2Var = (yx2) qy5Var.w.get(i - 2);
                charSequence = null;
            }
            vz5Var.a(yx2Var, charSequence);
            boolean containsKey = qy5Var.E.containsKey(yx2Var.b);
            yi2 yi2Var = vz5Var.e;
            if (yi2Var != null) {
                yi2Var.a(containsKey, false);
            }
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            pub pubVar = new pub(context);
            int i2 = vxb.A6;
            pubVar.g(i2, i2);
            pubVar.u(fi6.M0(2131745061, null), "", false, R.drawable.msg_shareout, false);
            view = pubVar;
        } else {
            view = i == 2 ? new wla(context, (ms9) null) : new vz5(context, true);
        }
        return new kf9(view);
    }
}
