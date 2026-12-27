// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class s6a implements x21, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ y6a a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ s6a(y6a y6aVar, NativeInstance nativeInstance) {
        this.a = y6aVar;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        an.h3(new yc1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // x21
    public final void onRejoinRequested() {
        an.h3(new wz9(this.a, this.b, (byte) 12));
    }
}
