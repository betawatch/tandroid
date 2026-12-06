// default package

import android.os.Handler;
import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class gu9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu9 b;
    public final /* synthetic */ cw9 c;
    public final /* synthetic */ long d;

    public /* synthetic */ gu9(qu9 qu9Var, cw9 cw9Var, long j, byte b) {
        this.a = b;
        this.b = qu9Var;
        this.c = cw9Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qu9 qu9Var = this.b;
                qu9Var.c.post(new gu9(qu9Var, this.c, this.d, (byte) 1));
                break;
            default:
                qu9 qu9Var2 = this.b;
                cw9 cw9Var = this.c;
                long j = this.d;
                if (qu9Var2.U && qu9Var2.F == cw9Var) {
                    qu9Var2.j.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + qu9.y(j));
                    jw9 jw9Var = (jw9) qu9Var2.k.b;
                    Handler handler = jw9Var.i;
                    kt4 kt4Var = jw9Var.d;
                    Objects.requireNonNull(kt4Var);
                    handler.post(new u79(kt4Var, (byte) 26));
                    break;
                }
                break;
        }
    }
}
