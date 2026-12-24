// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class gf4 implements Runnable {
    public final /* synthetic */ uf4 a;
    public final /* synthetic */ ef4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ gu5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ ff4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ gf4(uf4 uf4Var, ef4[] ef4VarArr, TLRPC.Document document, gu5 gu5Var, Object obj, int i, ff4 ff4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = uf4Var;
        this.b = ef4VarArr;
        this.c = document;
        this.d = gu5Var;
        this.e = obj;
        this.f = i;
        this.h = ff4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        gu5 gu5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || gu5Var == null) ? null : gu5Var.f;
        if (document == null && gu5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.b0(document, null, null, tL_fileLocationToBeDeprecated, gu5Var, this.e, str, (document != null || gu5Var == null) ? 0L : gu5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
