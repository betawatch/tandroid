// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class if4 implements Runnable {
    public final /* synthetic */ wf4 a;
    public final /* synthetic */ gf4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ st5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ hf4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ if4(wf4 wf4Var, gf4[] gf4VarArr, TLRPC.Document document, st5 st5Var, Object obj, int i, hf4 hf4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = wf4Var;
        this.b = gf4VarArr;
        this.c = document;
        this.d = st5Var;
        this.e = obj;
        this.f = i;
        this.h = hf4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        st5 st5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || st5Var == null) ? null : st5Var.f;
        if (document == null && st5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, st5Var, this.e, str, (document != null || st5Var == null) ? 0L : st5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
