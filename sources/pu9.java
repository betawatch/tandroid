// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class pu9 implements r01, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ wu9 a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ pu9(wu9 wu9Var, NativeInstance nativeInstance) {
        this.a = wu9Var;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        gl.d3(new pa1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // r01
    public final void onRejoinRequested() {
        gl.d3(new iq9(this.a, this.b, (byte) 10));
    }
}
