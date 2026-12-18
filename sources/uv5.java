// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uv5 extends ActionBarLayout {
    public final /* synthetic */ l0 C1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv5(Activity activity, l0 l0Var) {
        super(activity, false);
        this.C1 = l0Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarLayout, aw5
    public final jz0 getBottomSheet() {
        return ((jz0[]) this.C1.b)[0];
    }
}
