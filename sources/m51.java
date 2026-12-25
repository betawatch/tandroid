// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class m51 extends p41 {
    public final ImageView a;
    public final tj6 b;

    public m51(Context context, z6c z6cVar) {
        super(context, z6cVar);
        int i = d7c.qj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        f8c.s(imageView, i, z6cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, eff.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        tj6 tj6Var = new tj6(context, null);
        this.b = tj6Var;
        tj6Var.setDisablePaddingsOffsetY(true);
        tj6Var.setSingleLine();
        f8c.X(tj6Var, i, z6cVar);
        tj6Var.setTypeface(Typeface.SANS_SERIF);
        tj6Var.setTextSize(1, 15.0f);
        addView(tj6Var, eff.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // y41
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
