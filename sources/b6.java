// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class b6 extends f6 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(ql3 ql3Var, Context context, sm4 sm4Var) {
        super(context, null, sm4Var);
        this.e = ql3Var;
    }

    @Override // f6, dj9
    public final void g(ej9 ej9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.g(ej9Var);
                float totalVisibility = getTotalVisibility();
                a6 a6Var = ((y30) frameLayout).J0;
                if (a6Var != null) {
                    a6Var.setTranslationY(totalVisibility * nm.M(-11.0f));
                    break;
                }
                break;
            default:
                super.g(ej9Var);
                ((ql3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(y30 y30Var, Context context, wie wieVar, sm4 sm4Var) {
        super(context, wieVar, sm4Var);
        this.e = y30Var;
    }
}
