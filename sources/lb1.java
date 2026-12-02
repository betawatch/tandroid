// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
