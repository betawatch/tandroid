// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class k6a implements e21, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ q6a a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ k6a(q6a q6aVar, NativeInstance nativeInstance) {
        this.a = q6aVar;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        cm.f3(new gc1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // e21
    public final void onRejoinRequested() {
        cm.f3(new ay9(this.a, this.b, (byte) 13));
    }
}
