// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class c6 extends g6 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(dl3 dl3Var, Context context, vl4 vl4Var) {
        super(context, null, vl4Var);
        this.e = dl3Var;
    }

    @Override // g6, vj9
    public final void d(wj9 wj9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.d(wj9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((e30) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * bm.M(-11.0f));
                    break;
                }
                break;
            default:
                super.d(wj9Var);
                ((dl3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(e30 e30Var, Context context, yxb yxbVar, vl4 vl4Var) {
        super(context, yxbVar, vl4Var);
        this.e = e30Var;
    }
}
