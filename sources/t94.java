// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class t94 extends LinearLayout {
    public final ImageView a;
    public final ic6 b;
    public final ic6 c;

    public t94(int i, iwb iwbVar, Context context) {
        super(context);
        setOrientation(0);
        setPadding(bm.M(i == 1 ? 11.0f : 32.0f), 0, bm.M(i == 1 ? 11.0f : 32.0f), bm.M(i == 1 ? 8.0f : 12.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = nwb.G6;
        lxb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, k1f.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        ic6 ic6Var = new ic6(context, null);
        this.b = ic6Var;
        ic6Var.setTypeface(bm.o());
        ic6Var.setTextSize(1, 14.0f);
        lxb.X(ic6Var, i2, iwbVar);
        int i3 = nwb.Xc;
        lxb.G(ic6Var, i3, iwbVar);
        linearLayout.addView(ic6Var, k1f.t(-1, -2, 7, 0, 0, 0, 3));
        ic6 ic6Var2 = new ic6(context, null);
        this.c = ic6Var2;
        ic6Var2.setTextSize(1, 14.0f);
        lxb.X(ic6Var2, nwb.z6, iwbVar);
        lxb.G(ic6Var2, i3, iwbVar);
        linearLayout.addView(ic6Var2, k1f.r(-1, -2, 7));
        addView(linearLayout, k1f.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
