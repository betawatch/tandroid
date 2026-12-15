// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class dz9 implements f0a {
    public final /* synthetic */ fz9 a;

    public dz9(fz9 fz9Var) {
        this.a = fz9Var;
    }

    @Override // f0a
    public final void onRejoinRequested() {
        bm.f3(new fv9(this, (byte) 6));
    }

    @Override // f0a
    public final void onStreamChannels(ArrayList arrayList) {
        bm.f3(new ty9(this, arrayList, (byte) 3));
    }
}
