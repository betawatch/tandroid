// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class p94 extends LinearLayout {
    public final ImageView a;
    public final db6 b;
    public final db6 c;

    public p94(int i, nvb nvbVar, Context context) {
        super(context);
        setOrientation(0);
        setPadding(ul.M(i == 1 ? 11.0f : 32.0f), 0, ul.M(i == 1 ? 11.0f : 32.0f), ul.M(i == 1 ? 8.0f : 12.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = svb.G6;
        qwb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, n0f.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        db6 db6Var = new db6(context, null);
        this.b = db6Var;
        db6Var.setTypeface(ul.o());
        db6Var.setTextSize(1, 14.0f);
        qwb.X(db6Var, i2, nvbVar);
        int i3 = svb.Xc;
        qwb.G(db6Var, i3, nvbVar);
        linearLayout.addView(db6Var, n0f.t(-1, -2, 7, 0, 0, 0, 3));
        db6 db6Var2 = new db6(context, null);
        this.c = db6Var2;
        db6Var2.setTextSize(1, 14.0f);
        qwb.X(db6Var2, svb.z6, nvbVar);
        qwb.G(db6Var2, i3, nvbVar);
        linearLayout.addView(db6Var2, n0f.r(-1, -2, 7));
        addView(linearLayout, n0f.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
