// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class c6 extends f6 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(pj3 pj3Var, Context context, bj4 bj4Var) {
        super(context, null, bj4Var);
        this.e = pj3Var;
    }

    @Override // f6, od9
    public final void f(pd9 pd9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.f(pd9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((x20) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * hm.L(-11.0f));
                    break;
                }
                break;
            default:
                super.f(pd9Var);
                ((pj3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(x20 x20Var, Context context, wqb wqbVar, bj4 bj4Var) {
        super(context, wqbVar, bj4Var);
        this.e = x20Var;
    }
}
