// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class gs9 implements g01, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ ns9 a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ gs9(ns9 ns9Var, NativeInstance nativeInstance) {
        this.a = ns9Var;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        gl.d3(new da1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // g01
    public final void onRejoinRequested() {
        gl.d3(new ep9(this.a, this.b, (byte) 9));
    }
}
