// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class b9 extends ca7 {
    public final /* synthetic */ byte l = 0;
    public final /* synthetic */ e9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(e9 e9Var, Context context, nqb nqbVar, View view) {
        super(context, nqbVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = e9Var;
        if ((nqbVar.A.x & 32) != 32) {
            View view2 = e9Var.r;
            this.e = view2 == null ? (View) e9Var.n : view2;
        }
        vx9 vx9Var = e9Var.N;
        this.h = vx9Var;
        z97 z97Var = this.i;
        if (z97Var != null) {
            z97Var.h(vx9Var);
        }
    }

    @Override // ca7
    public final void c() {
        byte b = this.l;
        e9 e9Var = this.m;
        switch (b) {
            case 0:
                e9Var.K = null;
                super.c();
                break;
            default:
                p97 p97Var = e9Var.c;
                if (p97Var != null) {
                    p97Var.c(true);
                }
                e9Var.J = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(e9 e9Var, Context context, p97 p97Var, View view) {
        super(context, p97Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = e9Var;
        this.f = 8388613;
        vx9 vx9Var = e9Var.N;
        this.h = vx9Var;
        z97 z97Var = this.i;
        if (z97Var != null) {
            z97Var.h(vx9Var);
        }
    }
}
