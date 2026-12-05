// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kp4 {
    public final LinearLayout a;
    public final int b;
    public final int c;
    public final Context d;
    public final /* synthetic */ lp4 e;

    public kp4(lp4 lp4Var, Context context, int i) {
        this.e = lp4Var;
        this.d = context;
        this.b = i;
        int M = pl.M(18.0f);
        this.c = M;
        np4 np4Var = lp4Var.Q;
        ap4 ap4Var = np4.p;
        LinearLayout b = np4Var.b(context, null, true, false, false);
        b.setPadding(M, 0, M, 0);
        this.a = b;
    }
}
