// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class n76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o76 b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ n76(o76 o76Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = o76Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bm.f3(new n76(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                xi7 s1 = xi7.s1(i);
                long j = this.d;
                long j2 = -j;
                ue2 g1 = s1.g1(j2, false, null);
                TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(j2));
                xi7.s1(i).j1(j);
                ptc.l(M0, null, false, Boolean.valueOf(g1 == null || !g1.b.rtmp_stream), this.b.h, this.e, k5Var);
                break;
        }
    }
}
