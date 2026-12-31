// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class b9 extends c67 {
    public final /* synthetic */ byte l = 0;
    public final /* synthetic */ e9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(e9 e9Var, Context context, chb chbVar, View view) {
        super(context, chbVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = e9Var;
        if ((chbVar.A.x & 32) != 32) {
            View view2 = e9Var.r;
            this.e = view2 == null ? (View) e9Var.n : view2;
        }
        tq9 tq9Var = e9Var.Q;
        this.h = tq9Var;
        z57 z57Var = this.i;
        if (z57Var != null) {
            z57Var.h(tq9Var);
        }
    }

    @Override // c67
    public final void c() {
        byte b = this.l;
        e9 e9Var = this.m;
        switch (b) {
            case 0:
                e9Var.N = null;
                super.c();
                break;
            default:
                p57 p57Var = e9Var.c;
                if (p57Var != null) {
                    p57Var.c(true);
                }
                e9Var.M = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(e9 e9Var, Context context, p57 p57Var, View view) {
        super(context, p57Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = e9Var;
        this.f = 8388613;
        tq9 tq9Var = e9Var.Q;
        this.h = tq9Var;
        z57 z57Var = this.i;
        if (z57Var != null) {
            z57Var.h(tq9Var);
        }
    }
}
