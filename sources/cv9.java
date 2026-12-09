// default package

import android.os.Handler;
import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mv9 b;
    public final /* synthetic */ yw9 c;
    public final /* synthetic */ long d;

    public /* synthetic */ cv9(mv9 mv9Var, yw9 yw9Var, long j, byte b) {
        this.a = b;
        this.b = mv9Var;
        this.c = yw9Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                mv9 mv9Var = this.b;
                mv9Var.c.post(new cv9(mv9Var, this.c, this.d, (byte) 1));
                break;
            default:
                mv9 mv9Var2 = this.b;
                yw9 yw9Var = this.c;
                long j = this.d;
                if (mv9Var2.U && mv9Var2.F == yw9Var) {
                    mv9Var2.j.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + mv9.y(j));
                    fx9 fx9Var = (fx9) mv9Var2.k.b;
                    Handler handler = fx9Var.i;
                    wr3 wr3Var = fx9Var.d;
                    Objects.requireNonNull(wr3Var);
                    handler.post(new ku9(wr3Var, (byte) 2));
                    break;
                }
                break;
        }
    }
}
