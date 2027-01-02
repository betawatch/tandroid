// default package

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class v31 extends t21 {
    public final ce0 a;
    public final x76 b;
    public final x76 c;
    public final LinearLayout d;

    public v31(ave aveVar, Context context, boolean z) {
        super(context, aveVar);
        kk kkVar;
        ce0 ce0Var = new ce0(context, false);
        this.a = ce0Var;
        ce0Var.setStyle(11);
        ce0Var.setAvatarsTextSize(pm.M(18.0f));
        addView(ce0Var, f2i.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, f2i.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            kk kkVar2 = new kk(context, null, (byte) 4);
            this.b = kkVar2;
            jq7.i(kkVar2);
            Typeface typeface = Typeface.SANS_SERIF;
            kkVar2.setTypeface(typeface);
            kkVar2.setTextSize(1, 14.0f);
            kkVar2.setTypeface(pm.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            kkVar2.setEllipsize(truncateAt);
            kkVar2.setMaxLines(1);
            linearLayout.addView(kkVar2);
            x76 x76Var = new x76(context, null);
            this.c = x76Var;
            x76Var.setTypeface(typeface);
            x76Var.setTextSize(1, 12.0f);
            x76Var.setEllipsize(truncateAt);
            x76Var.setSingleLine(false);
            x76Var.setMaxLines(3);
            fwe.G(x76Var, eve.pj, aveVar);
            linearLayout.addView(x76Var, f2i.t(-2, -2, 0, 0, 0, 0, 0));
            kkVar = kkVar2;
        } else {
            kkVar = new kk(context, null, (byte) 3);
            this.b = kkVar;
            jq7.i(kkVar);
            kkVar.setTypeface(Typeface.SANS_SERIF);
            kkVar.setTextSize(1, 15.0f);
            kkVar.setEllipsize(TextUtils.TruncateAt.END);
            kkVar.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
            kkVar.setGravity(md6.a0 ? 5 : 3);
            addView(kkVar, f2i.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        }
        fwe.G(kkVar, eve.pj, aveVar);
        setTextColor(getThemedColor(eve.qj));
        setBackground(getThemedColor(eve.oj));
    }

    @Override // c31
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        x76 x76Var = this.c;
        if (x76Var != null) {
            x76Var.setTextColor(i);
        }
    }
}
