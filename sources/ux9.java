// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ux9 implements o11, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ cy9 a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ ux9(cy9 cy9Var, NativeInstance nativeInstance) {
        this.a = cy9Var;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        bm.f3(new mb1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // o11
    public final void onRejoinRequested() {
        bm.f3(new hj9(this.a, this.b, (byte) 29));
    }
}
