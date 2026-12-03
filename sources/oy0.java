// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class oy0 extends mz0 {
    public final LinearLayout O1;
    public FrameLayout P1;
    public b61 Q1;

    public oy0(Context context, stb stbVar) {
        super(context, null, false, false, stbVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.O1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override // mz0
    public final CharSequence E0() {
        return null;
    }

    @Override // ly0, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.k1.setTitle(charSequence);
    }
}
