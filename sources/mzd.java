// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mzd extends ahf {
    @Override // ahf
    public final gzd a(m4e m4eVar) {
        gzd gzdVar;
        gzd gzdVar2 = gzd.d;
        synchronized (m4eVar) {
            gzdVar = m4eVar.b;
            if (gzdVar != gzdVar2) {
                m4eVar.b = gzdVar2;
            }
        }
        return gzdVar;
    }

    @Override // ahf
    public final ozd b(m4e m4eVar) {
        ozd ozdVar;
        ozd ozdVar2 = ozd.c;
        synchronized (m4eVar) {
            ozdVar = m4eVar.c;
            if (ozdVar != ozdVar2) {
                m4eVar.c = ozdVar2;
            }
        }
        return ozdVar;
    }

    @Override // ahf
    public final void c(ozd ozdVar, ozd ozdVar2) {
        ozdVar.b = ozdVar2;
    }

    @Override // ahf
    public final void d(ozd ozdVar, Thread thread) {
        ozdVar.a = thread;
    }

    @Override // ahf
    public final boolean e(m4e m4eVar, gzd gzdVar, gzd gzdVar2) {
        synchronized (m4eVar) {
            if (m4eVar.b != gzdVar) {
                return false;
            }
            m4eVar.b = gzdVar2;
            return true;
        }
    }

    @Override // ahf
    public final boolean f(uzd uzdVar, Object obj, Object obj2) {
        synchronized (uzdVar) {
            if (uzdVar.a != obj) {
                return false;
            }
            uzdVar.a = obj2;
            return true;
        }
    }

    @Override // ahf
    public final boolean g(uzd uzdVar, ozd ozdVar, ozd ozdVar2) {
        synchronized (uzdVar) {
            if (uzdVar.c != ozdVar) {
                return false;
            }
            uzdVar.c = ozdVar2;
            return true;
        }
    }
}
