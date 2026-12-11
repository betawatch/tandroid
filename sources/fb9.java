// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fb9 extends df9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ ewb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ mb9 h;

    public fb9(mb9 mb9Var, int i, Context context, ewb ewbVar, boolean z) {
        this.h = mb9Var;
        this.c = i;
        this.d = context;
        this.e = ewbVar;
        this.f = z;
    }

    @Override // df9
    public final int b() {
        mb9 mb9Var = this.h;
        return mb9Var.n.size() + ((mb9Var.I.isEmpty() || li7.s1(this.c).N3()) ? 0 : 1);
    }

    @Override // df9
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        if (zf9Var.f == 0) {
            ((bb9) zf9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        FrameLayout bb9Var;
        if (i != 0) {
            mb9 mb9Var = this.h;
            x87 x87Var = mb9Var.K;
            if (x87Var == null) {
                mb9Var.e();
            } else if (x87Var.getParent() != null) {
                ((ViewGroup) mb9Var.K.getParent()).removeView(mb9Var.K);
            }
            Context context = this.d;
            bb9Var = new FrameLayout(context);
            View view = new View(context);
            hxb.i(view, hxb.K(0.06f, jwb.E8), this.e);
            bb9Var.addView(view, b1f.c(8.0f, -1));
            bb9Var.addView(mb9Var.K, b1f.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            bb9Var = new bb9(0, this.c, this.e, this.d, true, this.f);
        }
        return new ie9(bb9Var);
    }
}
