// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class v46 extends no9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ y46 n;

    public v46(y46 y46Var, Context context) {
        this.n = y46Var;
        this.c = context;
    }

    @Override // to9
    public final void A(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof d66) {
            ((d66) view).a.getImageReceiver().c();
        }
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
        } else {
            Timer timer2 = new Timer();
            this.f = timer2;
            timer2.schedule(new y23(this, str, b), 200L, 300L);
        }
    }

    @Override // to9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // to9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // to9
    public final void f() {
        super.f();
        y46 y46Var = this.n;
        v46 v46Var = y46Var.s;
        if (v46Var == null || y46Var.y) {
            return;
        }
        y46Var.r.setVisibility(v46Var.b() == 2 ? 0 : 4);
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        yz2 yz2Var;
        CharSequence charSequence;
        if (pp9Var.f == 0) {
            d66 d66Var = (d66) pp9Var.a;
            boolean z = this.h;
            y46 y46Var = this.n;
            if (z) {
                yz2Var = (yz2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                yz2Var = (yz2) y46Var.w.get(i - 2);
                charSequence = null;
            }
            d66Var.a(yz2Var, charSequence);
            boolean containsKey = y46Var.H.containsKey(yz2Var.b);
            wk2 wk2Var = d66Var.e;
            if (wk2Var != null) {
                wk2Var.a(containsKey, false);
            }
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            hod hodVar = new hod(context);
            int i2 = ord.A6;
            hodVar.g(i2, i2);
            hodVar.u(qo6.M0(2131744983, null), "", false, R.drawable.msg_shareout, false);
            view = hodVar;
        } else {
            view = i == 2 ? new iva(context, (de9) null) : new d66(context, true);
        }
        return new yn9(view);
    }
}
