// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class b9 extends u87 {
    public final /* synthetic */ byte l = 1;
    public final /* synthetic */ e9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(e9 e9Var, Context context, unb unbVar, View view) {
        super(context, unbVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = e9Var;
        if ((unbVar.A.x & 32) != 32) {
            View view2 = e9Var.r;
            this.e = view2 == null ? (View) e9Var.n : view2;
        }
        vv9 vv9Var = e9Var.N;
        this.h = vv9Var;
        r87 r87Var = this.i;
        if (r87Var != null) {
            r87Var.h(vv9Var);
        }
    }

    @Override // u87
    public final void c() {
        byte b = this.l;
        e9 e9Var = this.m;
        switch (b) {
            case 0:
                e9Var.K = null;
                super.c();
                break;
            default:
                h87 h87Var = e9Var.c;
                if (h87Var != null) {
                    h87Var.c(true);
                }
                e9Var.J = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(e9 e9Var, Context context, h87 h87Var, View view) {
        super(context, h87Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = e9Var;
        this.f = 8388613;
        vv9 vv9Var = e9Var.N;
        this.h = vv9Var;
        r87 r87Var = this.i;
        if (r87Var != null) {
            r87Var.h(vv9Var);
        }
    }
}
