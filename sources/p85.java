// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class p85 extends c30 {
    public final /* synthetic */ LaunchActivity E;
    public final /* synthetic */ db5 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p85(db5 db5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.F = db5Var;
        this.E = launchActivity2;
    }

    @Override // c30
    public final TextView a() {
        TextView textView = new TextView(this.E);
        te4.w(textView, brb.Yg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new sf3(this, textView, (byte) 23));
        return textView;
    }
}
