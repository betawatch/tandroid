// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qa8 extends a {
    public final /* synthetic */ wa8 H1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa8(wa8 wa8Var, Activity activity) {
        super(activity, null);
        this.H1 = wa8Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.H1.b.invalidate();
    }
}
