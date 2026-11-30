// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nt9 implements g01, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ ut9 a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ nt9(ut9 ut9Var, NativeInstance nativeInstance) {
        this.a = ut9Var;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        hl.d3(new da1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // g01
    public final void onRejoinRequested() {
        hl.d3(new fp9(this.a, this.b, (byte) 10));
    }
}
