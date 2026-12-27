// default package

import android.graphics.Typeface;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gt extends k41 {
    public gt(LaunchActivity launchActivity, bf6 bf6Var) {
        super(launchActivity, null);
        mt mtVar = new mt(getContext());
        TextView textView = new TextView(getContext());
        addView(mtVar, hyg.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        hrd.X(textView, fqd.qj, null);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, hyg.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        mtVar.setImageDrawable(launchActivity.getDrawable(bf6Var.b));
        mtVar.setOuterPadding(an.M(8.0f));
        mtVar.setBackgroundOuterPadding(an.M(24.0f));
        mtVar.setForeground(bf6Var.c);
        dd9.q(null, null, 2131754191, new Object[]{oo6.M0(bf6Var.d, null)}, textView);
    }
}
