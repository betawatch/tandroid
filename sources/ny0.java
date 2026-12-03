// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class ny0 extends lz0 {
    public final LinearLayout O1;
    public FrameLayout P1;
    public a61 Q1;

    public ny0(Context context, rtb rtbVar) {
        super(context, null, false, false, rtbVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.O1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override // lz0
    public final CharSequence E0() {
        return null;
    }

    @Override // ky0, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.k1.setTitle(charSequence);
    }
}
