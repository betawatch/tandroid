// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class py0 extends nz0 {
    public final LinearLayout R1;
    public FrameLayout S1;
    public e61 T1;

    public py0(Context context, ave aveVar) {
        super(context, (e) null, false, false, aveVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.R1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override // nz0
    public final CharSequence F0() {
        return null;
    }

    @Override // ny0, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.n1.setTitle(charSequence);
    }
}
