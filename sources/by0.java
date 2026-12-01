// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
