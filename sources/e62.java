// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class e62 extends nh6 {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ ut7 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e62(lh6 lh6Var, Context context, nvb nvbVar, boolean z) {
        super(nvbVar, context, false, z);
        this.F = lh6Var;
    }

    @Override // ie9
    public final void f() {
        byte b = this.E;
        ut7 ut7Var = this.F;
        switch (b) {
            case 0:
                h62 h62Var = (h62) ut7Var;
                e62 e62Var = h62Var.i0;
                hta htaVar = h62Var.N;
                if (htaVar != null) {
                    htaVar.setShowSearchProgress(e62Var.w);
                }
                TextView textView = h62Var.M;
                if (textView != null) {
                    textView.setText(fg6.a0(null, null, 2131747844, e62Var.h));
                }
                super.f();
                break;
            default:
                lh6 lh6Var = (lh6) ut7Var;
                hta htaVar2 = lh6Var.r;
                if (htaVar2 != null) {
                    htaVar2.setShowSearchProgress(lh6Var.T.w);
                }
                TextView textView2 = lh6Var.n;
                if (textView2 != null) {
                    textView2.setText(fg6.a0(null, null, 2131747844, lh6Var.T.h));
                }
                super.f();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e62(h62 h62Var, Context context, nvb nvbVar, boolean z) {
        super(nvbVar, context, z, false);
        this.F = h62Var;
    }
}
