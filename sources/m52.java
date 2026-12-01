// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class m52 extends dg6 {
    public final /* synthetic */ byte E = 1;
    public final /* synthetic */ jr7 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m52(bg6 bg6Var, Context context, ysb ysbVar, boolean z) {
        super(ysbVar, context, false, z);
        this.F = bg6Var;
    }

    @Override // bc9
    public final void f() {
        byte b = this.E;
        jr7 jr7Var = this.F;
        switch (b) {
            case 0:
                p52 p52Var = (p52) jr7Var;
                m52 m52Var = p52Var.i0;
                rqa rqaVar = p52Var.N;
                if (rqaVar != null) {
                    rqaVar.setShowSearchProgress(m52Var.w);
                }
                TextView textView = p52Var.M;
                if (textView != null) {
                    textView.setText(ve6.a0(null, null, 2131747888, m52Var.h));
                }
                super.f();
                break;
            default:
                bg6 bg6Var = (bg6) jr7Var;
                rqa rqaVar2 = bg6Var.r;
                if (rqaVar2 != null) {
                    rqaVar2.setShowSearchProgress(bg6Var.T.w);
                }
                TextView textView2 = bg6Var.n;
                if (textView2 != null) {
                    textView2.setText(ve6.a0(null, null, 2131747888, bg6Var.T.h));
                }
                super.f();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m52(p52 p52Var, Context context, ysb ysbVar, boolean z) {
        super(ysbVar, context, z, false);
        this.F = p52Var;
    }
}
