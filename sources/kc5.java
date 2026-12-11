// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kc5 extends j30 {
    public final /* synthetic */ LaunchActivity E;
    public final /* synthetic */ xe5 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc5(xe5 xe5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.F = xe5Var;
        this.E = launchActivity2;
    }

    @Override // j30
    public final TextView a() {
        TextView textView = new TextView(this.E);
        ah4.w(textView, jwb.Wg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new sg3(this, textView, (byte) 26));
        return textView;
    }
}
