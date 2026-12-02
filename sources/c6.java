// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class c6 extends f6 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(nj3 nj3Var, Context context, wj4 wj4Var) {
        super(context, null, wj4Var);
        this.e = nj3Var;
    }

    @Override // f6, qf9
    public final void e(rf9 rf9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.e(rf9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((h20) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * gl.M(-11.0f));
                    break;
                }
                break;
            default:
                super.e(rf9Var);
                ((nj3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(h20 h20Var, Context context, atb atbVar, wj4 wj4Var) {
        super(context, atbVar, wj4Var);
        this.e = h20Var;
    }
}
