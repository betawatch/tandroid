// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class id5 extends j30 {
    public final /* synthetic */ LaunchActivity E;
    public final /* synthetic */ vf5 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id5(vf5 vf5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.F = vf5Var;
        this.E = launchActivity2;
    }

    @Override // j30
    public final TextView a() {
        TextView textView = new TextView(this.E);
        zu2.s(textView, eyb.Qg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new eh3(this, textView, (byte) 26));
        return textView;
    }
}
