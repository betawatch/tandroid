// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ja4 extends LinearLayout {
    public final ImageView a;
    public final id6 b;
    public final id6 c;

    public ja4(int i, cyb cybVar, Context context) {
        super(context);
        setOrientation(0);
        setPadding(bm.M(i == 1 ? 11.0f : 32.0f), 0, bm.M(i == 1 ? 11.0f : 32.0f), bm.M(i == 1 ? 8.0f : 12.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = gyb.A6;
        izb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, l3f.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        id6 id6Var = new id6(context, null);
        this.b = id6Var;
        id6Var.setTypeface(bm.o());
        id6Var.setTextSize(1, 14.0f);
        izb.X(id6Var, i2, cybVar);
        int i3 = gyb.Rc;
        izb.G(id6Var, i3, cybVar);
        linearLayout.addView(id6Var, l3f.t(-1, -2, 7, 0, 0, 0, 3));
        id6 id6Var2 = new id6(context, null);
        this.c = id6Var2;
        id6Var2.setTextSize(1, 14.0f);
        izb.X(id6Var2, gyb.t6, cybVar);
        izb.G(id6Var2, i3, cybVar);
        linearLayout.addView(id6Var2, l3f.r(-1, -2, 7));
        addView(linearLayout, l3f.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
