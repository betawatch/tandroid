// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class qd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd6 b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ qd6(rd6 rd6Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = rd6Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cm.f3(new qd6(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                ep7 s1 = ep7.s1(i);
                long j = this.d;
                long j2 = -j;
                bg2 g1 = s1.g1(j2, false, null);
                TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(j2));
                ep7.s1(i).j1(j);
                u5d.l(M0, null, false, Boolean.valueOf(g1 == null || !g1.b.rtmp_stream), this.b.h, this.e, k5Var);
                break;
        }
    }
}
