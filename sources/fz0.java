// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class fz0 extends d01 {
    public final LinearLayout R1;
    public FrameLayout S1;
    public v61 T1;

    public fz0(Context context, wie wieVar) {
        super(context, (e) null, false, false, wieVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.R1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override // d01
    public final CharSequence F0() {
        return null;
    }

    @Override // dz0, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.n1.setTitle(charSequence);
    }
}
