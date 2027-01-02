// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class o31 extends t21 {
    public final ImageView a;
    public final x76 b;

    public o31(Context context, ave aveVar) {
        super(context, aveVar);
        int i = eve.qj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        fwe.s(imageView, i, aveVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, f2i.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        x76 x76Var = new x76(context, null);
        this.b = x76Var;
        x76Var.setDisablePaddingsOffsetY(true);
        x76Var.setSingleLine();
        fwe.X(x76Var, i, aveVar);
        x76Var.setTypeface(Typeface.SANS_SERIF);
        x76Var.setTextSize(1, 15.0f);
        addView(x76Var, f2i.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // c31
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
