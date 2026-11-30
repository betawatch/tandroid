// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class h82 extends mab {
    public final /* synthetic */ byte S = 0;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h82(tec tecVar) {
        super(null, false);
        this.T = tecVar;
    }

    @Override // mab
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                i82 i82Var = (i82) view;
                i82Var.I.getOrCreateStoryViewer().H(i82Var.getContext(), j, new ce1(this, (byte) 20));
                break;
            case 1:
                ((s69) view).b(j);
                break;
            default:
                tec tecVar = (tec) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(tecVar.getContext(), j, hab.a((ra9) tecVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h82(s69 s69Var, trb trbVar) {
        super(trbVar, false);
        this.T = s69Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h82(i82 i82Var) {
        super(null, true);
        this.T = i82Var;
    }
}
