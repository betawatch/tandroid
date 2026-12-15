// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class i86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j86 b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ i86(j86 j86Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = j86Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bm.f3(new i86(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                lj7 s1 = lj7.s1(i);
                long j = this.d;
                long j2 = -j;
                ze2 g1 = s1.g1(j2, false, null);
                TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(j2));
                lj7.s1(i).j1(j);
                hvc.l(M0, null, false, Boolean.valueOf(g1 == null || !g1.b.rtmp_stream), this.b.h, this.e, k5Var);
                break;
        }
    }
}
