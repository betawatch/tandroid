// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class c6 extends g6 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(dl3 dl3Var, Context context, wl4 wl4Var) {
        super(context, null, wl4Var);
        this.e = dl3Var;
    }

    @Override // g6, wj9
    public final void d(xj9 xj9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.d(xj9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((e30) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * bm.M(-11.0f));
                    break;
                }
                break;
            default:
                super.d(xj9Var);
                ((dl3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(e30 e30Var, Context context, ayb aybVar, wl4 wl4Var) {
        super(context, aybVar, wl4Var);
        this.e = e30Var;
    }
}
