// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class ce4 implements Runnable {
    public final /* synthetic */ qe4 a;
    public final /* synthetic */ ae4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ dr5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ be4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ ce4(qe4 qe4Var, ae4[] ae4VarArr, TLRPC.Document document, dr5 dr5Var, Object obj, int i, be4 be4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = qe4Var;
        this.b = ae4VarArr;
        this.c = document;
        this.d = dr5Var;
        this.e = obj;
        this.f = i;
        this.h = be4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        dr5 dr5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || dr5Var == null) ? null : dr5Var.f;
        if (document == null && dr5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, dr5Var, this.e, str, (document != null || dr5Var == null) ? 0L : dr5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
