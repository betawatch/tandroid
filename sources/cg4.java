// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class cg4 implements Runnable {
    public final /* synthetic */ pg4 a;
    public final /* synthetic */ ag4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ au5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ bg4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ cg4(pg4 pg4Var, ag4[] ag4VarArr, TLRPC.Document document, au5 au5Var, Object obj, int i, bg4 bg4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = pg4Var;
        this.b = ag4VarArr;
        this.c = document;
        this.d = au5Var;
        this.e = obj;
        this.f = i;
        this.h = bg4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        au5 au5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || au5Var == null) ? null : au5Var.f;
        if (document == null && au5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.b0(document, null, null, tL_fileLocationToBeDeprecated, au5Var, this.e, str, (document != null || au5Var == null) ? 0L : au5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
