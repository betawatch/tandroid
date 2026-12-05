// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class o31 extends p21 {
    public final x89 a;
    public final vn b;
    public final vn c;

    public o31(Context context, hvb hvbVar) {
        super(context, hvbVar);
        int i = lvb.yj;
        getThemedColor(i);
        setBackground(getThemedColor(lvb.wj));
        x89 x89Var = new x89(context);
        this.a = x89Var;
        x89Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(x89Var, j0f.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(lvb.xj);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, j0f.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        vn vnVar = new vn(context, true, true, true);
        this.b = vnVar;
        vnVar.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
        jwb.U(vnVar, i, hvbVar);
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setTypeface(pl.o());
        vnVar.setEllipsizeByGradient(true);
        linearLayout.addView(vnVar, j0f.o(-1, 20));
        vn vnVar2 = new vn(context, true, true, true);
        this.c = vnVar2;
        vnVar2.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
        jwb.U(vnVar2, i, hvbVar);
        vnVar2.setTypeface(Typeface.SANS_SERIF);
        vnVar2.setTextSize(pl.M(13.0f));
        vnVar2.setEllipsizeByGradient(true);
        linearLayout.addView(vnVar2, j0f.o(-1, 18));
    }

    @Override // y21
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }

    @Override // y21
    public final void onShow() {
        super.onShow();
        this.a.d();
    }
}
