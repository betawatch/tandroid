// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class b92 extends qbb {
    public final /* synthetic */ byte S = 0;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b92(yfc yfcVar) {
        super(null, false);
        this.T = yfcVar;
    }

    @Override // qbb
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                c92 c92Var = (c92) view;
                c92Var.I.getOrCreateStoryViewer().H(c92Var.getContext(), j, new fe1(this, (byte) 21));
                break;
            case 1:
                ((u79) view).b(j);
                break;
            default:
                yfc yfcVar = (yfc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(yfcVar.getContext(), j, lbb.a((tb9) yfcVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b92(u79 u79Var, ysb ysbVar) {
        super(ysbVar, false);
        this.T = u79Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b92(c92 c92Var) {
        super(null, true);
        this.T = c92Var;
    }
}
