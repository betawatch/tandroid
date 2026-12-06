// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c6 extends g6 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(mk3 mk3Var, Context context, dl4 dl4Var) {
        super(context, null, dl4Var);
        this.e = mk3Var;
    }

    @Override // g6, wh9
    public final void h(xh9 xh9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.h(xh9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((a30) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * ul.M(-11.0f));
                    break;
                }
                break;
            default:
                super.h(xh9Var);
                ((mk3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(a30 a30Var, Context context, nvb nvbVar, dl4 dl4Var) {
        super(context, nvbVar, dl4Var);
        this.e = a30Var;
    }
}
