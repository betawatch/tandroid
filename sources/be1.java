// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class be1 extends ru2 {
    public static final /* synthetic */ long c = ez.a.objectFieldOffset(be1.class.getDeclaredField("_resumed$volatile"));
    private volatile /* synthetic */ int _resumed$volatile;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public be1(zd1 zd1Var, Throwable th, boolean z) {
        super(th, z);
        if (th == null) {
            th = new CancellationException("Continuation " + zd1Var + " was cancelled normally");
        }
        this._resumed$volatile = 0;
    }
}
