// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class fv9 implements d11, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ mv9 a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ fv9(mv9 mv9Var, NativeInstance nativeInstance) {
        this.a = mv9Var;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        ol.d3(new bb1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // d11
    public final void onRejoinRequested() {
        ol.d3(new zo9(this.a, this.b, (byte) 11));
    }
}
