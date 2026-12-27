// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class j51 extends k41 {
    public final ti9 a;
    public final ip b;
    public final ip c;

    public j51(Context context, bqd bqdVar) {
        super(context, bqdVar);
        int i = fqd.qj;
        getThemedColor(i);
        setBackground(getThemedColor(fqd.oj));
        ti9 ti9Var = new ti9(context);
        this.a = ti9Var;
        ti9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(ti9Var, hyg.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(fqd.pj);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, hyg.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        ip ipVar = new ip(context, true, true, true);
        this.b = ipVar;
        ipVar.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
        hrd.U(ipVar, i, bqdVar);
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setTypeface(an.o());
        ipVar.setEllipsizeByGradient(true);
        linearLayout.addView(ipVar, hyg.o(-1, 20));
        ip ipVar2 = new ip(context, true, true, true);
        this.c = ipVar2;
        ipVar2.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
        hrd.U(ipVar2, i, bqdVar);
        ipVar2.setTypeface(Typeface.SANS_SERIF);
        ipVar2.setTextSize(an.M(13.0f));
        ipVar2.setEllipsizeByGradient(true);
        linearLayout.addView(ipVar2, hyg.o(-1, 18));
    }

    @Override // t41
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }

    @Override // t41
    public final void onShow() {
        super.onShow();
        this.a.d();
    }
}
