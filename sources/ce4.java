// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class ce4 implements Runnable {
    public final /* synthetic */ qe4 a;
    public final /* synthetic */ ae4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ er5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ be4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ ce4(qe4 qe4Var, ae4[] ae4VarArr, TLRPC.Document document, er5 er5Var, Object obj, int i, be4 be4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = qe4Var;
        this.b = ae4VarArr;
        this.c = document;
        this.d = er5Var;
        this.e = obj;
        this.f = i;
        this.h = be4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        er5 er5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || er5Var == null) ? null : er5Var.f;
        if (document == null && er5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, er5Var, this.e, str, (document != null || er5Var == null) ? 0L : er5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
