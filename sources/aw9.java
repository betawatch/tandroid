// default package

import android.os.Handler;
import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class aw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw9 b;
    public final /* synthetic */ vx9 c;
    public final /* synthetic */ long d;

    public /* synthetic */ aw9(jw9 jw9Var, vx9 vx9Var, long j, byte b) {
        this.a = b;
        this.b = jw9Var;
        this.c = vx9Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                jw9 jw9Var = this.b;
                jw9Var.c.post(new aw9(jw9Var, this.c, this.d, (byte) 1));
                break;
            default:
                jw9 jw9Var2 = this.b;
                vx9 vx9Var = this.c;
                long j = this.d;
                if (jw9Var2.U && jw9Var2.F == vx9Var) {
                    jw9Var2.j.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + jw9.y(j));
                    cy9 cy9Var = (cy9) jw9Var2.k.b;
                    Handler handler = cy9Var.i;
                    ul4 ul4Var = cy9Var.d;
                    Objects.requireNonNull(ul4Var);
                    handler.post(new fv9(ul4Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
