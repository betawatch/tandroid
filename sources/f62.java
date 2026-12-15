// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class f62 extends pj6 {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ nv7 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f62(nj6 nj6Var, Context context, yxb yxbVar, boolean z) {
        super(yxbVar, context, false, z);
        this.F = nj6Var;
    }

    @Override // ig9
    public final void f() {
        byte b = this.E;
        nv7 nv7Var = this.F;
        switch (b) {
            case 0:
                i62 i62Var = (i62) nv7Var;
                f62 f62Var = i62Var.i0;
                iva ivaVar = i62Var.N;
                if (ivaVar != null) {
                    ivaVar.setShowSearchProgress(f62Var.w);
                }
                TextView textView = i62Var.M;
                if (textView != null) {
                    textView.setText(hi6.a0(null, null, 2131747811, f62Var.h));
                }
                super.f();
                break;
            default:
                nj6 nj6Var = (nj6) nv7Var;
                iva ivaVar2 = nj6Var.r;
                if (ivaVar2 != null) {
                    ivaVar2.setShowSearchProgress(nj6Var.T.w);
                }
                TextView textView2 = nj6Var.n;
                if (textView2 != null) {
                    textView2.setText(hi6.a0(null, null, 2131747811, nj6Var.T.h));
                }
                super.f();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f62(i62 i62Var, Context context, yxb yxbVar, boolean z) {
        super(yxbVar, context, z, false);
        this.F = i62Var;
    }
}
