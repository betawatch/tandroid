// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class c6 extends f6 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(hk3 hk3Var, Context context, qk4 qk4Var) {
        super(context, null, qk4Var);
        this.e = hk3Var;
    }

    @Override // f6, gg9
    public final void e(hg9 hg9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.e(hg9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((v20) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * pl.M(-11.0f));
                    break;
                }
                break;
            default:
                super.e(hg9Var);
                ((hk3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(v20 v20Var, Context context, stb stbVar, qk4 qk4Var) {
        super(context, stbVar, qk4Var);
        this.e = v20Var;
    }
}
