// default package

import android.graphics.Typeface;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hs extends q21 {
    public hs(LaunchActivity launchActivity, d46 d46Var) {
        super(launchActivity, null);
        ms msVar = new ms(getContext());
        TextView textView = new TextView(getContext());
        addView(msVar, dve.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
        asb.X(textView, brb.yj, null);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, dve.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        msVar.setImageDrawable(launchActivity.getDrawable(d46Var.b));
        msVar.setOuterPadding(hm.L(8.0f));
        msVar.setBackgroundOuterPadding(hm.L(24.0f));
        msVar.setForeground(d46Var.c);
        mk9.r(null, null, 2131754199, new Object[]{nd6.M0(d46Var.d, null)}, textView);
    }
}
