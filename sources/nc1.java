// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class nc1 extends ur2 {
    public static final /* synthetic */ long c = ny.a.objectFieldOffset(nc1.class.getDeclaredField("_resumed$volatile"));
    private volatile /* synthetic */ int _resumed$volatile;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nc1(lc1 lc1Var, Throwable th, boolean z) {
        super(th, z);
        if (th == null) {
            th = new CancellationException("Continuation " + lc1Var + " was cancelled normally");
        }
        this._resumed$volatile = 0;
    }
}
