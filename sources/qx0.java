// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class qx0 extends oy0 {
    public final LinearLayout S1;
    public FrameLayout T1;
    public d51 U1;

    public qx0(Context context, trb trbVar) {
        super(context, null, false, false, trbVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override // oy0
    public final qa9 H0(ra9 ra9Var) {
        return new ox0(this, (byte) 0);
    }

    @Override // oy0
    public final CharSequence K0() {
        return null;
    }

    @Override // nx0, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.o1.setTitle(charSequence);
    }
}
