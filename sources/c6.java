// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class c6 extends f6 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(nj3 nj3Var, Context context, wj4 wj4Var) {
        super(context, null, wj4Var);
        this.e = nj3Var;
    }

    @Override // f6, pf9
    public final void e(qf9 qf9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.e(qf9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((h20) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * gl.M(-11.0f));
                    break;
                }
                break;
            default:
                super.e(qf9Var);
                ((nj3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(h20 h20Var, Context context, ysb ysbVar, wj4 wj4Var) {
        super(context, ysbVar, wj4Var);
        this.e = h20Var;
    }
}
