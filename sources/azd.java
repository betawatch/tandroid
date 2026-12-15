// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class azd extends ogf {
    @Override // ogf
    public final uyd a(a4e a4eVar) {
        uyd uydVar;
        uyd uydVar2 = uyd.d;
        synchronized (a4eVar) {
            uydVar = a4eVar.b;
            if (uydVar != uydVar2) {
                a4eVar.b = uydVar2;
            }
        }
        return uydVar;
    }

    @Override // ogf
    public final czd b(a4e a4eVar) {
        czd czdVar;
        czd czdVar2 = czd.c;
        synchronized (a4eVar) {
            czdVar = a4eVar.c;
            if (czdVar != czdVar2) {
                a4eVar.c = czdVar2;
            }
        }
        return czdVar;
    }

    @Override // ogf
    public final void c(czd czdVar, czd czdVar2) {
        czdVar.b = czdVar2;
    }

    @Override // ogf
    public final void d(czd czdVar, Thread thread) {
        czdVar.a = thread;
    }

    @Override // ogf
    public final boolean e(a4e a4eVar, uyd uydVar, uyd uydVar2) {
        synchronized (a4eVar) {
            if (a4eVar.b != uydVar) {
                return false;
            }
            a4eVar.b = uydVar2;
            return true;
        }
    }

    @Override // ogf
    public final boolean f(izd izdVar, Object obj, Object obj2) {
        synchronized (izdVar) {
            if (izdVar.a != obj) {
                return false;
            }
            izdVar.a = obj2;
            return true;
        }
    }

    @Override // ogf
    public final boolean g(izd izdVar, czd czdVar, czd czdVar2) {
        synchronized (izdVar) {
            if (izdVar.c != czdVar) {
                return false;
            }
            izdVar.c = czdVar2;
            return true;
        }
    }
}
