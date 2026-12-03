// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class be4 implements Runnable {
    public final /* synthetic */ pe4 a;
    public final /* synthetic */ zd4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ cr5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ ae4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ be4(pe4 pe4Var, zd4[] zd4VarArr, TLRPC.Document document, cr5 cr5Var, Object obj, int i, ae4 ae4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = pe4Var;
        this.b = zd4VarArr;
        this.c = document;
        this.d = cr5Var;
        this.e = obj;
        this.f = i;
        this.h = ae4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        cr5 cr5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || cr5Var == null) ? null : cr5Var.f;
        if (document == null && cr5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, cr5Var, this.e, str, (document != null || cr5Var == null) ? 0L : cr5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
