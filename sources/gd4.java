// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class gd4 implements Runnable {
    public final /* synthetic */ ud4 a;
    public final /* synthetic */ ed4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ iq5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ fd4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ gd4(ud4 ud4Var, ed4[] ed4VarArr, TLRPC.Document document, iq5 iq5Var, Object obj, int i, fd4 fd4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = ud4Var;
        this.b = ed4VarArr;
        this.c = document;
        this.d = iq5Var;
        this.e = obj;
        this.f = i;
        this.h = fd4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        iq5 iq5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || iq5Var == null) ? null : iq5Var.f;
        if (document == null && iq5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, iq5Var, this.e, str, (document != null || iq5Var == null) ? 0L : iq5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
