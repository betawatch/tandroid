// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class c6 extends f6 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(ui3 ui3Var, Context context, zi4 zi4Var) {
        super(context, null, zi4Var);
        this.e = ui3Var;
    }

    @Override // f6, le9
    public final void e(me9 me9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.e(me9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((x10) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * hl.M(-11.0f));
                    break;
                }
                break;
            default:
                super.e(me9Var);
                ((ui3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(x10 x10Var, Context context, trb trbVar, zi4 zi4Var) {
        super(context, trbVar, zi4Var);
        this.e = x10Var;
    }
}
