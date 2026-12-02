// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class qa5 extends z20 {
    public final /* synthetic */ LaunchActivity E;
    public final /* synthetic */ ed5 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa5(ed5 ed5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.F = ed5Var;
        this.E = launchActivity2;
    }

    @Override // z20
    public final TextView a() {
        TextView textView = new TextView(this.E);
        jg4.w(textView, xtb.Yg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new ig3(this, textView, (byte) 23));
        return textView;
    }
}
