// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ co4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b8f b8fVar;
        g8f g8fVar;
        switch (this.a) {
            case 0:
                do4 do4Var = (do4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    go4 go4Var = do4Var.N;
                    go4Var.a = true;
                    go4Var.b = true;
                }
                if (z2) {
                    do4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(do4Var.e0 - currentTimeMillis) > 30) {
                    do4Var.e0 = currentTimeMillis;
                    do4Var.h0.run();
                    break;
                }
                break;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (b8fVar = zVar.R) != null && (g8fVar = b8fVar.g) != null && g8fVar.w && !g8fVar.x) {
                    g8fVar.l(z4, z5, z6);
                    break;
                }
                break;
        }
    }
}
