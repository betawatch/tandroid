// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class go8 extends a {
    public final /* synthetic */ mo8 L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go8(mo8 mo8Var, Activity activity) {
        super(activity, null);
        this.L1 = mo8Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.L1.b.invalidate();
    }
}
