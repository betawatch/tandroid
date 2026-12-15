// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class lkf {
    public hrf a(nrf nrfVar) {
        hrf hrfVar;
        hrf hrfVar2 = hrf.d;
        synchronized (nrfVar) {
            hrfVar = nrfVar.b;
            if (hrfVar != hrfVar2) {
                nrfVar.b = hrfVar2;
            }
        }
        return hrfVar;
    }

    public lrf b(nrf nrfVar) {
        lrf lrfVar;
        lrf lrfVar2 = lrf.c;
        synchronized (nrfVar) {
            lrfVar = nrfVar.c;
            if (lrfVar != lrfVar2) {
                nrfVar.c = lrfVar2;
            }
        }
        return lrfVar;
    }

    public void c(lrf lrfVar, lrf lrfVar2) {
        lrfVar.b = lrfVar2;
    }

    public void d(lrf lrfVar, Thread thread) {
        lrfVar.a = thread;
    }

    public boolean e(nrf nrfVar, hrf hrfVar, hrf hrfVar2) {
        synchronized (nrfVar) {
            if (nrfVar.b != hrfVar) {
                return false;
            }
            nrfVar.b = hrfVar2;
            return true;
        }
    }

    public boolean f(nrf nrfVar, Object obj, Object obj2) {
        synchronized (nrfVar) {
            if (nrfVar.a != obj) {
                return false;
            }
            nrfVar.a = obj2;
            return true;
        }
    }

    public boolean g(nrf nrfVar, lrf lrfVar, lrf lrfVar2) {
        synchronized (nrfVar) {
            if (nrfVar.c != lrfVar) {
                return false;
            }
            nrfVar.c = lrfVar2;
            return true;
        }
    }
}
