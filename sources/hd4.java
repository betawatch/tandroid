// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class hd4 implements Runnable {
    public final /* synthetic */ vd4 a;
    public final /* synthetic */ fd4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ jq5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ gd4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ hd4(vd4 vd4Var, fd4[] fd4VarArr, TLRPC.Document document, jq5 jq5Var, Object obj, int i, gd4 gd4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = vd4Var;
        this.b = fd4VarArr;
        this.c = document;
        this.d = jq5Var;
        this.e = obj;
        this.f = i;
        this.h = gd4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        jq5 jq5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || jq5Var == null) ? null : jq5Var.f;
        if (document == null && jq5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, jq5Var, this.e, str, (document != null || jq5Var == null) ? 0L : jq5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
