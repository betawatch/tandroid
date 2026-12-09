// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kc5 extends k30 {
    public final /* synthetic */ LaunchActivity E;
    public final /* synthetic */ xe5 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc5(xe5 xe5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.F = xe5Var;
        this.E = launchActivity2;
    }

    @Override // k30
    public final TextView a() {
        TextView textView = new TextView(this.E);
        bh4.w(textView, nwb.Wg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new tg3(this, textView, (byte) 26));
        return textView;
    }
}
