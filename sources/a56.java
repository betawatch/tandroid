// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a56 extends tn9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ d56 n;

    public a56(d56 d56Var, Context context) {
        this.n = d56Var;
        this.c = context;
    }

    @Override // zn9
    public final void A(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof i66) {
            ((i66) view).a.getImageReceiver().c();
        }
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
        } else {
            Timer timer2 = new Timer();
            this.f = timer2;
            timer2.schedule(new e33(this, str, b), 200L, 300L);
        }
    }

    @Override // zn9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // zn9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // zn9
    public final void f() {
        super.f();
        d56 d56Var = this.n;
        a56 a56Var = d56Var.s;
        if (a56Var == null || d56Var.y) {
            return;
        }
        d56Var.r.setVisibility(a56Var.b() == 2 ? 0 : 4);
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        e03 e03Var;
        CharSequence charSequence;
        if (vo9Var.f == 0) {
            i66 i66Var = (i66) vo9Var.a;
            boolean z = this.h;
            d56 d56Var = this.n;
            if (z) {
                e03Var = (e03) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                e03Var = (e03) d56Var.w.get(i - 2);
                charSequence = null;
            }
            i66Var.a(e03Var, charSequence);
            boolean containsKey = d56Var.H.containsKey(e03Var.b);
            dl2 dl2Var = i66Var.e;
            if (dl2Var != null) {
                dl2Var.a(containsKey, false);
            }
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            w3c w3cVar = new w3c(context);
            int i2 = d7c.A6;
            w3cVar.g(i2, i2);
            w3cVar.u(uo6.M0(2131744983, null), "", false, R.drawable.msg_shareout, false);
            view = w3cVar;
        } else {
            view = i == 2 ? new qua(context, (hd9) null) : new i66(context, true);
        }
        return new en9(view);
    }
}
