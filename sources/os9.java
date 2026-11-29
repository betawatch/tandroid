// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class os9 implements f11, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ vs9 a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ os9(vs9 vs9Var, NativeInstance nativeInstance) {
        this.a = vs9Var;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        hm.c3(new db1((Object) this.a, (Object) this.b, z2, z, (byte) 4));
    }

    @Override // f11
    public final void onRejoinRequested() {
        hm.c3(new op9(this.a, this.b, (byte) 7));
    }
}
