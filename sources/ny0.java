// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
