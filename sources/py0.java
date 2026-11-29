// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class py0 extends nz0 {
    public final LinearLayout S1;
    public FrameLayout T1;
    public c61 U1;

    public py0(Context context, wqb wqbVar) {
        super(context, null, false, false, wqbVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override // nz0
    public final t99 H0(u99 u99Var) {
        return new ny0(this, (byte) 0);
    }

    @Override // nz0
    public final CharSequence K0() {
        return null;
    }

    @Override // my0, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.o1.setTitle(charSequence);
    }
}
