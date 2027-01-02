// default package

import android.os.Handler;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class sm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn9 b;
    public final /* synthetic */ vo9 c;
    public final /* synthetic */ long d;

    public /* synthetic */ sm9(cn9 cn9Var, vo9 vo9Var, long j, byte b) {
        this.a = b;
        this.b = cn9Var;
        this.c = vo9Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cn9 cn9Var = this.b;
                cn9Var.c.post(new sm9(cn9Var, this.c, this.d, (byte) 1));
                break;
            default:
                cn9 cn9Var2 = this.b;
                vo9 vo9Var = this.c;
                long j = this.d;
                if (cn9Var2.V && cn9Var2.F == vo9Var) {
                    cn9Var2.j.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + cn9.y(j));
                    bp9 bp9Var = (bp9) cn9Var2.k.b;
                    Handler handler = bp9Var.i;
                    ya3 ya3Var = bp9Var.d;
                    Objects.requireNonNull(ya3Var);
                    handler.post(new so9(ya3Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
