// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bbe extends ysf {
    @Override // ysf
    public final vae a(age ageVar) {
        vae vaeVar;
        vae vaeVar2 = vae.d;
        synchronized (ageVar) {
            vaeVar = ageVar.b;
            if (vaeVar != vaeVar2) {
                ageVar.b = vaeVar2;
            }
        }
        return vaeVar;
    }

    @Override // ysf
    public final dbe b(age ageVar) {
        dbe dbeVar;
        dbe dbeVar2 = dbe.c;
        synchronized (ageVar) {
            dbeVar = ageVar.c;
            if (dbeVar != dbeVar2) {
                ageVar.c = dbeVar2;
            }
        }
        return dbeVar;
    }

    @Override // ysf
    public final void c(dbe dbeVar, dbe dbeVar2) {
        dbeVar.b = dbeVar2;
    }

    @Override // ysf
    public final void d(dbe dbeVar, Thread thread) {
        dbeVar.a = thread;
    }

    @Override // ysf
    public final boolean e(age ageVar, vae vaeVar, vae vaeVar2) {
        synchronized (ageVar) {
            if (ageVar.b != vaeVar) {
                return false;
            }
            ageVar.b = vaeVar2;
            return true;
        }
    }

    @Override // ysf
    public final boolean f(jbe jbeVar, Object obj, Object obj2) {
        synchronized (jbeVar) {
            if (jbeVar.a != obj) {
                return false;
            }
            jbeVar.a = obj2;
            return true;
        }
    }

    @Override // ysf
    public final boolean g(jbe jbeVar, dbe dbeVar, dbe dbeVar2) {
        synchronized (jbeVar) {
            if (jbeVar.c != dbeVar) {
                return false;
            }
            jbeVar.c = dbeVar2;
            return true;
        }
    }
}
