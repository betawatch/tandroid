// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class b9 extends y87 {
    public final /* synthetic */ byte l = 0;
    public final /* synthetic */ e9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(e9 e9Var, Context context, eob eobVar, View view) {
        super(context, eobVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = e9Var;
        if ((eobVar.A.x & 32) != 32) {
            View view2 = e9Var.r;
            this.e = view2 == null ? (View) e9Var.n : view2;
        }
        zv9 zv9Var = e9Var.N;
        this.h = zv9Var;
        v87 v87Var = this.i;
        if (v87Var != null) {
            v87Var.h(zv9Var);
        }
    }

    @Override // y87
    public final void c() {
        byte b = this.l;
        e9 e9Var = this.m;
        switch (b) {
            case 0:
                e9Var.K = null;
                super.c();
                break;
            default:
                l87 l87Var = e9Var.c;
                if (l87Var != null) {
                    l87Var.c(true);
                }
                e9Var.J = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(e9 e9Var, Context context, l87 l87Var, View view) {
        super(context, l87Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = e9Var;
        this.f = 8388613;
        zv9 zv9Var = e9Var.N;
        this.h = zv9Var;
        v87 v87Var = this.i;
        if (v87Var != null) {
            v87Var.h(zv9Var);
        }
    }
}
