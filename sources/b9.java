// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class b9 extends uf7 {
    public final /* synthetic */ byte l = 0;
    public final /* synthetic */ e9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(e9 e9Var, Context context, byb bybVar, View view) {
        super(context, bybVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = e9Var;
        if ((bybVar.A.x & 32) != 32) {
            View view2 = e9Var.r;
            this.e = view2 == null ? (View) e9Var.n : view2;
        }
        g4a g4aVar = e9Var.Q;
        this.h = g4aVar;
        rf7 rf7Var = this.i;
        if (rf7Var != null) {
            rf7Var.h(g4aVar);
        }
    }

    @Override // uf7
    public final void c() {
        byte b = this.l;
        e9 e9Var = this.m;
        switch (b) {
            case 0:
                e9Var.N = null;
                super.c();
                break;
            default:
                hf7 hf7Var = e9Var.c;
                if (hf7Var != null) {
                    hf7Var.c(true);
                }
                e9Var.M = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(e9 e9Var, Context context, hf7 hf7Var, View view) {
        super(context, hf7Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = e9Var;
        this.f = 8388613;
        g4a g4aVar = e9Var.Q;
        this.h = g4aVar;
        rf7 rf7Var = this.i;
        if (rf7Var != null) {
            rf7Var.h(g4aVar);
        }
    }
}
