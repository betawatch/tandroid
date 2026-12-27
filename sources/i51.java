// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class i51 extends l41 {
    public final ImageView a;
    public final pj6 b;

    public i51(Context context, krd krdVar) {
        super(context, krdVar);
        int i = ord.qj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        qsd.s(imageView, i, krdVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, tzg.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        pj6 pj6Var = new pj6(context, null);
        this.b = pj6Var;
        pj6Var.setDisablePaddingsOffsetY(true);
        pj6Var.setSingleLine();
        qsd.X(pj6Var, i, krdVar);
        pj6Var.setTypeface(Typeface.SANS_SERIF);
        pj6Var.setTextSize(1, 15.0f);
        addView(pj6Var, tzg.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // u41
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
