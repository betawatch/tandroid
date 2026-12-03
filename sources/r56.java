// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class r56 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s56 b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ r56(s56 s56Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = s56Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pl.e3(new r56(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                ah7 s1 = ah7.s1(i);
                long j = this.d;
                long j2 = -j;
                me2 g1 = s1.g1(j2, false, null);
                TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(j2));
                ah7.s1(i).j1(j);
                brc.l(M0, null, false, Boolean.valueOf(g1 == null || !g1.b.rtmp_stream), this.b.h, this.e, k5Var);
                break;
        }
    }
}
