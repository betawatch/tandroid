// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class qx0 extends oy0 {
    public final LinearLayout S1;
    public FrameLayout T1;
    public d51 U1;

    public qx0(Context context, kqb kqbVar) {
        super(context, null, false, false, kqbVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override // oy0
    public final k99 H0(l99 l99Var) {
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
