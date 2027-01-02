// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fa5 extends x30 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ Context I;
    public final /* synthetic */ KeyEvent.Callback J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fa5(KeyEvent.Callback callback, Context context, Context context2, byte b) {
        super(context);
        this.H = b;
        this.J = callback;
        this.I = context2;
    }

    @Override // x30
    public final TextView a() {
        byte b = this.H;
        Context context = this.I;
        switch (b) {
            case 0:
                TextView textView = new TextView((LaunchActivity) context);
                vd4.x(textView, eve.Qg, null, 1, 20.0f);
                textView.setGravity(51);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setOnClickListener(new sf3(this, textView, (byte) 25));
                return textView;
            default:
                hn6 hn6Var = new hn6(context);
                fwe.X(hn6Var, eve.Bj, ((ly9) this.J).R);
                hn6Var.setTextSize(1, 12.0f);
                hn6Var.setEllipsize(TextUtils.TruncateAt.END);
                hn6Var.setSingleLine(true);
                hn6Var.setPadding(pm.M(0.0f), 0, pm.M(0.0f), pm.M(0.0f));
                return hn6Var;
        }
    }
}
