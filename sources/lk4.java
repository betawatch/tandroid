// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lk4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f2g f2gVar;
        k2g k2gVar;
        switch (this.a) {
            case 0:
                mk4 mk4Var = (mk4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    qk4 qk4Var = mk4Var.N;
                    qk4Var.a = true;
                    qk4Var.b = true;
                }
                if (z2) {
                    mk4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(mk4Var.e0 - currentTimeMillis) > 30) {
                    mk4Var.e0 = currentTimeMillis;
                    mk4Var.h0.run();
                    break;
                }
                break;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (f2gVar = zVar.R) != null && (k2gVar = f2gVar.g) != null && k2gVar.w && !k2gVar.x) {
                    k2gVar.l(z4, z5, z6);
                    break;
                }
                break;
        }
    }
}
