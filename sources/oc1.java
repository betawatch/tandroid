// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class oc1 extends vr2 {
    public static final /* synthetic */ long c = ny.a.objectFieldOffset(oc1.class.getDeclaredField("_resumed$volatile"));
    private volatile /* synthetic */ int _resumed$volatile;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public oc1(mc1 mc1Var, Throwable th, boolean z) {
        super(th, z);
        if (th == null) {
            th = new CancellationException("Continuation " + mc1Var + " was cancelled normally");
        }
        this._resumed$volatile = 0;
    }
}
