// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class qu9 implements r01, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ xu9 a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ qu9(xu9 xu9Var, NativeInstance nativeInstance) {
        this.a = xu9Var;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        gl.d3(new pa1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // r01
    public final void onRejoinRequested() {
        gl.d3(new ko9(this.a, this.b, (byte) 11));
    }
}
