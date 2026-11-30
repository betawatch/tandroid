// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v42 extends ff6 {
    public final /* synthetic */ byte E = 1;
    public final /* synthetic */ hq7 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v42(df6 df6Var, Context context, trb trbVar, boolean z) {
        super(trbVar, context, false, z);
        this.F = df6Var;
    }

    @Override // xa9
    public final void f() {
        byte b = this.E;
        hq7 hq7Var = this.F;
        switch (b) {
            case 0:
                x42 x42Var = (x42) hq7Var;
                v42 v42Var = x42Var.O;
                r7 r7Var = x42Var.x;
                if (r7Var != null) {
                    r7Var.setShowSearchProgress(v42Var.w);
                }
                TextView textView = x42Var.w;
                if (textView != null) {
                    textView.setText(xd6.a0(null, null, 2131747888, v42Var.h));
                }
                super.f();
                break;
            default:
                df6 df6Var = (df6) hq7Var;
                kpa kpaVar = df6Var.r;
                if (kpaVar != null) {
                    kpaVar.setShowSearchProgress(df6Var.T.w);
                }
                TextView textView2 = df6Var.n;
                if (textView2 != null) {
                    textView2.setText(xd6.a0(null, null, 2131747888, df6Var.T.h));
                }
                super.f();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v42(x42 x42Var, Context context, trb trbVar, boolean z) {
        super(trbVar, context, z, false);
        this.F = x42Var;
    }
}
