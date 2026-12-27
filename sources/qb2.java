// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qb2 extends bpb {
    public final /* synthetic */ byte S = 0;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb2(xde xdeVar) {
        super(null, false);
        this.T = xdeVar;
    }

    @Override // bpb
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                rb2 rb2Var = (rb2) view;
                rb2Var.L.getOrCreateStoryViewer().H(rb2Var.getContext(), j, new te1(this, (byte) 23));
                break;
            case 1:
                ((tj9) view).b(j);
                break;
            default:
                xde xdeVar = (xde) view;
                e R = LaunchActivity.R();
                if (R != null) {
                    R.getOrCreateStoryViewer().getClass();
                    R.getOrCreateStoryViewer().H(xdeVar.getContext(), j, vob.a((pn9) xdeVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb2(tj9 tj9Var, bqd bqdVar) {
        super(bqdVar, false);
        this.T = tj9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb2(rb2 rb2Var) {
        super(null, true);
        this.T = rb2Var;
    }
}
