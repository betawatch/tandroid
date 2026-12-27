// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t46 extends on9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ w46 n;

    public t46(w46 w46Var, Context context) {
        this.n = w46Var;
        this.c = context;
    }

    @Override // un9
    public final void A(qo9 qo9Var) {
        View view = qo9Var.a;
        if (view instanceof b66) {
            ((b66) view).a.getImageReceiver().c();
        }
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
        } else {
            Timer timer2 = new Timer();
            this.f = timer2;
            timer2.schedule(new x23(this, str, b), 200L, 300L);
        }
    }

    @Override // un9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // un9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // un9
    public final void f() {
        super.f();
        w46 w46Var = this.n;
        t46 t46Var = w46Var.s;
        if (t46Var == null || w46Var.y) {
            return;
        }
        w46Var.r.setVisibility(t46Var.b() == 2 ? 0 : 4);
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        xz2 xz2Var;
        CharSequence charSequence;
        if (qo9Var.f == 0) {
            b66 b66Var = (b66) qo9Var.a;
            boolean z = this.h;
            w46 w46Var = this.n;
            if (z) {
                xz2Var = (xz2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                xz2Var = (xz2) w46Var.w.get(i - 2);
                charSequence = null;
            }
            b66Var.a(xz2Var, charSequence);
            boolean containsKey = w46Var.H.containsKey(xz2Var.b);
            vk2 vk2Var = b66Var.e;
            if (vk2Var != null) {
                vk2Var.a(containsKey, false);
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            ymd ymdVar = new ymd(context);
            int i2 = fqd.A6;
            ymdVar.g(i2, i2);
            ymdVar.u(oo6.M0(2131744983, null), "", false, R.drawable.msg_shareout, false);
            view = ymdVar;
        } else {
            view = i == 2 ? new iua(context, (dd9) null) : new b66(context, true);
        }
        return new zm9(view);
    }
}
