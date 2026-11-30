// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class grd extends m8f {
    @Override // m8f
    public final ard a(gwd gwdVar) {
        ard ardVar;
        ard ardVar2 = ard.d;
        synchronized (gwdVar) {
            ardVar = gwdVar.b;
            if (ardVar != ardVar2) {
                gwdVar.b = ardVar2;
            }
        }
        return ardVar;
    }

    @Override // m8f
    public final ird b(gwd gwdVar) {
        ird irdVar;
        ird irdVar2 = ird.c;
        synchronized (gwdVar) {
            irdVar = gwdVar.c;
            if (irdVar != irdVar2) {
                gwdVar.c = irdVar2;
            }
        }
        return irdVar;
    }

    @Override // m8f
    public final void c(ird irdVar, ird irdVar2) {
        irdVar.b = irdVar2;
    }

    @Override // m8f
    public final void d(ird irdVar, Thread thread) {
        irdVar.a = thread;
    }

    @Override // m8f
    public final boolean e(gwd gwdVar, ard ardVar, ard ardVar2) {
        synchronized (gwdVar) {
            if (gwdVar.b != ardVar) {
                return false;
            }
            gwdVar.b = ardVar2;
            return true;
        }
    }

    @Override // m8f
    public final boolean f(ord ordVar, Object obj, Object obj2) {
        synchronized (ordVar) {
            if (ordVar.a != obj) {
                return false;
            }
            ordVar.a = obj2;
            return true;
        }
    }

    @Override // m8f
    public final boolean g(ord ordVar, ird irdVar, ird irdVar2) {
        synchronized (ordVar) {
            if (ordVar.c != irdVar) {
                return false;
            }
            ordVar.c = irdVar2;
            return true;
        }
    }
}
