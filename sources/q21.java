// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q21 extends r11 {
    public final s59 a;
    public final in b;
    public final in c;

    public q21(Context context, trb trbVar) {
        super(context, trbVar);
        int i = xrb.yj;
        getThemedColor(i);
        setBackground(getThemedColor(xrb.wj));
        s59 s59Var = new s59(context);
        this.a = s59Var;
        s59Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(s59Var, rwe.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(xrb.xj);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, rwe.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        in inVar = new in(context, true, true, true);
        this.b = inVar;
        inVar.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
        vsb.U(inVar, i, trbVar);
        inVar.setTextSize(hl.M(14.0f));
        inVar.setTypeface(hl.o());
        inVar.setEllipsizeByGradient(true);
        linearLayout.addView(inVar, rwe.o(-1, 20));
        in inVar2 = new in(context, true, true, true);
        this.c = inVar2;
        inVar2.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
        vsb.U(inVar2, i, trbVar);
        inVar2.setTypeface(Typeface.SANS_SERIF);
        inVar2.setTextSize(hl.M(13.0f));
        inVar2.setEllipsizeByGradient(true);
        linearLayout.addView(inVar2, rwe.o(-1, 18));
    }

    @Override // a21
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }

    @Override // a21
    public final void onShow() {
        super.onShow();
        this.a.d();
    }
}
