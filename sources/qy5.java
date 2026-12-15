// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qy5 extends dg9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ ty5 n;

    public qy5(ty5 ty5Var, Context context) {
        this.n = ty5Var;
        this.c = context;
    }

    @Override // jg9
    public final void A(fh9 fh9Var) {
        View view = fh9Var.a;
        if (view instanceof yz5) {
            ((yz5) view).a.getImageReceiver().c();
        }
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return fh9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            cg4.g(e, true);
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

    @Override // jg9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // jg9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // jg9
    public final void f() {
        super.f();
        ty5 ty5Var = this.n;
        qy5 qy5Var = ty5Var.s;
        if (qy5Var == null || ty5Var.y) {
            return;
        }
        ty5Var.r.setVisibility(qy5Var.b() == 2 ? 0 : 4);
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        yx2 yx2Var;
        CharSequence charSequence;
        if (fh9Var.f == 0) {
            yz5 yz5Var = (yz5) fh9Var.a;
            boolean z = this.h;
            ty5 ty5Var = this.n;
            if (z) {
                yx2Var = (yx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                yx2Var = (yx2) ty5Var.w.get(i - 2);
                charSequence = null;
            }
            yz5Var.a(yx2Var, charSequence);
            boolean containsKey = ty5Var.E.containsKey(yx2Var.b);
            yi2 yi2Var = yz5Var.e;
            if (yi2Var != null) {
                yi2Var.a(containsKey, false);
            }
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            yub yubVar = new yub(context);
            int i2 = eyb.A6;
            yubVar.g(i2, i2);
            yubVar.u(ii6.M0(2131745061, null), "", false, R.drawable.msg_shareout, false);
            view = yubVar;
        } else {
            view = i == 2 ? new ama(context, (qs9) null) : new yz5(context, true);
        }
        return new of9(view);
    }
}
