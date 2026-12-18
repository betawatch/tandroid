// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class u9e extends srf {
    @Override // srf
    public final o9e a(tee teeVar) {
        o9e o9eVar;
        o9e o9eVar2 = o9e.d;
        synchronized (teeVar) {
            o9eVar = teeVar.b;
            if (o9eVar != o9eVar2) {
                teeVar.b = o9eVar2;
            }
        }
        return o9eVar;
    }

    @Override // srf
    public final w9e b(tee teeVar) {
        w9e w9eVar;
        w9e w9eVar2 = w9e.c;
        synchronized (teeVar) {
            w9eVar = teeVar.c;
            if (w9eVar != w9eVar2) {
                teeVar.c = w9eVar2;
            }
        }
        return w9eVar;
    }

    @Override // srf
    public final void c(w9e w9eVar, w9e w9eVar2) {
        w9eVar.b = w9eVar2;
    }

    @Override // srf
    public final void d(w9e w9eVar, Thread thread) {
        w9eVar.a = thread;
    }

    @Override // srf
    public final boolean e(tee teeVar, o9e o9eVar, o9e o9eVar2) {
        synchronized (teeVar) {
            if (teeVar.b != o9eVar) {
                return false;
            }
            teeVar.b = o9eVar2;
            return true;
        }
    }

    @Override // srf
    public final boolean f(cae caeVar, Object obj, Object obj2) {
        synchronized (caeVar) {
            if (caeVar.a != obj) {
                return false;
            }
            caeVar.a = obj2;
            return true;
        }
    }

    @Override // srf
    public final boolean g(cae caeVar, w9e w9eVar, w9e w9eVar2) {
        synchronized (caeVar) {
            if (caeVar.c != w9eVar) {
                return false;
            }
            caeVar.c = w9eVar2;
            return true;
        }
    }
}
