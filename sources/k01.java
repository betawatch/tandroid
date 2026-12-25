// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class k01 extends j11 {
    public final LinearLayout R1;
    public FrameLayout S1;
    public d81 T1;

    public k01(Context context, z6c z6cVar) {
        super(context, (e) null, false, false, z6cVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.R1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override // j11
    public final CharSequence F0() {
        return null;
    }

    @Override // h01, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.n1.setTitle(charSequence);
    }
}
