// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ud5 extends j30 {
    public final /* synthetic */ LaunchActivity E;
    public final /* synthetic */ jg5 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud5(jg5 jg5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.F = jg5Var;
        this.E = launchActivity2;
    }

    @Override // j30
    public final TextView a() {
        TextView textView = new TextView(this.E);
        xu2.s(textView, p0c.Qg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new bh3(this, textView, (byte) 26));
        return textView;
    }
}
