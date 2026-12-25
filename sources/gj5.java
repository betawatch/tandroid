// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gj5 extends u40 {
    public final /* synthetic */ LaunchActivity H;
    public final /* synthetic */ ul5 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj5(ul5 ul5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.I = ul5Var;
        this.H = launchActivity2;
    }

    @Override // u40
    public final TextView a() {
        TextView textView = new TextView(this.H);
        pl4.w(textView, d7c.Qg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new wk3(this, textView, (byte) 26));
        return textView;
    }
}
