// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class h51 extends k41 {
    public final ImageView a;
    public final nj6 b;

    public h51(Context context, bqd bqdVar) {
        super(context, bqdVar);
        int i = fqd.qj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        hrd.s(imageView, i, bqdVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, hyg.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        nj6 nj6Var = new nj6(context, null);
        this.b = nj6Var;
        nj6Var.setDisablePaddingsOffsetY(true);
        nj6Var.setSingleLine();
        hrd.X(nj6Var, i, bqdVar);
        nj6Var.setTypeface(Typeface.SANS_SERIF);
        nj6Var.setTextSize(1, 15.0f);
        addView(nj6Var, hyg.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // t41
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
