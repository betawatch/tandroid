// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class p59 extends r99 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ kqb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ w59 h;

    public p59(w59 w59Var, int i, Context context, kqb kqbVar, boolean z) {
        this.h = w59Var;
        this.c = i;
        this.d = context;
        this.e = kqbVar;
        this.f = z;
    }

    @Override // r99
    public final int b() {
        w59 w59Var = this.h;
        return w59Var.n.size() + ((w59Var.I.isEmpty() || ce7.s1(this.c).M3()) ? 0 : 1);
    }

    @Override // r99
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        if (na9Var.f == 0) {
            ((m59) na9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        FrameLayout m59Var;
        if (i != 0) {
            w59 w59Var = this.h;
            u47 u47Var = w59Var.K;
            if (u47Var == null) {
                w59Var.e();
            } else if (u47Var.getParent() != null) {
                ((ViewGroup) w59Var.K.getParent()).removeView(w59Var.K);
            }
            Context context = this.d;
            m59Var = new FrameLayout(context);
            View view = new View(context);
            nrb.i(view, nrb.K(0.06f, pqb.E8), this.e);
            m59Var.addView(view, que.c(8.0f, -1));
            m59Var.addView(w59Var.K, que.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            m59Var = new m59(0, this.c, this.e, this.d, true, this.f);
        }
        return new v89(m59Var);
    }
}
