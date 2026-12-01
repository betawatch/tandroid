// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class v46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w46 b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ v46(w46 w46Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = w46Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gl.d3(new v46(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                fg7 s1 = fg7.s1(i);
                long j = this.d;
                long j2 = -j;
                yd2 g1 = s1.g1(j2, false, null);
                TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(j2));
                fg7.s1(i).j1(j);
                gqc.l(M0, null, false, Boolean.valueOf(g1 == null || !g1.b.rtmp_stream), this.b.h, this.e, k5Var);
                break;
        }
    }
}
