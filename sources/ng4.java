// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ng4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n3d n3dVar;
        s3d s3dVar;
        switch (this.a) {
            case 0:
                og4 og4Var = (og4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    rg4 rg4Var = og4Var.K;
                    rg4Var.a = true;
                    rg4Var.b = true;
                }
                if (z2) {
                    og4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(og4Var.b0 - currentTimeMillis) > 30) {
                    og4Var.b0 = currentTimeMillis;
                    og4Var.e0.run();
                    break;
                }
                break;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (n3dVar = zVar.R) != null && (s3dVar = n3dVar.g) != null && s3dVar.w && !s3dVar.x) {
                    s3dVar.l(z4, z5, z6);
                    break;
                }
                break;
        }
    }
}
