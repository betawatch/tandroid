// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c6 extends g6 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(pk3 pk3Var, Context context, hl4 hl4Var) {
        super(context, null, hl4Var);
        this.e = pk3Var;
    }

    @Override // g6, qi9
    public final void h(ri9 ri9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.h(ri9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((e30) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * am.M(-11.0f));
                    break;
                }
                break;
            default:
                super.h(ri9Var);
                ((pk3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(e30 e30Var, Context context, ewb ewbVar, hl4 hl4Var) {
        super(context, ewbVar, hl4Var);
        this.e = e30Var;
    }
}
