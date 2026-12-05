// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class le4 implements Runnable {
    public final /* synthetic */ ze4 a;
    public final /* synthetic */ je4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ lr5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ ke4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ le4(ze4 ze4Var, je4[] je4VarArr, TLRPC.Document document, lr5 lr5Var, Object obj, int i, ke4 ke4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = ze4Var;
        this.b = je4VarArr;
        this.c = document;
        this.d = lr5Var;
        this.e = obj;
        this.f = i;
        this.h = ke4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        lr5 lr5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || lr5Var == null) ? null : lr5Var.f;
        if (document == null && lr5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, lr5Var, this.e, str, (document != null || lr5Var == null) ? 0L : lr5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
