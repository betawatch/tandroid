// default package

import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v30 extends y30 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ Activity I;
    public final /* synthetic */ e40 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v30(e40 e40Var, Activity activity, Activity activity2, byte b) {
        super(activity);
        this.H = b;
        this.J = e40Var;
        this.I = activity2;
    }

    @Override // y30
    public final TextView a() {
        byte b = this.H;
        e40 e40Var = this.J;
        Activity activity = this.I;
        switch (b) {
            case 0:
                np6 np6Var = new np6(activity);
                bwe.X(np6Var, ave.xj, e40Var.K0);
                np6Var.setTextSize(1, 17.0f);
                np6Var.setTypeface(pm.o());
                np6Var.setEllipsize(TextUtils.TruncateAt.END);
                np6Var.setSingleLine(true);
                return np6Var;
            default:
                np6 np6Var2 = new np6(activity);
                bwe.X(np6Var2, ave.Bj, e40Var.K0);
                np6Var2.setTextSize(1, 13.0f);
                np6Var2.setEllipsize(TextUtils.TruncateAt.END);
                np6Var2.setSingleLine(true);
                np6Var2.setPadding(pm.M(6.0f), 0, pm.M(6.0f), pm.M(1.0f));
                int i = ave.c6;
                rq9 W = ave.W(ave.u0(i, e40Var.K0), pm.M(4.0f), pm.M(4.0f));
                xve M = bwe.M(i);
                wue wueVar = e40Var.K0;
                np6Var2.setBackground(W);
                bwe.j(np6Var2, W, null, M, wueVar);
                np6Var2.setOnClickListener(new s(this, np6Var2, (byte) 21));
                return np6Var2;
        }
    }
}
