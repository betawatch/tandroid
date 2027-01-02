// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f74 extends LinearLayout {
    public final ImageView a;
    public final x76 b;
    public final x76 c;

    public f74(int i, ave aveVar, Context context) {
        super(context);
        setOrientation(0);
        setPadding(pm.M(i == 1 ? 11.0f : 32.0f), 0, pm.M(i == 1 ? 11.0f : 32.0f), pm.M(i == 1 ? 8.0f : 12.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = eve.A6;
        fwe.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, f2i.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        x76 x76Var = new x76(context, null);
        this.b = x76Var;
        x76Var.setTypeface(pm.o());
        x76Var.setTextSize(1, 14.0f);
        fwe.X(x76Var, i2, aveVar);
        int i3 = eve.Rc;
        fwe.G(x76Var, i3, aveVar);
        linearLayout.addView(x76Var, f2i.t(-1, -2, 7, 0, 0, 0, 3));
        x76 x76Var2 = new x76(context, null);
        this.c = x76Var2;
        x76Var2.setTextSize(1, 14.0f);
        fwe.X(x76Var2, eve.t6, aveVar);
        fwe.G(x76Var2, i3, aveVar);
        linearLayout.addView(x76Var2, f2i.r(-1, -2, 7));
        addView(linearLayout, f2i.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
