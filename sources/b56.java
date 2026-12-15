// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class b56 extends gw1 {
    public final /* synthetic */ m56 Yd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b56(m56 m56Var) {
        super(null);
        this.Yd = m56Var;
    }

    @Override // gw1
    public final boolean U7() {
        return false;
    }

    @Override // gw1, r02
    public final long a() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e, kx5
    public final Activity getParentActivity() {
        return bm.X(this.Yd.getContext());
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final cyb getResourceProvider() {
        return this.Yd.r1;
    }

    @Override // gw1, r02
    public final TLRPC.User h() {
        return ilc.h(this.currentAccount).f();
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }
}
