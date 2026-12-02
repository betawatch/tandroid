// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class ny0 extends lz0 {
    public final LinearLayout O1;
    public FrameLayout P1;
    public a61 Q1;

    public ny0(Context context, stb stbVar) {
        super(context, null, false, false, stbVar);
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
