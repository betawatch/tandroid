// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class u75 extends c20 {
    public final /* synthetic */ LaunchActivity E;
    public final /* synthetic */ ha5 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u75(ha5 ha5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.F = ha5Var;
        this.E = launchActivity2;
    }

    @Override // c20
    public final TextView a() {
        TextView textView = new TextView(this.E);
        me4.w(textView, pqb.Yg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new se3(this, textView, (byte) 23));
        return textView;
    }
}
