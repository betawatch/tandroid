// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class f62 extends qj6 {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ ov7 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f62(oj6 oj6Var, Context context, ayb aybVar, boolean z) {
        super(aybVar, context, false, z);
        this.F = oj6Var;
    }

    @Override // jg9
    public final void f() {
        byte b = this.E;
        ov7 ov7Var = this.F;
        switch (b) {
            case 0:
                i62 i62Var = (i62) ov7Var;
                f62 f62Var = i62Var.i0;
                jva jvaVar = i62Var.N;
                if (jvaVar != null) {
                    jvaVar.setShowSearchProgress(f62Var.w);
                }
                TextView textView = i62Var.M;
                if (textView != null) {
                    textView.setText(ii6.a0(null, null, 2131747811, f62Var.h));
                }
                super.f();
                break;
            default:
                oj6 oj6Var = (oj6) ov7Var;
                jva jvaVar2 = oj6Var.r;
                if (jvaVar2 != null) {
                    jvaVar2.setShowSearchProgress(oj6Var.T.w);
                }
                TextView textView2 = oj6Var.n;
                if (textView2 != null) {
                    textView2.setText(ii6.a0(null, null, 2131747811, oj6Var.T.h));
                }
                super.f();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f62(i62 i62Var, Context context, ayb aybVar, boolean z) {
        super(aybVar, context, z, false);
        this.F = i62Var;
    }
}
