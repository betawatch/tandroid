// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class o41 extends r31 {
    public final ImageView a;
    public final mi6 b;

    public o41(Context context, f6c f6cVar) {
        super(context, f6cVar);
        int i = j6c.qj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        m7c.s(imageView, i, f6cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, zdf.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        mi6 mi6Var = new mi6(context, null);
        this.b = mi6Var;
        mi6Var.setDisablePaddingsOffsetY(true);
        mi6Var.setSingleLine();
        m7c.X(mi6Var, i, f6cVar);
        mi6Var.setTypeface(Typeface.SANS_SERIF);
        mi6Var.setTextSize(1, 15.0f);
        addView(mi6Var, zdf.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // a41
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
