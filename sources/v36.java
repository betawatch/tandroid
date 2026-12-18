// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class v36 extends an9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ y36 n;

    public v36(y36 y36Var, Context context) {
        this.n = y36Var;
        this.c = context;
    }

    @Override // gn9
    public final void A(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof d56) {
            ((d56) view).a.getImageReceiver().c();
        }
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
        } else {
            Timer timer2 = new Timer();
            this.f = timer2;
            timer2.schedule(new e23(this, str, b), 200L, 300L);
        }
    }

    @Override // gn9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // gn9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // gn9
    public final void f() {
        super.f();
        y36 y36Var = this.n;
        v36 v36Var = y36Var.s;
        if (v36Var == null || y36Var.y) {
            return;
        }
        y36Var.r.setVisibility(v36Var.b() == 2 ? 0 : 4);
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        dz2 dz2Var;
        CharSequence charSequence;
        if (co9Var.f == 0) {
            d56 d56Var = (d56) co9Var.a;
            boolean z = this.h;
            y36 y36Var = this.n;
            if (z) {
                dz2Var = (dz2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                dz2Var = (dz2) y36Var.w.get(i - 2);
                charSequence = null;
            }
            d56Var.a(dz2Var, charSequence);
            boolean containsKey = y36Var.H.containsKey(dz2Var.b);
            ck2 ck2Var = d56Var.e;
            if (ck2Var != null) {
                ck2Var.a(containsKey, false);
            }
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            b3c b3cVar = new b3c(context);
            int i2 = j6c.A6;
            b3cVar.g(i2, i2);
            b3cVar.u(on6.M0(2131745025, null), "", false, R.drawable.msg_shareout, false);
            view = b3cVar;
        } else {
            view = i == 2 ? new aua(context, (le9) null) : new d56(context, true);
        }
        return new lm9(view);
    }
}
