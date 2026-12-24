// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class r0a implements l11, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ x0a a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ r0a(x0a x0aVar, NativeInstance nativeInstance) {
        this.a = x0aVar;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        bm.g3(new mb1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // l11
    public final void onRejoinRequested() {
        bm.g3(new ay9(this.a, this.b, (byte) 5));
    }
}
