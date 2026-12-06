// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class r31 extends u21 {
    public final ImageView a;
    public final db6 b;

    public r31(Context context, nvb nvbVar) {
        super(context, nvbVar);
        int i = svb.wj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        qwb.s(imageView, i, nvbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, n0f.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        db6 db6Var = new db6(context, null);
        this.b = db6Var;
        db6Var.setDisablePaddingsOffsetY(true);
        db6Var.setSingleLine();
        qwb.X(db6Var, i, nvbVar);
        db6Var.setTypeface(Typeface.SANS_SERIF);
        db6Var.setTextSize(1, 15.0f);
        addView(db6Var, n0f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // d31
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
