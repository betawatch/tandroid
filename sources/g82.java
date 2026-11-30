// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class g82 extends f9b {
    public final /* synthetic */ byte S = 0;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g82(mdc mdcVar) {
        super(null, false);
        this.T = mdcVar;
    }

    @Override // f9b
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                h82 h82Var = (h82) view;
                h82Var.I.getOrCreateStoryViewer().H(h82Var.getContext(), j, new td1(this, (byte) 21));
                break;
            case 1:
                ((m59) view).b(j);
                break;
            default:
                mdc mdcVar = (mdc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(mdcVar.getContext(), j, a9b.a((l99) mdcVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g82(m59 m59Var, kqb kqbVar) {
        super(kqbVar, false);
        this.T = m59Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g82(h82 h82Var) {
        super(null, true);
        this.T = h82Var;
    }
}
