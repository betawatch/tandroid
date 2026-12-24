// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public abstract class l01 extends k11 {
    public final LinearLayout R1;
    public FrameLayout S1;
    public f81 T1;

    public l01(Context context, h8c h8cVar) {
        super(context, (e) null, false, false, h8cVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.R1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override // k11
    public final CharSequence F0() {
        return null;
    }

    @Override // i01, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.n1.setTitle(charSequence);
    }
}
