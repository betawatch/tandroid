// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class j76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k76 b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ j76(k76 k76Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = k76Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                am.f3(new j76(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                li7 s1 = li7.s1(i);
                long j = this.d;
                long j2 = -j;
                te2 g1 = s1.g1(j2, false, null);
                TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(j2));
                li7.s1(i).j1(j);
                gtc.l(M0, null, false, Boolean.valueOf(g1 == null || !g1.b.rtmp_stream), this.b.h, this.e, k5Var);
                break;
        }
    }
}
