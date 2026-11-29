// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d92 extends n9b {
    public final /* synthetic */ byte S = 0;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d92(xdc xdcVar) {
        super(null, false);
        this.T = xdcVar;
    }

    @Override // n9b
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                e92 e92Var = (e92) view;
                e92Var.I.getOrCreateStoryViewer().H(e92Var.getContext(), j, new yc1(this, (byte) 23));
                break;
            case 1:
                ((t59) view).b(j);
                break;
            default:
                xdc xdcVar = (xdc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(xdcVar.getContext(), j, i9b.a((u99) xdcVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d92(t59 t59Var, wqb wqbVar) {
        super(wqbVar, false);
        this.T = t59Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d92(e92 e92Var) {
        super(null, true);
        this.T = e92Var;
    }
}
