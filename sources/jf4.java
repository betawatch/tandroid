// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class jf4 implements Runnable {
    public final /* synthetic */ xf4 a;
    public final /* synthetic */ hf4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ vt5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ if4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ jf4(xf4 xf4Var, hf4[] hf4VarArr, TLRPC.Document document, vt5 vt5Var, Object obj, int i, if4 if4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = xf4Var;
        this.b = hf4VarArr;
        this.c = document;
        this.d = vt5Var;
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
        vt5 vt5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || vt5Var == null) ? null : vt5Var.f;
        if (document == null && vt5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, vt5Var, this.e, str, (document != null || vt5Var == null) ? 0L : vt5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
