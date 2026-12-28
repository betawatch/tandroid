// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class iy9 implements w11, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ ny9 a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ iy9(ny9 ny9Var, NativeInstance nativeInstance) {
        this.a = ny9Var;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        nm.h3(new rb1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // w11
    public final void onRejoinRequested() {
        nm.h3(new or9(this.a, this.b, (byte) 12));
    }
}
