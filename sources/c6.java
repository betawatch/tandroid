// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class c6 extends g6 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(qk3 qk3Var, Context context, hl4 hl4Var) {
        super(context, null, hl4Var);
        this.e = qk3Var;
    }

    @Override // g6, zi9
    public final void h(aj9 aj9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.h(aj9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((f30) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * bm.M(-11.0f));
                    break;
                }
                break;
            default:
                super.h(aj9Var);
                ((qk3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(f30 f30Var, Context context, iwb iwbVar, hl4 hl4Var) {
        super(context, iwbVar, hl4Var);
        this.e = f30Var;
    }
}
