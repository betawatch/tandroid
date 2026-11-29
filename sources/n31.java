// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class n31 extends q21 {
    public final ImageView a;
    public final n86 b;

    public n31(Context context, wqb wqbVar) {
        super(context, wqbVar);
        int i = brb.yj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        asb.s(imageView, i, wqbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, dve.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        n86 n86Var = new n86(context, null);
        this.b = n86Var;
        n86Var.setDisablePaddingsOffsetY(true);
        n86Var.setSingleLine();
        asb.X(n86Var, i, wqbVar);
        n86Var.setTypeface(Typeface.SANS_SERIF);
        n86Var.setTextSize(1, 15.0f);
        addView(n86Var, dve.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // z21
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
