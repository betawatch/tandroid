// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ak4 implements Runnable {
    public final /* synthetic */ ok4 a;
    public final /* synthetic */ yj4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ xz5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ zj4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ ak4(ok4 ok4Var, yj4[] yj4VarArr, TLRPC.Document document, xz5 xz5Var, Object obj, int i, zj4 zj4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = ok4Var;
        this.b = yj4VarArr;
        this.c = document;
        this.d = xz5Var;
        this.e = obj;
        this.f = i;
        this.h = zj4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        xz5 xz5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || xz5Var == null) ? null : xz5Var.f;
        if (document == null && xz5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.b0(document, null, null, tL_fileLocationToBeDeprecated, xz5Var, this.e, str, (document != null || xz5Var == null) ? 0L : xz5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
