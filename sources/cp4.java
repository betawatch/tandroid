// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class cp4 {
    public final LinearLayout a;
    public final int b;
    public final int c;
    public final Context d;
    public final /* synthetic */ dp4 e;

    public cp4(dp4 dp4Var, Context context, int i) {
        this.e = dp4Var;
        this.d = context;
        this.b = i;
        int M = pl.M(18.0f);
        this.c = M;
        fp4 fp4Var = dp4Var.Q;
        so4 so4Var = fp4.p;
        LinearLayout b = fp4Var.b(context, null, true, false, false);
        b.setPadding(M, 0, M, 0);
        this.a = b;
    }
}
