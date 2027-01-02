// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class fh1 extends bh5 {
    public final x76 r;

    public fh1(Context context, ave aveVar) {
        super(context, aveVar);
        x76 x76Var = new x76(context, aveVar);
        this.r = x76Var;
        x76Var.setTextSize(1, 14.0f);
        fwe.X(x76Var, eve.t6, aveVar);
        fwe.G(x76Var, eve.F6, aveVar);
        x76Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        addView(x76Var, f2i.d(-2, -2.0f, (md6.a0 ? 3 : 5) | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
