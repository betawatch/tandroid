// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q06 extends cv1 {
    public final /* synthetic */ b16 Nd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q06(b16 b16Var) {
        super(null);
        this.Nd = b16Var;
    }

    @Override // cv1
    public final boolean W7() {
        return false;
    }

    @Override // cv1, nz1
    public final long a() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        return hl.X(this.Nd.getContext());
    }

    @Override // cv1, org.telegram.ui.ActionBar.e
    public final trb getResourceProvider() {
        return this.Nd.G1;
    }

    @Override // cv1, nz1
    public final TLRPC.User i() {
        return wec.h(this.currentAccount).f();
    }

    @Override // cv1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }
}
