// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k86 b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ j86(k86 k86Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = k86Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bm.f3(new j86(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                mj7 s1 = mj7.s1(i);
                long j = this.d;
                long j2 = -j;
                ze2 g1 = s1.g1(j2, false, null);
                TLRPC.Chat M0 = mj7.s1(i).M0(Long.valueOf(j2));
                mj7.s1(i).j1(j);
                jvc.l(M0, null, false, Boolean.valueOf(g1 == null || !g1.b.rtmp_stream), this.b.h, this.e, k5Var);
                break;
        }
    }
}
