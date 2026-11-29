// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class q36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r36 b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ q36(r36 r36Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = r36Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                hm.c3(new q36(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                ye7 t1 = ye7.t1(i);
                long j = this.d;
                long j2 = -j;
                be2 h1 = t1.h1(j2, false, null);
                TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(j2));
                ye7.t1(i).k1(j);
                aoc.l(N0, null, false, Boolean.valueOf(h1 == null || !h1.b.rtmp_stream), this.b.h, this.e, k5Var);
                break;
        }
    }
}
