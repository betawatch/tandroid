// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kc9 extends jg9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ ayb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ rc9 h;

    public kc9(rc9 rc9Var, int i, Context context, ayb aybVar, boolean z) {
        this.h = rc9Var;
        this.c = i;
        this.d = context;
        this.e = aybVar;
        this.f = z;
    }

    @Override // jg9
    public final int b() {
        rc9 rc9Var = this.h;
        return rc9Var.n.size() + ((rc9Var.I.isEmpty() || mj7.s1(this.c).N3()) ? 0 : 1);
    }

    @Override // jg9
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        if (fh9Var.f == 0) {
            ((gc9) fh9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        FrameLayout gc9Var;
        if (i != 0) {
            rc9 rc9Var = this.h;
            w97 w97Var = rc9Var.K;
            if (w97Var == null) {
                rc9Var.e();
            } else if (w97Var.getParent() != null) {
                ((ViewGroup) rc9Var.K.getParent()).removeView(rc9Var.K);
            }
            Context context = this.d;
            gc9Var = new FrameLayout(context);
            View view = new View(context);
            gzb.i(view, gzb.K(0.06f, eyb.y8), this.e);
            gc9Var.addView(view, j3f.c(8.0f, -1));
            gc9Var.addView(rc9Var.K, j3f.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            gc9Var = new gc9(0, this.c, this.e, this.d, true, this.f);
        }
        return new of9(gc9Var);
    }
}
