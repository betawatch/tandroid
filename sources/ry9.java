// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ry9 implements o11, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ yy9 a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ ry9(yy9 yy9Var, NativeInstance nativeInstance) {
        this.a = yy9Var;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        bm.f3(new pb1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // o11
    public final void onRejoinRequested() {
        bm.f3(new ak9(this.a, this.b, (byte) 29));
    }
}
