// default package

import android.os.Handler;
import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ev9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov9 b;
    public final /* synthetic */ ix9 c;
    public final /* synthetic */ long d;

    public /* synthetic */ ev9(ov9 ov9Var, ix9 ix9Var, long j, byte b) {
        this.a = b;
        this.b = ov9Var;
        this.c = ix9Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ov9 ov9Var = this.b;
                ov9Var.c.post(new ev9(ov9Var, this.c, this.d, (byte) 1));
                break;
            default:
                ov9 ov9Var2 = this.b;
                ix9 ix9Var = this.c;
                long j = this.d;
                if (ov9Var2.V && ov9Var2.F == ix9Var) {
                    ov9Var2.j.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + ov9.y(j));
                    ox9 ox9Var = (ox9) ov9Var2.k.b;
                    Handler handler = ox9Var.i;
                    mk4 mk4Var = ox9Var.d;
                    Objects.requireNonNull(mk4Var);
                    handler.post(new fx9(mk4Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
