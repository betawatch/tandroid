// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public abstract class f01 extends e11 {
    public final LinearLayout R1;
    public FrameLayout S1;
    public z71 T1;

    public f01(Context context, krd krdVar) {
        super(context, (e) null, false, false, krdVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.R1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override // e11
    public final CharSequence F0() {
        return null;
    }

    @Override // d01, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.n1.setTitle(charSequence);
    }
}
