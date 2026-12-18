// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class mz0 extends k01 {
    public final LinearLayout R1;
    public FrameLayout S1;
    public f71 T1;

    public mz0(Context context, f6c f6cVar) {
        super(context, null, false, false, f6cVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.R1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override // k01
    public final CharSequence E0() {
        return null;
    }

    @Override // jz0, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.n1.setTitle(charSequence);
    }
}
