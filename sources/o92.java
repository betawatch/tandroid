// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class o92 extends jcb {
    public final /* synthetic */ byte S = 1;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o92(ugc ugcVar) {
        super(null, false);
        this.T = ugcVar;
    }

    @Override // jcb
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                p92 p92Var = (p92) view;
                p92Var.I.getOrCreateStoryViewer().H(p92Var.getContext(), j, new re1(this, (byte) 21));
                break;
            case 1:
                ((m89) view).b(j);
                break;
            default:
                ugc ugcVar = (ugc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(ugcVar.getContext(), j, ecb.a((lc9) ugcVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o92(m89 m89Var, rtb rtbVar) {
        super(rtbVar, false);
        this.T = m89Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o92(p92 p92Var) {
        super(null, true);
        this.T = p92Var;
    }
}
