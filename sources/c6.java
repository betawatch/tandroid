// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class c6 extends f6 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(ri3 ri3Var, Context context, si4 si4Var) {
        super(context, null, si4Var);
        this.e = ri3Var;
    }

    @Override // f6, ed9
    public final void f(fd9 fd9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.f(fd9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((x10) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * gl.M(-11.0f));
                    break;
                }
                break;
            default:
                super.f(fd9Var);
                ((ri3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(x10 x10Var, Context context, kqb kqbVar, si4 si4Var) {
        super(context, kqbVar, si4Var);
        this.e = x10Var;
    }
}
