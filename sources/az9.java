// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class az9 implements i0a {
    public final /* synthetic */ bz9 a;

    public az9(bz9 bz9Var) {
        this.a = bz9Var;
    }

    @Override // i0a
    public final void onRejoinRequested() {
        bm.f3(new iv9(this, (byte) 5));
    }

    @Override // i0a
    public final void onStreamChannels(ArrayList arrayList) {
        bm.f3(new ty9(this, arrayList, (byte) 2));
    }
}
