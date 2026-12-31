// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bc5 extends y30 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ Context I;
    public final /* synthetic */ KeyEvent.Callback J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bc5(KeyEvent.Callback callback, Context context, Context context2, byte b) {
        super(context);
        this.H = b;
        this.J = callback;
        this.I = context2;
    }

    @Override // y30
    public final TextView a() {
        byte b = this.H;
        Context context = this.I;
        switch (b) {
            case 0:
                TextView textView = new TextView((LaunchActivity) context);
                of4.x(textView, ave.Qg, null, 1, 20.0f);
                textView.setGravity(51);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setOnClickListener(new ug3(this, textView, (byte) 25));
                return textView;
            default:
                np6 np6Var = new np6(context);
                bwe.X(np6Var, ave.Bj, ((v2a) this.J).R);
                np6Var.setTextSize(1, 12.0f);
                np6Var.setEllipsize(TextUtils.TruncateAt.END);
                np6Var.setSingleLine(true);
                np6Var.setPadding(pm.M(0.0f), 0, pm.M(0.0f), pm.M(0.0f));
                return np6Var;
        }
    }
}
