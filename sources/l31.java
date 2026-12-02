// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public class l31 extends o21 {
    public final ImageView a;
    public final na6 b;

    public l31(Context context, stb stbVar) {
        super(context, stbVar);
        int i = xtb.yj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        vub.s(imageView, i, stbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, tye.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        na6 na6Var = new na6(context, null);
        this.b = na6Var;
        na6Var.setDisablePaddingsOffsetY(true);
        na6Var.setSingleLine();
        vub.X(na6Var, i, stbVar);
        na6Var.setTypeface(Typeface.SANS_SERIF);
        na6Var.setTextSize(1, 15.0f);
        addView(na6Var, tye.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // x21
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
