// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class b9 extends qe7 {
    public final /* synthetic */ byte l = 1;
    public final /* synthetic */ e9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(e9 e9Var, Context context, gwb gwbVar, View view) {
        super(context, gwbVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = e9Var;
        if ((gwbVar.A.x & 32) != 32) {
            View view2 = e9Var.r;
            this.e = view2 == null ? (View) e9Var.n : view2;
        }
        y2a y2aVar = e9Var.Q;
        this.h = y2aVar;
        ne7 ne7Var = this.i;
        if (ne7Var != null) {
            ne7Var.h(y2aVar);
        }
    }

    @Override // qe7
    public final void c() {
        byte b = this.l;
        e9 e9Var = this.m;
        switch (b) {
            case 0:
                e9Var.N = null;
                super.c();
                break;
            default:
                de7 de7Var = e9Var.c;
                if (de7Var != null) {
                    de7Var.c(true);
                }
                e9Var.M = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(e9 e9Var, Context context, de7 de7Var, View view) {
        super(context, de7Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = e9Var;
        this.f = 8388613;
        y2a y2aVar = e9Var.Q;
        this.h = y2aVar;
        ne7 ne7Var = this.i;
        if (ne7Var != null) {
            ne7Var.h(y2aVar);
        }
    }
}
