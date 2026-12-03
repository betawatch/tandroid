// default package

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class s31 extends o21 {
    public final gd0 a;
    public final ma6 b;
    public final ma6 c;
    public final LinearLayout d;

    public s31(rtb rtbVar, Context context, boolean z) {
        super(context, rtbVar);
        z21 z21Var;
        gd0 gd0Var = new gd0(context, false);
        this.a = gd0Var;
        gd0Var.setStyle(11);
        gd0Var.setAvatarsTextSize(ol.M(18.0f));
        addView(gd0Var, sye.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, sye.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            z21 z21Var2 = new z21(context, null, (byte) 2);
            this.b = z21Var2;
            ds7.i(z21Var2);
            Typeface typeface = Typeface.SANS_SERIF;
            z21Var2.setTypeface(typeface);
            z21Var2.setTextSize(1, 14.0f);
            z21Var2.setTypeface(ol.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            z21Var2.setEllipsize(truncateAt);
            z21Var2.setMaxLines(1);
            linearLayout.addView(z21Var2);
            ma6 ma6Var = new ma6(context, null);
            this.c = ma6Var;
            ma6Var.setTypeface(typeface);
            ma6Var.setTextSize(1, 12.0f);
            ma6Var.setEllipsize(truncateAt);
            ma6Var.setSingleLine(false);
            ma6Var.setMaxLines(3);
            uub.G(ma6Var, wtb.xj, rtbVar);
            linearLayout.addView(ma6Var, sye.t(-2, -2, 0, 0, 0, 0, 0));
            z21Var = z21Var2;
        } else {
            z21Var = new z21(context, null, (byte) 1);
            this.b = z21Var;
            ds7.i(z21Var);
            z21Var.setTypeface(Typeface.SANS_SERIF);
            z21Var.setTextSize(1, 15.0f);
            z21Var.setEllipsize(TextUtils.TruncateAt.END);
            z21Var.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
            z21Var.setGravity(of6.a0 ? 5 : 3);
            addView(z21Var, sye.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        }
        uub.G(z21Var, wtb.xj, rtbVar);
        setTextColor(getThemedColor(wtb.yj));
        setBackground(getThemedColor(wtb.wj));
    }

    @Override // x21
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        ma6 ma6Var = this.c;
        if (ma6Var != null) {
            ma6Var.setTextColor(i);
        }
    }
}
