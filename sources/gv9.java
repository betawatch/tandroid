// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class gv9 implements d11, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ nv9 a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ gv9(nv9 nv9Var, NativeInstance nativeInstance) {
        this.a = nv9Var;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        ol.d3(new bb1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // d11
    public final void onRejoinRequested() {
        ol.d3(new ap9(this.a, this.b, (byte) 11));
    }
}
