// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class c6 extends f6 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(gk3 gk3Var, Context context, pk4 pk4Var) {
        super(context, null, pk4Var);
        this.e = gk3Var;
    }

    @Override // f6, fg9
    public final void e(gg9 gg9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.e(gg9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((u20) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * ol.M(-11.0f));
                    break;
                }
                break;
            default:
                super.e(gg9Var);
                ((gk3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(u20 u20Var, Context context, rtb rtbVar, pk4 pk4Var) {
        super(context, rtbVar, pk4Var);
        this.e = u20Var;
    }
}
