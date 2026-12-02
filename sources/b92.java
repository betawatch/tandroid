// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class b92 extends sbb {
    public final /* synthetic */ byte S = 2;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b92(agc agcVar) {
        super(null, false);
        this.T = agcVar;
    }

    @Override // sbb
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                c92 c92Var = (c92) view;
                c92Var.I.getOrCreateStoryViewer().H(c92Var.getContext(), j, new fe1(this, (byte) 21));
                break;
            case 1:
                ((v79) view).b(j);
                break;
            default:
                agc agcVar = (agc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(agcVar.getContext(), j, mbb.a((ub9) agcVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b92(v79 v79Var, atb atbVar) {
        super(atbVar, false);
        this.T = v79Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b92(c92 c92Var) {
        super(null, true);
        this.T = c92Var;
    }
}
