// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class b9 extends gf7 {
    public final /* synthetic */ byte l = 1;
    public final /* synthetic */ e9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(e9 e9Var, Context context, vwb vwbVar, View view) {
        super(context, vwbVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = e9Var;
        if ((vwbVar.A.x & 32) != 32) {
            View view2 = e9Var.r;
            this.e = view2 == null ? (View) e9Var.n : view2;
        }
        h3a h3aVar = e9Var.Q;
        this.h = h3aVar;
        df7 df7Var = this.i;
        if (df7Var != null) {
            df7Var.h(h3aVar);
        }
    }

    @Override // gf7
    public final void c() {
        byte b = this.l;
        e9 e9Var = this.m;
        switch (b) {
            case 0:
                e9Var.N = null;
                super.c();
                break;
            default:
                te7 te7Var = e9Var.c;
                if (te7Var != null) {
                    te7Var.c(true);
                }
                e9Var.M = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(e9 e9Var, Context context, te7 te7Var, View view) {
        super(context, te7Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = e9Var;
        this.f = 8388613;
        h3a h3aVar = e9Var.Q;
        this.h = h3aVar;
        df7 df7Var = this.i;
        if (df7Var != null) {
            df7Var.h(h3aVar);
        }
    }
}
