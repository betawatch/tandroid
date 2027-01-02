// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class fc4 implements Runnable {
    public final /* synthetic */ sc4 a;
    public final /* synthetic */ dc4[] b;
    public final /* synthetic */ dsb c;
    public final /* synthetic */ vo5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ ec4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ fc4(sc4 sc4Var, dc4[] dc4VarArr, dsb dsbVar, vo5 vo5Var, Object obj, int i, ec4 ec4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = sc4Var;
        this.b = dc4VarArr;
        this.c = dsbVar;
        this.d = vo5Var;
        this.e = obj;
        this.f = i;
        this.h = ec4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dsb dsbVar = this.c;
        vo5 vo5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (dsbVar != null || vo5Var == null) ? null : vo5Var.f;
        if (dsbVar == null && vo5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.b0(dsbVar, null, null, tL_fileLocationToBeDeprecated, vo5Var, this.e, str, (dsbVar != null || vo5Var == null) ? 0L : vo5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
