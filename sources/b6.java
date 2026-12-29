// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class b6 extends f6 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(rl3 rl3Var, Context context, tm4 tm4Var) {
        super(context, null, tm4Var);
        this.e = rl3Var;
    }

    @Override // f6, vk9
    public final void g(wk9 wk9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.g(wk9Var);
                float totalVisibility = getTotalVisibility();
                a6 a6Var = ((y30) frameLayout).J0;
                if (a6Var != null) {
                    a6Var.setTranslationY(totalVisibility * nm.M(-11.0f));
                    break;
                }
                break;
            default:
                super.g(wk9Var);
                ((rl3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(y30 y30Var, Context context, ule uleVar, tm4 tm4Var) {
        super(context, uleVar, tm4Var);
        this.e = y30Var;
    }
}
