// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class by0 extends zy0 {
    public final LinearLayout O1;
    public FrameLayout P1;
    public o51 Q1;

    public by0(Context context, atb atbVar) {
        super(context, null, false, false, atbVar);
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
