// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class li4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ li4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j7d j7dVar;
        o7d o7dVar;
        switch (this.a) {
            case 0:
                mi4 mi4Var = (mi4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    pi4 pi4Var = mi4Var.K;
                    pi4Var.a = true;
                    pi4Var.b = true;
                }
                if (z2) {
                    mi4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(mi4Var.b0 - currentTimeMillis) > 30) {
                    mi4Var.b0 = currentTimeMillis;
                    mi4Var.e0.run();
                    break;
                }
                break;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (j7dVar = zVar.R) != null && (o7dVar = j7dVar.g) != null && o7dVar.w && !o7dVar.x) {
                    o7dVar.l(z4, z5, z6);
                    break;
                }
                break;
        }
    }
}
