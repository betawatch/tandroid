// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class oe6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pe6 b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ oe6(pe6 pe6Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = pe6Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                an.h3(new oe6(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                wp7 w1 = wp7.w1(i);
                long j = this.d;
                long j2 = -j;
                vg2 i1 = w1.i1(j2, false, null);
                TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(j2));
                wp7.w1(i).n1(j);
                wpe.l(O0, null, false, Boolean.valueOf(i1 == null || !i1.b.rtmp_stream), this.b.h, this.e, k5Var);
                break;
        }
    }
}
