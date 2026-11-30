// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class fc4 implements Runnable {
    public final /* synthetic */ tc4 a;
    public final /* synthetic */ dc4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ io5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ ec4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ fc4(tc4 tc4Var, dc4[] dc4VarArr, TLRPC.Document document, io5 io5Var, Object obj, int i, ec4 ec4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = tc4Var;
        this.b = dc4VarArr;
        this.c = document;
        this.d = io5Var;
        this.e = obj;
        this.f = i;
        this.h = ec4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        io5 io5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || io5Var == null) ? null : io5Var.f;
        if (document == null && io5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.Z(document, null, null, tL_fileLocationToBeDeprecated, io5Var, this.e, str, (document != null || io5Var == null) ? 0L : io5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
