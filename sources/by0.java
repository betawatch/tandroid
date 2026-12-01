// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class by0 extends zy0 {
    public final LinearLayout O1;
    public FrameLayout P1;
    public o51 Q1;

    public by0(Context context, ysb ysbVar) {
        super(context, null, false, false, ysbVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.O1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override // zy0
    public final CharSequence E0() {
        return null;
    }

    @Override // yx0, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.k1.setTitle(charSequence);
    }
}
