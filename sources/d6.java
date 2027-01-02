// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d6 extends h6 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(xi3 xi3Var, Context context, mi4 mi4Var) {
        super(context, null, mi4Var);
        this.e = xi3Var;
    }

    @Override // h6, rb9
    public final void h(sb9 sb9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.h(sb9Var);
                float totalVisibility = getTotalVisibility();
                c6 c6Var = ((s30) frameLayout).J0;
                if (c6Var != null) {
                    c6Var.setTranslationY(totalVisibility * pm.M(-11.0f));
                    break;
                }
                break;
            default:
                super.h(sb9Var);
                ((xi3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(s30 s30Var, Context context, ave aveVar, mi4 mi4Var) {
        super(context, aveVar, mi4Var);
        this.e = s30Var;
    }
}
