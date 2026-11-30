// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nz5 extends cv1 {
    public final /* synthetic */ yz5 Kd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz5(yz5 yz5Var) {
        super(null);
        this.Kd = yz5Var;
    }

    @Override // cv1
    public final boolean X7() {
        return false;
    }

    @Override // cv1, nz1
    public final long a() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e, yr5
    public final Activity getParentActivity() {
        return gl.X(this.Kd.getContext());
    }

    @Override // cv1, org.telegram.ui.ActionBar.e
    public final kqb getResourceProvider() {
        return this.Kd.A1;
    }

    @Override // cv1, nz1
    public final TLRPC.User h() {
        return pdc.h(this.currentAccount).f();
    }

    @Override // cv1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }
}
