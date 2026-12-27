// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bj5 extends s40 {
    public final /* synthetic */ LaunchActivity H;
    public final /* synthetic */ pl5 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj5(pl5 pl5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.I = pl5Var;
        this.H = launchActivity2;
    }

    @Override // s40
    public final TextView a() {
        TextView textView = new TextView(this.H);
        kl4.w(textView, ord.Qg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new qk3(this, textView, (byte) 26));
        return textView;
    }
}
