// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class q21 extends r11 {
    public final m49 a;
    public final hn b;
    public final hn c;

    public q21(Context context, kqb kqbVar) {
        super(context, kqbVar);
        int i = pqb.yj;
        getThemedColor(i);
        setBackground(getThemedColor(pqb.wj));
        m49 m49Var = new m49(context);
        this.a = m49Var;
        m49Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(m49Var, que.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(pqb.xj);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, que.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        hn hnVar = new hn(context, true, true, true);
        this.b = hnVar;
        hnVar.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        nrb.U(hnVar, i, kqbVar);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setTypeface(gl.o());
        hnVar.setEllipsizeByGradient(true);
        linearLayout.addView(hnVar, que.o(-1, 20));
        hn hnVar2 = new hn(context, true, true, true);
        this.c = hnVar2;
        hnVar2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        nrb.U(hnVar2, i, kqbVar);
        hnVar2.setTypeface(Typeface.SANS_SERIF);
        hnVar2.setTextSize(gl.M(13.0f));
        hnVar2.setEllipsizeByGradient(true);
        linearLayout.addView(hnVar2, que.o(-1, 18));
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
