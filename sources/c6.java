// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class c6 extends g6 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(to3 to3Var, Context context, tq4 tq4Var) {
        super(context, null, tq4Var);
        this.e = to3Var;
    }

    @Override // g6, nr9
    public final void e(or9 or9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.e(or9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((p40) frameLayout).J0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * cn.M(-11.0f));
                    break;
                }
                break;
            default:
                super.e(or9Var);
                ((to3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(p40 p40Var, Context context, z6c z6cVar, tq4 tq4Var) {
        super(context, z6cVar, tq4Var);
        this.e = p40Var;
    }
}
