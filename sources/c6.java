// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class c6 extends g6 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(oo3 oo3Var, Context context, mq4 mq4Var) {
        super(context, null, mq4Var);
        this.e = oo3Var;
    }

    @Override // g6, hs9
    public final void g(is9 is9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.g(is9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((n40) frameLayout).J0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * an.M(-11.0f));
                    break;
                }
                break;
            default:
                super.g(is9Var);
                ((oo3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(n40 n40Var, Context context, krd krdVar, mq4 mq4Var) {
        super(context, krdVar, mq4Var);
        this.e = n40Var;
    }
}
