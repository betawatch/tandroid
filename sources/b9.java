// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class b9 extends s37 {
    public final /* synthetic */ byte l = 1;
    public final /* synthetic */ e9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(e9 e9Var, Context context, ubb ubbVar, View view) {
        super(context, ubbVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = e9Var;
        if ((ubbVar.A.x & 32) != 32) {
            View view2 = e9Var.r;
            this.e = view2 == null ? (View) e9Var.n : view2;
        }
        mm9 mm9Var = e9Var.Q;
        this.h = mm9Var;
        p37 p37Var = this.i;
        if (p37Var != null) {
            p37Var.g(mm9Var);
        }
    }

    @Override // s37
    public final void c() {
        byte b = this.l;
        e9 e9Var = this.m;
        switch (b) {
            case 0:
                e9Var.N = null;
                super.c();
                break;
            default:
                f37 f37Var = e9Var.c;
                if (f37Var != null) {
                    f37Var.c(true);
                }
                e9Var.M = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(e9 e9Var, Context context, f37 f37Var, View view) {
        super(context, f37Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = e9Var;
        this.f = 8388613;
        mm9 mm9Var = e9Var.Q;
        this.h = mm9Var;
        p37 p37Var = this.i;
        if (p37Var != null) {
            p37Var.g(mm9Var);
        }
    }
}
