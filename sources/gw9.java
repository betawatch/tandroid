// default package

import android.os.Handler;
import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw9 b;
    public final /* synthetic */ by9 c;
    public final /* synthetic */ long d;

    public /* synthetic */ gw9(pw9 pw9Var, by9 by9Var, long j, byte b) {
        this.a = b;
        this.b = pw9Var;
        this.c = by9Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pw9 pw9Var = this.b;
                pw9Var.c.post(new gw9(pw9Var, this.c, this.d, (byte) 1));
                break;
            default:
                pw9 pw9Var2 = this.b;
                by9 by9Var = this.c;
                long j = this.d;
                if (pw9Var2.U && pw9Var2.F == by9Var) {
                    pw9Var2.j.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + pw9.y(j));
                    iy9 iy9Var = (iy9) pw9Var2.k.b;
                    Handler handler = iy9Var.i;
                    xl4 xl4Var = iy9Var.d;
                    Objects.requireNonNull(xl4Var);
                    handler.post(new du9(xl4Var, (byte) 4));
                    break;
                }
                break;
        }
    }
}
