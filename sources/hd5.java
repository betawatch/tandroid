// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hd5 extends j30 {
    public final /* synthetic */ LaunchActivity E;
    public final /* synthetic */ uf5 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd5(uf5 uf5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.F = uf5Var;
        this.E = launchActivity2;
    }

    @Override // j30
    public final TextView a() {
        TextView textView = new TextView(this.E);
        zu2.s(textView, cyb.Qg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new eh3(this, textView, (byte) 26));
        return textView;
    }
}
