// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class gv9 implements e11, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ nv9 a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ gv9(nv9 nv9Var, NativeInstance nativeInstance) {
        this.a = nv9Var;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        pl.e3(new cb1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // e11
    public final void onRejoinRequested() {
        pl.e3(new zo9(this.a, this.b, (byte) 11));
    }
}
