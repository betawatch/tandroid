// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class o21 extends r11 {
    public final ImageView a;
    public final v86 b;

    public o21(Context context, trb trbVar) {
        super(context, trbVar);
        int i = xrb.yj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        vsb.s(imageView, i, trbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, rwe.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        v86 v86Var = new v86(context, null);
        this.b = v86Var;
        v86Var.setDisablePaddingsOffsetY(true);
        v86Var.setSingleLine();
        vsb.X(v86Var, i, trbVar);
        v86Var.setTypeface(Typeface.SANS_SERIF);
        v86Var.setTextSize(1, 15.0f);
        addView(v86Var, rwe.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // a21
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
