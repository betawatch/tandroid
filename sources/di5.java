// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class di5 extends t30 {
    public final /* synthetic */ LaunchActivity H;
    public final /* synthetic */ rk5 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di5(rk5 rk5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.I = rk5Var;
        this.H = launchActivity2;
    }

    @Override // t30
    public final TextView a() {
        TextView textView = new TextView(this.H);
        nk4.w(textView, j6c.Qg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new tj3(this, textView, (byte) 26));
        return textView;
    }
}
