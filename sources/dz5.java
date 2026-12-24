// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class dz5 extends ai9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ gz5 n;

    public dz5(gz5 gz5Var, Context context) {
        this.n = gz5Var;
        this.c = context;
    }

    @Override // gi9
    public final void A(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof l06) {
            ((l06) view).a.getImageReceiver().c();
        }
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.f != 2;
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
            timer2.schedule(new w03(this, str, b), 200L, 300L);
        }
    }

    @Override // gi9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // gi9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // gi9
    public final void f() {
        super.f();
        gz5 gz5Var = this.n;
        dz5 dz5Var = gz5Var.s;
        if (dz5Var == null || gz5Var.y) {
            return;
        }
        gz5Var.r.setVisibility(dz5Var.b() == 2 ? 0 : 4);
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        vx2 vx2Var;
        CharSequence charSequence;
        if (cj9Var.f == 0) {
            l06 l06Var = (l06) cj9Var.a;
            boolean z = this.h;
            gz5 gz5Var = this.n;
            if (z) {
                vx2Var = (vx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                vx2Var = (vx2) gz5Var.w.get(i - 2);
                charSequence = null;
            }
            l06Var.a(vx2Var, charSequence);
            boolean containsKey = gz5Var.E.containsKey(vx2Var.b);
            yi2 yi2Var = l06Var.e;
            if (yi2Var != null) {
                yi2Var.a(containsKey, false);
            }
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            gxb gxbVar = new gxb(context);
            int i2 = p0c.A6;
            gxbVar.g(i2, i2);
            gxbVar.u(wi6.M0(2131745011, null), "", false, R.drawable.msg_shareout, false);
            view = gxbVar;
        } else {
            view = i == 2 ? new aoa(context, (nu9) null) : new l06(context, true);
        }
        return new lh9(view);
    }
}
