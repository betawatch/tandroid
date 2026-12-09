// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ic1 extends yr2 {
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
