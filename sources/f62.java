// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class f62 extends nj6 {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ kv7 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f62(lj6 lj6Var, Context context, rxb rxbVar, boolean z) {
        super(rxbVar, context, false, z);
        this.F = lj6Var;
    }

    @Override // fg9
    public final void f() {
        byte b = this.E;
        kv7 kv7Var = this.F;
        switch (b) {
            case 0:
                i62 i62Var = (i62) kv7Var;
                f62 f62Var = i62Var.i0;
                fva fvaVar = i62Var.N;
                if (fvaVar != null) {
                    fvaVar.setShowSearchProgress(f62Var.w);
                }
                TextView textView = i62Var.M;
                if (textView != null) {
                    textView.setText(fi6.a0(null, null, 2131747811, f62Var.h));
                }
                super.f();
                break;
            default:
                lj6 lj6Var = (lj6) kv7Var;
                fva fvaVar2 = lj6Var.r;
                if (fvaVar2 != null) {
                    fvaVar2.setShowSearchProgress(lj6Var.T.w);
                }
                TextView textView2 = lj6Var.n;
                if (textView2 != null) {
                    textView2.setText(fi6.a0(null, null, 2131747811, lj6Var.T.h));
                }
                super.f();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f62(i62 i62Var, Context context, rxb rxbVar, boolean z) {
        super(rxbVar, context, z, false);
        this.F = i62Var;
    }
}
