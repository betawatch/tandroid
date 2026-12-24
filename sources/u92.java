// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class u92 extends lib {
    public final /* synthetic */ byte S = 1;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u92(wnc wncVar) {
        super(null, false);
        this.T = wncVar;
    }

    @Override // lib
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                v92 v92Var = (v92) view;
                v92Var.I.getOrCreateStoryViewer().H(v92Var.getContext(), j, new bf1(this, (byte) 21));
                break;
            case 1:
                ((ee9) view).b(j);
                break;
            default:
                wnc wncVar = (wnc) view;
                e R = LaunchActivity.R();
                if (R != null) {
                    R.getOrCreateStoryViewer().getClass();
                    R.getOrCreateStoryViewer().H(wncVar.getContext(), j, gib.a((bi9) wncVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u92(ee9 ee9Var, k0c k0cVar) {
        super(k0cVar, false);
        this.T = ee9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u92(v92 v92Var) {
        super(null, true);
        this.T = v92Var;
    }
}
