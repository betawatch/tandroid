// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class pe4 implements Runnable {
    public final /* synthetic */ df4 a;
    public final /* synthetic */ ne4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ sr5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ oe4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ pe4(df4 df4Var, ne4[] ne4VarArr, TLRPC.Document document, sr5 sr5Var, Object obj, int i, oe4 oe4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = df4Var;
        this.b = ne4VarArr;
        this.c = document;
        this.d = sr5Var;
        this.e = obj;
        this.f = i;
        this.h = oe4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        sr5 sr5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || sr5Var == null) ? null : sr5Var.f;
        if (document == null && sr5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, sr5Var, this.e, str, (document != null || sr5Var == null) ? 0L : sr5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
