// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jo4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wod wodVar;
        bpd bpdVar;
        switch (this.a) {
            case 0:
                ko4 ko4Var = (ko4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    po4 po4Var = ko4Var.N;
                    po4Var.a = true;
                    po4Var.b = true;
                }
                if (z2) {
                    ko4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(ko4Var.e0 - currentTimeMillis) > 30) {
                    ko4Var.e0 = currentTimeMillis;
                    ko4Var.h0.run();
                    break;
                }
                break;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (wodVar = zVar.R) != null && (bpdVar = wodVar.g) != null && bpdVar.w && !bpdVar.x) {
                    bpdVar.l(z4, z5, z6);
                    break;
                }
                break;
        }
    }
}
