// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class m52 extends cg6 {
    public final /* synthetic */ byte E = 1;
    public final /* synthetic */ kr7 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m52(ag6 ag6Var, Context context, atb atbVar, boolean z) {
        super(atbVar, context, false, z);
        this.F = ag6Var;
    }

    @Override // cc9
    public final void f() {
        byte b = this.E;
        kr7 kr7Var = this.F;
        switch (b) {
            case 0:
                p52 p52Var = (p52) kr7Var;
                m52 m52Var = p52Var.i0;
                sqa sqaVar = p52Var.N;
                if (sqaVar != null) {
                    sqaVar.setShowSearchProgress(m52Var.w);
                }
                TextView textView = p52Var.M;
                if (textView != null) {
                    textView.setText(ue6.a0(null, null, 2131747886, m52Var.h));
                }
                super.f();
                break;
            default:
                ag6 ag6Var = (ag6) kr7Var;
                sqa sqaVar2 = ag6Var.r;
                if (sqaVar2 != null) {
                    sqaVar2.setShowSearchProgress(ag6Var.T.w);
                }
                TextView textView2 = ag6Var.n;
                if (textView2 != null) {
                    textView2.setText(ue6.a0(null, null, 2131747886, ag6Var.T.h));
                }
                super.f();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m52(p52 p52Var, Context context, atb atbVar, boolean z) {
        super(atbVar, context, z, false);
        this.F = p52Var;
    }
}
