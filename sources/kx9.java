// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class kx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ kx9(NativeInstance nativeInstance, byte b) {
        this.a = b;
        this.b = nativeInstance;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        this.b.stopGroup();
    }
}
