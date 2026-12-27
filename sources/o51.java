// default package

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class o51 extends k41 {
    public final bf0 a;
    public final nj6 b;
    public final nj6 c;
    public final LinearLayout d;

    public o51(bqd bqdVar, Context context, boolean z) {
        super(context, bqdVar);
        v41 v41Var;
        bf0 bf0Var = new bf0(context, false);
        this.a = bf0Var;
        bf0Var.setStyle(11);
        bf0Var.setAvatarsTextSize(an.M(18.0f));
        addView(bf0Var, hyg.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, hyg.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            v41 v41Var2 = new v41(context, null, (byte) 2);
            this.b = v41Var2;
            q28.i(v41Var2);
            Typeface typeface = Typeface.SANS_SERIF;
            v41Var2.setTypeface(typeface);
            v41Var2.setTextSize(1, 14.0f);
            v41Var2.setTypeface(an.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            v41Var2.setEllipsize(truncateAt);
            v41Var2.setMaxLines(1);
            linearLayout.addView(v41Var2);
            nj6 nj6Var = new nj6(context, null);
            this.c = nj6Var;
            nj6Var.setTypeface(typeface);
            nj6Var.setTextSize(1, 12.0f);
            nj6Var.setEllipsize(truncateAt);
            nj6Var.setSingleLine(false);
            nj6Var.setMaxLines(3);
            hrd.G(nj6Var, fqd.pj, bqdVar);
            linearLayout.addView(nj6Var, hyg.t(-2, -2, 0, 0, 0, 0, 0));
            v41Var = v41Var2;
        } else {
            v41Var = new v41(context, null, (byte) 1);
            this.b = v41Var;
            q28.i(v41Var);
            v41Var.setTypeface(Typeface.SANS_SERIF);
            v41Var.setTextSize(1, 15.0f);
            v41Var.setEllipsize(TextUtils.TruncateAt.END);
            v41Var.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
            v41Var.setGravity(oo6.a0 ? 5 : 3);
            addView(v41Var, hyg.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        }
        hrd.G(v41Var, fqd.pj, bqdVar);
        setTextColor(getThemedColor(fqd.qj));
        setBackground(getThemedColor(fqd.oj));
    }

    @Override // t41
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        nj6 nj6Var = this.c;
        if (nj6Var != null) {
            nj6Var.setTextColor(i);
        }
    }
}
