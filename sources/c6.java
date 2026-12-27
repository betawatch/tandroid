// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c6 extends g6 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(no3 no3Var, Context context, lq4 lq4Var) {
        super(context, null, lq4Var);
        this.e = no3Var;
    }

    @Override // g6, ir9
    public final void g(jr9 jr9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.g(jr9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((n40) frameLayout).J0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * an.M(-11.0f));
                    break;
                }
                break;
            default:
                super.g(jr9Var);
                ((no3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(n40 n40Var, Context context, bqd bqdVar, lq4 lq4Var) {
        super(context, bqdVar, lq4Var);
        this.e = n40Var;
    }
}
