// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fd5 extends j30 {
    public final /* synthetic */ LaunchActivity E;
    public final /* synthetic */ sf5 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd5(sf5 sf5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.F = sf5Var;
        this.E = launchActivity2;
    }

    @Override // j30
    public final TextView a() {
        TextView textView = new TextView(this.E);
        zu2.s(textView, vxb.Qg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new eh3(this, textView, (byte) 26));
        return textView;
    }
}
