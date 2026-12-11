// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class se4 implements Runnable {
    public final /* synthetic */ gf4 a;
    public final /* synthetic */ qe4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ vs5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ re4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ se4(gf4 gf4Var, qe4[] qe4VarArr, TLRPC.Document document, vs5 vs5Var, Object obj, int i, re4 re4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = gf4Var;
        this.b = qe4VarArr;
        this.c = document;
        this.d = vs5Var;
        this.e = obj;
        this.f = i;
        this.h = re4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        vs5 vs5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || vs5Var == null) ? null : vs5Var.f;
        if (document == null && vs5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, vs5Var, this.e, str, (document != null || vs5Var == null) ? 0L : vs5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
