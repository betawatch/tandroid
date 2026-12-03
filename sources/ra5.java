// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ra5 extends a30 {
    public final /* synthetic */ LaunchActivity E;
    public final /* synthetic */ fd5 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra5(fd5 fd5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.F = fd5Var;
        this.E = launchActivity2;
    }

    @Override // a30
    public final TextView a() {
        TextView textView = new TextView(this.E);
        zt2.t(textView, wtb.Yg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new jg3(this, textView, (byte) 23));
        return textView;
    }
}
