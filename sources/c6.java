// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class c6 extends g6 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(cl3 cl3Var, Context context, tl4 tl4Var) {
        super(context, null, tl4Var);
        this.e = cl3Var;
    }

    @Override // g6, sj9
    public final void d(tj9 tj9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.d(tj9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((e30) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * bm.M(-11.0f));
                    break;
                }
                break;
            default:
                super.d(tj9Var);
                ((cl3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(e30 e30Var, Context context, rxb rxbVar, tl4 tl4Var) {
        super(context, rxbVar, tl4Var);
        this.e = e30Var;
    }
}
