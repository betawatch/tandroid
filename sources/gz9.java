// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class gz9 implements i0a {
    public final /* synthetic */ iz9 a;

    public gz9(iz9 iz9Var) {
        this.a = iz9Var;
    }

    @Override // i0a
    public final void onRejoinRequested() {
        bm.f3(new iv9(this, (byte) 6));
    }

    @Override // i0a
    public final void onStreamChannels(ArrayList arrayList) {
        bm.f3(new ty9(this, arrayList, (byte) 4));
    }
}
