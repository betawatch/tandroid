// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class qe6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ re6 b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ qe6(re6 re6Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = re6Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                an.h3(new qe6(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                kq7 w1 = kq7.w1(i);
                long j = this.d;
                long j2 = -j;
                wg2 i1 = w1.i1(j2, false, null);
                TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(j2));
                kq7.w1(i).n1(j);
                lre.l(O0, null, false, Boolean.valueOf(i1 == null || !i1.b.rtmp_stream), this.b.h, this.e, k5Var);
                break;
        }
    }
}
