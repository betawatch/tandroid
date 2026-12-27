// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class tj4 implements Runnable {
    public final /* synthetic */ hk4 a;
    public final /* synthetic */ rj4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ oz5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ sj4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ tj4(hk4 hk4Var, rj4[] rj4VarArr, TLRPC.Document document, oz5 oz5Var, Object obj, int i, sj4 sj4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = hk4Var;
        this.b = rj4VarArr;
        this.c = document;
        this.d = oz5Var;
        this.e = obj;
        this.f = i;
        this.h = sj4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        oz5 oz5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || oz5Var == null) ? null : oz5Var.f;
        if (document == null && oz5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.b0(document, null, null, tL_fileLocationToBeDeprecated, oz5Var, this.e, str, (document != null || oz5Var == null) ? 0L : oz5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
