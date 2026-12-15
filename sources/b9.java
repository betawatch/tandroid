// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class b9 extends x87 {
    public final /* synthetic */ byte l = 0;
    public final /* synthetic */ e9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(e9 e9Var, Context context, bob bobVar, View view) {
        super(context, bobVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = e9Var;
        if ((bobVar.A.x & 32) != 32) {
            View view2 = e9Var.r;
            this.e = view2 == null ? (View) e9Var.n : view2;
        }
        yv9 yv9Var = e9Var.N;
        this.h = yv9Var;
        u87 u87Var = this.i;
        if (u87Var != null) {
            u87Var.h(yv9Var);
        }
    }

    @Override // x87
    public final void c() {
        byte b = this.l;
        e9 e9Var = this.m;
        switch (b) {
            case 0:
                e9Var.K = null;
                super.c();
                break;
            default:
                k87 k87Var = e9Var.c;
                if (k87Var != null) {
                    k87Var.c(true);
                }
                e9Var.J = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(e9 e9Var, Context context, k87 k87Var, View view) {
        super(context, k87Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = e9Var;
        this.f = 8388613;
        yv9 yv9Var = e9Var.N;
        this.h = yv9Var;
        u87 u87Var = this.i;
        if (u87Var != null) {
            u87Var.h(yv9Var);
        }
    }
}
