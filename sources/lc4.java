// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lc4 implements Runnable {
    public final /* synthetic */ zc4 a;
    public final /* synthetic */ jc4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ mp5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ kc4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ lc4(zc4 zc4Var, jc4[] jc4VarArr, TLRPC.Document document, mp5 mp5Var, Object obj, int i, kc4 kc4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = zc4Var;
        this.b = jc4VarArr;
        this.c = document;
        this.d = mp5Var;
        this.e = obj;
        this.f = i;
        this.h = kc4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        mp5 mp5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || mp5Var == null) ? null : mp5Var.f;
        if (document == null && mp5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.Z(document, null, null, tL_fileLocationToBeDeprecated, mp5Var, this.e, str, (document != null || mp5Var == null) ? 0L : mp5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
