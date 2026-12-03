// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pa5 extends z20 {
    public final /* synthetic */ LaunchActivity E;
    public final /* synthetic */ dd5 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa5(dd5 dd5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.F = dd5Var;
        this.E = launchActivity2;
    }

    @Override // z20
    public final TextView a() {
        TextView textView = new TextView(this.E);
        ig4.w(textView, wtb.Yg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new ig3(this, textView, (byte) 23));
        return textView;
    }
}
