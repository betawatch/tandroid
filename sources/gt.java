// default package

import android.graphics.Typeface;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gt extends l41 {
    public gt(LaunchActivity launchActivity, df6 df6Var) {
        super(launchActivity, null);
        mt mtVar = new mt(getContext());
        TextView textView = new TextView(getContext());
        addView(mtVar, tzg.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        qsd.X(textView, ord.qj, null);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, tzg.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        mtVar.setImageDrawable(launchActivity.getDrawable(df6Var.b));
        mtVar.setOuterPadding(an.M(8.0f));
        mtVar.setBackgroundOuterPadding(an.M(24.0f));
        mtVar.setForeground(df6Var.c);
        de9.q(null, null, 2131754191, new Object[]{qo6.M0(df6Var.d, null)}, textView);
    }
}
