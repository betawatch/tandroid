// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class q31 extends t21 {
    public final p39 a;
    public final xo b;
    public final xo c;
    public final LinearLayout d;
    public final int e;
    public TextView f;

    public q31(Context context, ave aveVar) {
        super(context, aveVar);
        int i = eve.qj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(eve.oj));
        p39 p39Var = new p39(context);
        this.a = p39Var;
        p39Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(p39Var, f2i.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(eve.pj);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, f2i.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        xo xoVar = new xo(context, true, true, true);
        this.b = xoVar;
        xoVar.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        fwe.U(xoVar, i, aveVar);
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setTypeface(pm.o());
        xoVar.setEllipsizeByGradient(true);
        linearLayout.addView(xoVar, f2i.o(-1, 20));
        xo xoVar2 = new xo(context, true, true, true);
        this.c = xoVar2;
        xoVar2.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        fwe.U(xoVar2, i, aveVar);
        xoVar2.setTypeface(Typeface.SANS_SERIF);
        xoVar2.setTextSize(pm.M(13.0f));
        xoVar2.setEllipsizeByGradient(true);
        linearLayout.addView(xoVar2, f2i.o(-1, 18));
    }

    @Override // c31
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }

    @Override // c31
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setMultilineTitle(CharSequence charSequence) {
        TextView textView = this.f;
        xo xoVar = this.b;
        if (textView == null) {
            TextView textView2 = new TextView(getContext());
            this.f = textView2;
            textView2.setPadding(pm.M(4.0f), 0, pm.M(4.0f), pm.M(1.0f));
            this.f.setTextColor(this.e);
            this.f.setTextSize(1, 14.0f);
            this.f.setTypeface(pm.o());
            this.d.addView(this.f, 0, f2i.o(-1, -2));
            xoVar.setVisibility(8);
        }
        xoVar.c(charSequence, false, true);
        this.f.setText(charSequence);
    }
}
