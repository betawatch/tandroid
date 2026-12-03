// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class c6 extends f6 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(gk3 gk3Var, Context context, qk4 qk4Var) {
        super(context, null, qk4Var);
        this.e = gk3Var;
    }

    @Override // f6, gg9
    public final void e(hg9 hg9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.e(hg9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((u20) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * ol.M(-11.0f));
                    break;
                }
                break;
            default:
                super.e(hg9Var);
                ((gk3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(u20 u20Var, Context context, stb stbVar, qk4 qk4Var) {
        super(context, stbVar, qk4Var);
        this.e = u20Var;
    }
}
