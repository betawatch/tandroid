// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class r86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ag2 b;
    public final /* synthetic */ j5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ r86(ag2 ag2Var, j5 j5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = ag2Var;
        this.c = j5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                nm.h3(new r86(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                j5 j5Var = this.c;
                int i = j5Var.a;
                gj7 w1 = gj7.w1(i);
                long j = this.d;
                long j2 = -j;
                ne2 i1 = w1.i1(j2, false, null);
                tub O0 = gj7.w1(i).O0(Long.valueOf(j2));
                gj7.w1(i).n1(j);
                yhf.l(O0, null, false, Boolean.valueOf(i1 == null || !i1.b.rtmp_stream), (LaunchActivity) this.b.h, this.e, j5Var);
                break;
        }
    }
}
