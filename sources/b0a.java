// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class b0a implements x11, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ g0a a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ b0a(g0a g0aVar, NativeInstance nativeInstance) {
        this.a = g0aVar;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        nm.h3(new sb1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // x11
    public final void onRejoinRequested() {
        nm.h3(new po9(this.a, this.b, (byte) 17));
    }
}
