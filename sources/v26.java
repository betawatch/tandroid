// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class v26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w26 b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ v26(w26 w26Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = w26Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gl.d3(new v26(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                ce7 s1 = ce7.s1(i);
                long j = this.d;
                long j2 = -j;
                dd2 g1 = s1.g1(j2, false, null);
                TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(j2));
                ce7.s1(i).j1(j);
                pnc.l(M0, null, false, Boolean.valueOf(g1 == null || !g1.b.rtmp_stream), this.b.h, this.e, k5Var);
                break;
        }
    }
}
