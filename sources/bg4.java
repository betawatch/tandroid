// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class bg4 implements Runnable {
    public final /* synthetic */ og4 a;
    public final /* synthetic */ zf4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ yt5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ ag4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ bg4(og4 og4Var, zf4[] zf4VarArr, TLRPC.Document document, yt5 yt5Var, Object obj, int i, ag4 ag4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = og4Var;
        this.b = zf4VarArr;
        this.c = document;
        this.d = yt5Var;
        this.e = obj;
        this.f = i;
        this.h = ag4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        yt5 yt5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || yt5Var == null) ? null : yt5Var.f;
        if (document == null && yt5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.b0(document, null, null, tL_fileLocationToBeDeprecated, yt5Var, this.e, str, (document != null || yt5Var == null) ? 0L : yt5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
