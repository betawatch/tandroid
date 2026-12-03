// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class lc8 extends a {
    public final /* synthetic */ rc8 I1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc8(rc8 rc8Var, Activity activity) {
        super(activity, null);
        this.I1 = rc8Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
