// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class lb1 extends br2 {
    public static final /* synthetic */ long c = dx.a.objectFieldOffset(lb1.class.getDeclaredField("_resumed$volatile"));
    private volatile /* synthetic */ int _resumed$volatile;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lb1(jb1 jb1Var, Throwable th, boolean z) {
        super(th, z);
        if (th == null) {
            th = new CancellationException("Continuation " + jb1Var + " was cancelled normally");
        }
        this._resumed$volatile = 0;
    }
}
