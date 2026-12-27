// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class sj4 implements Runnable {
    public final /* synthetic */ gk4 a;
    public final /* synthetic */ qj4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ mz5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ rj4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ sj4(gk4 gk4Var, qj4[] qj4VarArr, TLRPC.Document document, mz5 mz5Var, Object obj, int i, rj4 rj4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = gk4Var;
        this.b = qj4VarArr;
        this.c = document;
        this.d = mz5Var;
        this.e = obj;
        this.f = i;
        this.h = rj4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        mz5 mz5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || mz5Var == null) ? null : mz5Var.f;
        if (document == null && mz5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.b0(document, null, null, tL_fileLocationToBeDeprecated, mz5Var, this.e, str, (document != null || mz5Var == null) ? 0L : mz5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
