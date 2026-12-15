// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class l86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m86 b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ l86(m86 m86Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = m86Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bm.f3(new l86(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                oj7 s1 = oj7.s1(i);
                long j = this.d;
                long j2 = -j;
                ze2 g1 = s1.g1(j2, false, null);
                TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(j2));
                oj7.s1(i).j1(j);
                lvc.l(M0, null, false, Boolean.valueOf(g1 == null || !g1.b.rtmp_stream), this.b.h, this.e, k5Var);
                break;
        }
    }
}
