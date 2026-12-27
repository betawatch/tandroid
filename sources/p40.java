// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p40 extends s40 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ Context I;
    public final /* synthetic */ KeyEvent.Callback J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p40(KeyEvent.Callback callback, Context context, Context context2, byte b) {
        super(context);
        this.H = b;
        this.J = callback;
        this.I = context2;
    }

    @Override // s40
    public final TextView a() {
        byte b = this.H;
        KeyEvent.Callback callback = this.J;
        Context context = this.I;
        switch (b) {
            case 0:
                ly6 ly6Var = new ly6((Activity) context);
                hrd.X(ly6Var, fqd.xj, ((y40) callback).K0);
                ly6Var.setTextSize(1, 17.0f);
                ly6Var.setTypeface(an.o());
                ly6Var.setEllipsize(TextUtils.TruncateAt.END);
                ly6Var.setSingleLine(true);
                return ly6Var;
            case 1:
                ly6 ly6Var2 = new ly6((Activity) context);
                y40 y40Var = (y40) callback;
                hrd.X(ly6Var2, fqd.Bj, y40Var.K0);
                ly6Var2.setTextSize(1, 13.0f);
                ly6Var2.setEllipsize(TextUtils.TruncateAt.END);
                ly6Var2.setSingleLine(true);
                ly6Var2.setPadding(an.M(6.0f), 0, an.M(6.0f), an.M(1.0f));
                int i = fqd.c6;
                f3a W = fqd.W(fqd.u0(i, y40Var.K0), an.M(4.0f), an.M(4.0f));
                drd M = hrd.M(i);
                bqd bqdVar = y40Var.K0;
                ly6Var2.setBackground(W);
                hrd.j(ly6Var2, W, null, M, bqdVar);
                ly6Var2.setOnClickListener(new s(this, ly6Var2, (byte) 21));
                return ly6Var2;
            default:
                ly6 ly6Var3 = new ly6(context);
                hrd.X(ly6Var3, fqd.Bj, ((wfa) callback).R);
                ly6Var3.setTextSize(1, 12.0f);
                ly6Var3.setEllipsize(TextUtils.TruncateAt.END);
                ly6Var3.setSingleLine(true);
                ly6Var3.setPadding(an.M(0.0f), 0, an.M(0.0f), an.M(0.0f));
                return ly6Var3;
        }
    }
}
