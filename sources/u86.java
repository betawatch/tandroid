// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class u86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bg2 b;
    public final /* synthetic */ j5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ u86(bg2 bg2Var, j5 j5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = bg2Var;
        this.c = j5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                nm.h3(new u86(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                j5 j5Var = this.c;
                int i = j5Var.a;
                mk7 w1 = mk7.w1(i);
                long j = this.d;
                long j2 = -j;
                oe2 i1 = w1.i1(j2, false, null);
                bxb O0 = mk7.w1(i).O0(Long.valueOf(j2));
                mk7.w1(i).n1(j);
                ulf.l(O0, null, false, Boolean.valueOf(i1 == null || !i1.b.rtmp_stream), (LaunchActivity) this.b.h, this.e, j5Var);
                break;
        }
    }
}
