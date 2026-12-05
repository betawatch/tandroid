// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class c6 extends f6 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(gk3 gk3Var, Context context, bl4 bl4Var) {
        super(context, null, bl4Var);
        this.e = gk3Var;
    }

    @Override // f6, lh9
    public final void e(mh9 mh9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.e(mh9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((v20) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * pl.M(-11.0f));
                    break;
                }
                break;
            default:
                super.e(mh9Var);
                ((gk3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(v20 v20Var, Context context, hvb hvbVar, bl4 bl4Var) {
        super(context, hvbVar, bl4Var);
        this.e = v20Var;
    }
}
