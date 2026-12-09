// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class te4 implements Runnable {
    public final /* synthetic */ hf4 a;
    public final /* synthetic */ re4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ ws5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ se4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ te4(hf4 hf4Var, re4[] re4VarArr, TLRPC.Document document, ws5 ws5Var, Object obj, int i, se4 se4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = hf4Var;
        this.b = re4VarArr;
        this.c = document;
        this.d = ws5Var;
        this.e = obj;
        this.f = i;
        this.h = se4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        ws5 ws5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || ws5Var == null) ? null : ws5Var.f;
        if (document == null && ws5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, ws5Var, this.e, str, (document != null || ws5Var == null) ? 0L : ws5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
