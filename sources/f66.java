// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class f66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g66 b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ f66(g66 g66Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = g66Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ul.e3(new f66(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                qh7 s1 = qh7.s1(i);
                long j = this.d;
                long j2 = -j;
                qe2 g1 = s1.g1(j2, false, null);
                TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(j2));
                qh7.s1(i).j1(j);
                xsc.l(M0, null, false, Boolean.valueOf(g1 == null || !g1.b.rtmp_stream), this.b.h, this.e, k5Var);
                break;
        }
    }
}
