// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class du9 implements m11, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ iu9 a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ du9(iu9 iu9Var, NativeInstance nativeInstance) {
        this.a = iu9Var;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        pm.h3(new db1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // m11
    public final void onRejoinRequested() {
        pm.h3(new cj9(this.a, this.b, (byte) 17));
    }
}
