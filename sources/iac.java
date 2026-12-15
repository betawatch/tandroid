// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sac b;

    public /* synthetic */ iac(sac sacVar, byte b) {
        this.a = b;
        this.b = sacVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nb6 nb6Var;
        byte b = this.a;
        sac sacVar = this.b;
        switch (b) {
            case 0:
                sacVar.P = null;
                sacVar.j();
                break;
            default:
                long j = sacVar.b;
                if (!sacVar.d && sacVar.y > 0.0f && (nb6Var = (nb6) sacVar.r.getLayoutManager()) != null && nb6Var.M0() >= sacVar.s.c.size() - 3) {
                    if (!sacVar.i()) {
                        z8c z8cVar = lj7.s1(sacVar.a).j4;
                        long j2 = -j;
                        if (!z8cVar.e(j2)) {
                            z8cVar.o(j2);
                            break;
                        }
                    } else {
                        sacVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
