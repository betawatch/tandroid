// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class p92 extends lcb {
    public final /* synthetic */ byte S = 1;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p92(vgc vgcVar) {
        super(null, false);
        this.T = vgcVar;
    }

    @Override // lcb
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                q92 q92Var = (q92) view;
                q92Var.I.getOrCreateStoryViewer().H(q92Var.getContext(), j, new se1(this, (byte) 21));
                break;
            case 1:
                ((n89) view).b(j);
                break;
            default:
                vgc vgcVar = (vgc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(vgcVar.getContext(), j, fcb.a((mc9) vgcVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p92(n89 n89Var, stb stbVar) {
        super(stbVar, false);
        this.T = n89Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p92(q92 q92Var) {
        super(null, true);
        this.T = q92Var;
    }
}
