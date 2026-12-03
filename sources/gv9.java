// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
