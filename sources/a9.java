// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class a9 extends h77 {
    public final /* synthetic */ byte l = 0;
    public final /* synthetic */ d9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9(d9 d9Var, Context context, rlb rlbVar, View view) {
        super(context, rlbVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = d9Var;
        if ((rlbVar.A.x & 32) != 32) {
            View view2 = d9Var.r;
            this.e = view2 == null ? (View) d9Var.n : view2;
        }
        bu9 bu9Var = d9Var.N;
        this.h = bu9Var;
        e77 e77Var = this.i;
        if (e77Var != null) {
            e77Var.h(bu9Var);
        }
    }

    @Override // h77
    public final void c() {
        byte b = this.l;
        d9 d9Var = this.m;
        switch (b) {
            case 0:
                d9Var.K = null;
                super.c();
                break;
            default:
                u67 u67Var = d9Var.c;
                if (u67Var != null) {
                    u67Var.c(true);
                }
                d9Var.J = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9(d9 d9Var, Context context, u67 u67Var, View view) {
        super(context, u67Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = d9Var;
        this.f = 8388613;
        bu9 bu9Var = d9Var.N;
        this.h = bu9Var;
        e77 e77Var = this.i;
        if (e77Var != null) {
            e77Var.h(bu9Var);
        }
    }
}
