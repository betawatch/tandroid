// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f62 extends sj6 {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ qv7 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f62(qj6 qj6Var, Context context, cyb cybVar, boolean z) {
        super(cybVar, context, false, z);
        this.F = qj6Var;
    }

    @Override // lg9
    public final void f() {
        byte b = this.E;
        qv7 qv7Var = this.F;
        switch (b) {
            case 0:
                i62 i62Var = (i62) qv7Var;
                f62 f62Var = i62Var.i0;
                lva lvaVar = i62Var.N;
                if (lvaVar != null) {
                    lvaVar.setShowSearchProgress(f62Var.w);
                }
                TextView textView = i62Var.M;
                if (textView != null) {
                    textView.setText(ki6.a0(null, null, 2131747811, f62Var.h));
                }
                super.f();
                break;
            default:
                qj6 qj6Var = (qj6) qv7Var;
                lva lvaVar2 = qj6Var.r;
                if (lvaVar2 != null) {
                    lvaVar2.setShowSearchProgress(qj6Var.T.w);
                }
                TextView textView2 = qj6Var.n;
                if (textView2 != null) {
                    textView2.setText(ki6.a0(null, null, 2131747811, qj6Var.T.h));
                }
                super.f();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f62(i62 i62Var, Context context, cyb cybVar, boolean z) {
        super(cybVar, context, z, false);
        this.F = i62Var;
    }
}
