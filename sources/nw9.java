// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class nw9 implements e11, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ uw9 a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ nw9(uw9 uw9Var, NativeInstance nativeInstance) {
        this.a = uw9Var;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        pl.e3(new cb1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // e11
    public final void onRejoinRequested() {
        pl.e3(new hi9(this.a, this.b, (byte) 21));
    }
}
