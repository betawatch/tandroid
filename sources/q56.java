// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class q56 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r56 b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ q56(r56 r56Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = r56Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ol.d3(new q56(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                zg7 s1 = zg7.s1(i);
                long j = this.d;
                long j2 = -j;
                le2 g1 = s1.g1(j2, false, null);
                TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(j2));
                zg7.s1(i).j1(j);
                brc.l(M0, null, false, Boolean.valueOf(g1 == null || !g1.b.rtmp_stream), this.b.h, this.e, k5Var);
                break;
        }
    }
}
