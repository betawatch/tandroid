// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d6 extends h6 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(bk3 bk3Var, Context context, gk4 gk4Var) {
        super(context, null, gk4Var);
        this.e = bk3Var;
    }

    @Override // h6, kf9
    public final void g(lf9 lf9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.g(lf9Var);
                float totalVisibility = getTotalVisibility();
                c6 c6Var = ((t30) frameLayout).J0;
                if (c6Var != null) {
                    c6Var.setTranslationY(totalVisibility * pm.M(-11.0f));
                    break;
                }
                break;
            default:
                super.g(lf9Var);
                ((bk3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(t30 t30Var, Context context, wue wueVar, gk4 gk4Var) {
        super(context, wueVar, gk4Var);
        this.e = t30Var;
    }
}
