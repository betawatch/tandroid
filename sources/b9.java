// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class b9 extends a97 {
    public final /* synthetic */ byte l = 0;
    public final /* synthetic */ e9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(e9 e9Var, Context context, gob gobVar, View view) {
        super(context, gobVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = e9Var;
        if ((gobVar.A.x & 32) != 32) {
            View view2 = e9Var.r;
            this.e = view2 == null ? (View) e9Var.n : view2;
        }
        bw9 bw9Var = e9Var.N;
        this.h = bw9Var;
        x87 x87Var = this.i;
        if (x87Var != null) {
            x87Var.h(bw9Var);
        }
    }

    @Override // a97
    public final void c() {
        byte b = this.l;
        e9 e9Var = this.m;
        switch (b) {
            case 0:
                e9Var.K = null;
                super.c();
                break;
            default:
                n87 n87Var = e9Var.c;
                if (n87Var != null) {
                    n87Var.c(true);
                }
                e9Var.J = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(e9 e9Var, Context context, n87 n87Var, View view) {
        super(context, n87Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = e9Var;
        this.f = 8388613;
        bw9 bw9Var = e9Var.N;
        this.h = bw9Var;
        x87 x87Var = this.i;
        if (x87Var != null) {
            x87Var.h(bw9Var);
        }
    }
}
