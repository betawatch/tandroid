// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rb2 extends aqb {
    public final /* synthetic */ byte S = 2;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb2(jfe jfeVar) {
        super(null, false);
        this.T = jfeVar;
    }

    @Override // aqb
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                sb2 sb2Var = (sb2) view;
                sb2Var.L.getOrCreateStoryViewer().H(sb2Var.getContext(), j, new ue1(this, (byte) 23));
                break;
            case 1:
                ((tk9) view).b(j);
                break;
            default:
                jfe jfeVar = (jfe) view;
                e R = LaunchActivity.R();
                if (R != null) {
                    R.getOrCreateStoryViewer().getClass();
                    R.getOrCreateStoryViewer().H(jfeVar.getContext(), j, vpb.a((oo9) jfeVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb2(tk9 tk9Var, krd krdVar) {
        super(krdVar, false);
        this.T = tk9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb2(sb2 sb2Var) {
        super(null, true);
        this.T = sb2Var;
    }
}
