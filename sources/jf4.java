// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class jf4 implements Runnable {
    public final /* synthetic */ xf4 a;
    public final /* synthetic */ hf4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ tt5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ if4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ jf4(xf4 xf4Var, hf4[] hf4VarArr, TLRPC.Document document, tt5 tt5Var, Object obj, int i, if4 if4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = xf4Var;
        this.b = hf4VarArr;
        this.c = document;
        this.d = tt5Var;
        this.e = obj;
        this.f = i;
        this.h = if4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        tt5 tt5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || tt5Var == null) ? null : tt5Var.f;
        if (document == null && tt5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, tt5Var, this.e, str, (document != null || tt5Var == null) ? 0L : tt5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
