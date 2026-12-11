// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ic1 extends xr2 {
    public static final /* synthetic */ long c = ay.a.objectFieldOffset(ic1.class.getDeclaredField("_resumed$volatile"));
    private volatile /* synthetic */ int _resumed$volatile;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ic1(gc1 gc1Var, Throwable th, boolean z) {
        super(th, z);
        if (th == null) {
            th = new CancellationException("Continuation " + gc1Var + " was cancelled normally");
        }
        this._resumed$volatile = 0;
    }
}
