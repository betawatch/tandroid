// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class j20 extends m20 {
    public final /* synthetic */ byte E;
    public final /* synthetic */ Context F;
    public final /* synthetic */ KeyEvent.Callback G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j20(KeyEvent.Callback callback, Context context, Context context2, byte b) {
        super(context);
        this.E = b;
        this.G = callback;
        this.F = context2;
    }

    @Override // m20
    public final TextView a() {
        byte b = this.E;
        KeyEvent.Callback callback = this.G;
        Context context = this.F;
        switch (b) {
            case 0:
                no6 no6Var = new no6((Activity) context);
                aub.X(no6Var, ctb.Fj, ((s20) callback).H0);
                no6Var.setTextSize(1, 17.0f);
                no6Var.setTypeface(gl.o());
                no6Var.setEllipsize(TextUtils.TruncateAt.END);
                no6Var.setSingleLine(true);
                return no6Var;
            case 1:
                no6 no6Var2 = new no6((Activity) context);
                s20 s20Var = (s20) callback;
                aub.X(no6Var2, ctb.Jj, s20Var.H0);
                no6Var2.setTextSize(1, 13.0f);
                no6Var2.setEllipsize(TextUtils.TruncateAt.END);
                no6Var2.setSingleLine(true);
                no6Var2.setPadding(gl.M(6.0f), 0, gl.M(6.0f), gl.M(1.0f));
                int i = ctb.i6;
                rf0 Y = ctb.Y(ctb.v0(i, s20Var.H0), gl.M(4.0f), gl.M(4.0f));
                wtb M = aub.M(i);
                ysb ysbVar = s20Var.H0;
                no6Var2.setBackground(Y);
                aub.j(no6Var2, Y, null, M, ysbVar);
                no6Var2.setOnClickListener(new t(this, no6Var2, (byte) 21));
                return no6Var2;
            default:
                no6 no6Var3 = new no6(context);
                aub.X(no6Var3, ctb.Jj, ((o3a) callback).O);
                no6Var3.setTextSize(1, 12.0f);
                no6Var3.setEllipsize(TextUtils.TruncateAt.END);
                no6Var3.setSingleLine(true);
                no6Var3.setPadding(gl.M(0.0f), 0, gl.M(0.0f), gl.M(0.0f));
                return no6Var3;
        }
    }
}
