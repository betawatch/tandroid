// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ga4 extends LinearLayout {
    public final ImageView a;
    public final dd6 b;
    public final dd6 c;

    public ga4(int i, rxb rxbVar, Context context) {
        super(context);
        setOrientation(0);
        setPadding(bm.M(i == 1 ? 11.0f : 32.0f), 0, bm.M(i == 1 ? 11.0f : 32.0f), bm.M(i == 1 ? 8.0f : 12.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = vxb.A6;
        xyb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, x2f.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        dd6 dd6Var = new dd6(context, null);
        this.b = dd6Var;
        dd6Var.setTypeface(bm.o());
        dd6Var.setTextSize(1, 14.0f);
        xyb.X(dd6Var, i2, rxbVar);
        int i3 = vxb.Rc;
        xyb.G(dd6Var, i3, rxbVar);
        linearLayout.addView(dd6Var, x2f.t(-1, -2, 7, 0, 0, 0, 3));
        dd6 dd6Var2 = new dd6(context, null);
        this.c = dd6Var2;
        dd6Var2.setTextSize(1, 14.0f);
        xyb.X(dd6Var2, vxb.t6, rxbVar);
        xyb.G(dd6Var2, i3, rxbVar);
        linearLayout.addView(dd6Var2, x2f.r(-1, -2, 7));
        addView(linearLayout, x2f.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.a.setImageResource(i);
        this.b.setText(charSequence);
        this.c.setText(charSequence2);
    }

    public void setSubtitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
