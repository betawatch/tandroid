// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class m31 extends p21 {
    public final ImageView a;
    public final ya6 b;

    public m31(Context context, hvb hvbVar) {
        super(context, hvbVar);
        int i = lvb.yj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        jwb.s(imageView, i, hvbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, j0f.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        ya6 ya6Var = new ya6(context, null);
        this.b = ya6Var;
        ya6Var.setDisablePaddingsOffsetY(true);
        ya6Var.setSingleLine();
        jwb.X(ya6Var, i, hvbVar);
        ya6Var.setTypeface(Typeface.SANS_SERIF);
        ya6Var.setTextSize(1, 15.0f);
        addView(ya6Var, j0f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // y21
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
