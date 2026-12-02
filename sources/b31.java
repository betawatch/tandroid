// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class b31 extends c21 {
    public final w69 a;
    public final hn b;
    public final hn c;

    public b31(Context context, atb atbVar) {
        super(context, atbVar);
        int i = etb.yj;
        getThemedColor(i);
        setBackground(getThemedColor(etb.wj));
        w69 w69Var = new w69(context);
        this.a = w69Var;
        w69Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(w69Var, vxe.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(etb.xj);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, vxe.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        hn hnVar = new hn(context, true, true, true);
        this.b = hnVar;
        hnVar.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        cub.U(hnVar, i, atbVar);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setTypeface(gl.o());
        hnVar.setEllipsizeByGradient(true);
        linearLayout.addView(hnVar, vxe.o(-1, 20));
        hn hnVar2 = new hn(context, true, true, true);
        this.c = hnVar2;
        hnVar2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        cub.U(hnVar2, i, atbVar);
        hnVar2.setTypeface(Typeface.SANS_SERIF);
        hnVar2.setTextSize(gl.M(13.0f));
        hnVar2.setEllipsizeByGradient(true);
        linearLayout.addView(hnVar2, vxe.o(-1, 18));
    }

    @Override // l21
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }

    @Override // l21
    public final void onShow() {
        super.onShow();
        this.a.d();
    }
}
