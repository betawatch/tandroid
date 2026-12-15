// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class nkf {
    public jrf a(prf prfVar) {
        jrf jrfVar;
        jrf jrfVar2 = jrf.d;
        synchronized (prfVar) {
            jrfVar = prfVar.b;
            if (jrfVar != jrfVar2) {
                prfVar.b = jrfVar2;
            }
        }
        return jrfVar;
    }

    public nrf b(prf prfVar) {
        nrf nrfVar;
        nrf nrfVar2 = nrf.c;
        synchronized (prfVar) {
            nrfVar = prfVar.c;
            if (nrfVar != nrfVar2) {
                prfVar.c = nrfVar2;
            }
        }
        return nrfVar;
    }

    public void c(nrf nrfVar, nrf nrfVar2) {
        nrfVar.b = nrfVar2;
    }

    public void d(nrf nrfVar, Thread thread) {
        nrfVar.a = thread;
    }

    public boolean e(prf prfVar, jrf jrfVar, jrf jrfVar2) {
        synchronized (prfVar) {
            if (prfVar.b != jrfVar) {
                return false;
            }
            prfVar.b = jrfVar2;
            return true;
        }
    }

    public boolean f(prf prfVar, Object obj, Object obj2) {
        synchronized (prfVar) {
            if (prfVar.a != obj) {
                return false;
            }
            prfVar.a = obj2;
            return true;
        }
    }

    public boolean g(prf prfVar, nrf nrfVar, nrf nrfVar2) {
        synchronized (prfVar) {
            if (prfVar.c != nrfVar) {
                return false;
            }
            prfVar.c = nrfVar2;
            return true;
        }
    }
}
