// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n84 extends LinearLayout {
    public final ImageView a;
    public final n86 b;
    public final n86 c;

    public n84(int i, wqb wqbVar, Context context) {
        super(context);
        setOrientation(0);
        setPadding(hm.L(i == 1 ? 11.0f : 32.0f), 0, hm.L(i == 1 ? 11.0f : 32.0f), hm.L(i == 1 ? 8.0f : 12.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = brb.G6;
        asb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, dve.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        n86 n86Var = new n86(context, null);
        this.b = n86Var;
        n86Var.setTypeface(hm.o());
        n86Var.setTextSize(1, 14.0f);
        asb.X(n86Var, i2, wqbVar);
        int i3 = brb.Xc;
        asb.G(n86Var, i3, wqbVar);
        linearLayout.addView(n86Var, dve.t(-1, -2, 7, 0, 0, 0, 3));
        n86 n86Var2 = new n86(context, null);
        this.c = n86Var2;
        n86Var2.setTextSize(1, 14.0f);
        asb.X(n86Var2, brb.z6, wqbVar);
        asb.G(n86Var2, i3, wqbVar);
        linearLayout.addView(n86Var2, dve.r(-1, -2, 7));
        addView(linearLayout, dve.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
