// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class c6 extends g6 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(cl3 cl3Var, Context context, sl4 sl4Var) {
        super(context, null, sl4Var);
        this.e = cl3Var;
    }

    @Override // g6, tl9
    public final void d(ul9 ul9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.d(ul9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((e30) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * bm.M(-11.0f));
                    break;
                }
                break;
            default:
                super.d(ul9Var);
                ((cl3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(e30 e30Var, Context context, k0c k0cVar, sl4 sl4Var) {
        super(context, k0cVar, sl4Var);
        this.e = e30Var;
    }
}
