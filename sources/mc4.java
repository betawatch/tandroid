// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class mc4 implements Runnable {
    public final /* synthetic */ ad4 a;
    public final /* synthetic */ kc4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ ep5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ lc4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ mc4(ad4 ad4Var, kc4[] kc4VarArr, TLRPC.Document document, ep5 ep5Var, Object obj, int i, lc4 lc4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = ad4Var;
        this.b = kc4VarArr;
        this.c = document;
        this.d = ep5Var;
        this.e = obj;
        this.f = i;
        this.h = lc4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        ep5 ep5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || ep5Var == null) ? null : ep5Var.f;
        if (document == null && ep5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.Y(document, null, null, tL_fileLocationToBeDeprecated, ep5Var, this.e, str, (document != null || ep5Var == null) ? 0L : ep5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
