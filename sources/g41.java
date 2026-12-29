// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class g41 extends k31 {
    public final ImageView a;
    public final od6 b;

    public g41(Context context, ule uleVar) {
        super(context, uleVar);
        int i = yle.qj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        ane.s(imageView, i, uleVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, euh.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        od6 od6Var = new od6(context, null);
        this.b = od6Var;
        od6Var.setDisablePaddingsOffsetY(true);
        od6Var.setSingleLine();
        ane.X(od6Var, i, uleVar);
        od6Var.setTypeface(Typeface.SANS_SERIF);
        od6Var.setTextSize(1, 15.0f);
        addView(od6Var, euh.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // t31
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
