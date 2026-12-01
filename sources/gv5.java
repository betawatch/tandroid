// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gv5 extends sb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ jv5 n;

    public gv5(jv5 jv5Var, Context context) {
        this.n = jv5Var;
        this.c = context;
    }

    @Override // bc9
    public final void A(yc9 yc9Var) {
        View view = yc9Var.a;
        if (view instanceof ow5) {
            ((ow5) view).a.getImageReceiver().c();
        }
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
        } else {
            Timer timer2 = new Timer();
            this.f = timer2;
            timer2.schedule(new mz2(this, str, b), 200L, 300L);
        }
    }

    @Override // bc9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // bc9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // bc9
    public final void f() {
        super.f();
        jv5 jv5Var = this.n;
        gv5 gv5Var = jv5Var.s;
        if (gv5Var == null || jv5Var.y) {
            return;
        }
        jv5Var.r.setVisibility(gv5Var.b() == 2 ? 0 : 4);
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        mw2 mw2Var;
        CharSequence charSequence;
        if (yc9Var.f == 0) {
            ow5 ow5Var = (ow5) yc9Var.a;
            boolean z = this.h;
            jv5 jv5Var = this.n;
            if (z) {
                mw2Var = (mw2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                mw2Var = (mw2) jv5Var.w.get(i - 2);
                charSequence = null;
            }
            ow5Var.a(mw2Var, charSequence);
            boolean containsKey = jv5Var.E.containsKey(mw2Var.b);
            qh2 qh2Var = ow5Var.e;
            if (qh2Var != null) {
                qh2Var.a(containsKey, false);
            }
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            vpb vpbVar = new vpb(context);
            int i2 = ctb.G6;
            vpbVar.g(i2, i2);
            vpbVar.u(ve6.M0(2131745147, null), "", false, R.drawable.msg_shareout, false);
            view = vpbVar;
        } else {
            view = i == 2 ? new oha(context, (mm9) null) : new ow5(context, true);
        }
        return new db9(view);
    }
}
