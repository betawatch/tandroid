// default package

import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u30 extends x30 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ Activity I;
    public final /* synthetic */ d40 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u30(d40 d40Var, Activity activity, Activity activity2, byte b) {
        super(activity);
        this.H = b;
        this.J = d40Var;
        this.I = activity2;
    }

    @Override // x30
    public final TextView a() {
        byte b = this.H;
        d40 d40Var = this.J;
        Activity activity = this.I;
        switch (b) {
            case 0:
                hn6 hn6Var = new hn6(activity);
                fwe.X(hn6Var, eve.xj, d40Var.K0);
                hn6Var.setTextSize(1, 17.0f);
                hn6Var.setTypeface(pm.o());
                hn6Var.setEllipsize(TextUtils.TruncateAt.END);
                hn6Var.setSingleLine(true);
                return hn6Var;
            default:
                hn6 hn6Var2 = new hn6(activity);
                fwe.X(hn6Var2, eve.Bj, d40Var.K0);
                hn6Var2.setTextSize(1, 13.0f);
                hn6Var2.setEllipsize(TextUtils.TruncateAt.END);
                hn6Var2.setSingleLine(true);
                hn6Var2.setPadding(pm.M(6.0f), 0, pm.M(6.0f), pm.M(1.0f));
                int i = eve.c6;
                km9 W = eve.W(eve.u0(i, d40Var.K0), pm.M(4.0f), pm.M(4.0f));
                bwe M = fwe.M(i);
                ave aveVar = d40Var.K0;
                hn6Var2.setBackground(W);
                fwe.j(hn6Var2, W, null, M, aveVar);
                hn6Var2.setOnClickListener(new s(this, hn6Var2, (byte) 21));
                return hn6Var2;
        }
    }
}
