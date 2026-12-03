// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class r89 extends sc9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ stb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ y89 h;

    public r89(y89 y89Var, int i, Context context, stb stbVar, boolean z) {
        this.h = y89Var;
        this.c = i;
        this.d = context;
        this.e = stbVar;
        this.f = z;
    }

    @Override // sc9
    public final int b() {
        y89 y89Var = this.h;
        return y89Var.n.size() + ((y89Var.I.isEmpty() || ah7.s1(this.c).N3()) ? 0 : 1);
    }

    @Override // sc9
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        if (pd9Var.f == 0) {
            ((n89) pd9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout n89Var;
        if (i != 0) {
            y89 y89Var = this.h;
            p77 p77Var = y89Var.K;
            if (p77Var == null) {
                y89Var.e();
            } else if (p77Var.getParent() != null) {
                ((ViewGroup) y89Var.K.getParent()).removeView(y89Var.K);
            }
            Context context = this.d;
            n89Var = new FrameLayout(context);
            View view = new View(context);
            uub.i(view, uub.K(0.06f, wtb.E8), this.e);
            n89Var.addView(view, sye.c(8.0f, -1));
            n89Var.addView(y89Var.K, sye.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            n89Var = new n89(0, this.c, this.e, this.d, true, this.f);
        }
        return new wb9(n89Var);
    }
}
