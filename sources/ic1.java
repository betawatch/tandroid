// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ic1 extends hs2 {
    public static final /* synthetic */ long c = cy.a.objectFieldOffset(ic1.class.getDeclaredField("_resumed$volatile"));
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
