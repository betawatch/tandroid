// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class up9 implements h11, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ zp9 a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ up9(zp9 zp9Var, NativeInstance nativeInstance) {
        this.a = zp9Var;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        pm.h3(new xa1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // h11
    public final void onRejoinRequested() {
        pm.h3(new hf9(this.a, this.b, (byte) 17));
    }
}
