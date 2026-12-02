// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        return y89Var.n.size() + ((y89Var.I.isEmpty() || zg7.s1(this.c).L3()) ? 0 : 1);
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
            o77 o77Var = y89Var.K;
            if (o77Var == null) {
                y89Var.e();
            } else if (o77Var.getParent() != null) {
                ((ViewGroup) y89Var.K.getParent()).removeView(y89Var.K);
            }
            Context context = this.d;
            n89Var = new FrameLayout(context);
            View view = new View(context);
            vub.i(view, vub.K(0.06f, xtb.E8), this.e);
            n89Var.addView(view, tye.c(8.0f, -1));
            n89Var.addView(y89Var.K, tye.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            n89Var = new n89(0, this.c, this.e, this.d, true, this.f);
        }
        return new wb9(n89Var);
    }
}
