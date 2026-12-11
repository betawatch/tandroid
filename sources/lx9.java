// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class lx9 implements o11, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ tx9 a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ lx9(tx9 tx9Var, NativeInstance nativeInstance) {
        this.a = tx9Var;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        am.f3(new mb1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // o11
    public final void onRejoinRequested() {
        am.f3(new yi9(this.a, this.b, (byte) 29));
    }
}
