// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fb5 extends f30 {
    public final /* synthetic */ LaunchActivity E;
    public final /* synthetic */ td5 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb5(td5 td5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.F = td5Var;
        this.E = launchActivity2;
    }

    @Override // f30
    public final TextView a() {
        TextView textView = new TextView(this.E);
        xg4.w(textView, svb.Wg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new og3(this, textView, (byte) 24));
        return textView;
    }
}
