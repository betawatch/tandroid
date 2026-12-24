// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bx5 extends ActionBarLayout {
    public final /* synthetic */ wg0 C1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx5(Activity activity, wg0 wg0Var) {
        super(activity, false);
        this.C1 = wg0Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarLayout, hx5
    public final i01 getBottomSheet() {
        return ((i01[]) this.C1.b)[0];
    }
}
