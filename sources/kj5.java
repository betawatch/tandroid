// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kj5 extends u40 {
    public final /* synthetic */ LaunchActivity H;
    public final /* synthetic */ yl5 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj5(yl5 yl5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.I = yl5Var;
        this.H = launchActivity2;
    }

    @Override // u40
    public final TextView a() {
        TextView textView = new TextView(this.H);
        rl4.w(textView, l8c.Qg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new yk3(this, textView, (byte) 26));
        return textView;
    }
}
