// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class r7a implements y21, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ x7a a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ r7a(x7a x7aVar, NativeInstance nativeInstance) {
        this.a = x7aVar;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        an.h3(new zc1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // y21
    public final void onRejoinRequested() {
        an.h3(new wy9(this.a, this.b, (byte) 15));
    }
}
