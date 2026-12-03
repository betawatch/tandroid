// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
