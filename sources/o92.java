// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class o92 extends aeb {
    public final /* synthetic */ byte S = 2;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o92(kic kicVar) {
        super(null, false);
        this.T = kicVar;
    }

    @Override // aeb
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                p92 p92Var = (p92) view;
                p92Var.I.getOrCreateStoryViewer().H(p92Var.getContext(), j, new se1(this, (byte) 21));
                break;
            case 1:
                ((w99) view).b(j);
                break;
            default:
                kic kicVar = (kic) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(kicVar.getContext(), j, udb.a((td9) kicVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o92(w99 w99Var, hvb hvbVar) {
        super(hvbVar, false);
        this.T = w99Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o92(p92 p92Var) {
        super(null, true);
        this.T = p92Var;
    }
}
