// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class fz0 extends d01 {
    public final LinearLayout R1;
    public FrameLayout S1;
    public w61 T1;

    public fz0(Context context, ule uleVar) {
        super(context, (e) null, false, false, uleVar);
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
