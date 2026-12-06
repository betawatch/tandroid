// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dc1 extends tr2 {
    public static final /* synthetic */ long c = wx.a.objectFieldOffset(dc1.class.getDeclaredField("_resumed$volatile"));
    private volatile /* synthetic */ int _resumed$volatile;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dc1(bc1 bc1Var, Throwable th, boolean z) {
        super(th, z);
        if (th == null) {
            th = new CancellationException("Continuation " + bc1Var + " was cancelled normally");
        }
        this._resumed$volatile = 0;
    }
}
