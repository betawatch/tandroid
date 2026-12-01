// default package

import android.graphics.Typeface;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gr extends c21 {
    public gr(LaunchActivity launchActivity, j56 j56Var) {
        super(launchActivity, null);
        lr lrVar = new lr(getContext());
        TextView textView = new TextView(getContext());
        addView(lrVar, uxe.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        aub.X(textView, ctb.yj, null);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, uxe.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        lrVar.setImageDrawable(launchActivity.getDrawable(j56Var.b));
        lrVar.setOuterPadding(gl.M(8.0f));
        lrVar.setBackgroundOuterPadding(gl.M(24.0f));
        lrVar.setForeground(j56Var.c);
        mm9.q(null, null, 2131754223, new Object[]{ve6.M0(j56Var.d, null)}, textView);
    }
}
