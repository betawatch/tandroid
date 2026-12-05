// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class lhf {
    public lof a(rof rofVar) {
        lof lofVar;
        lof lofVar2 = lof.d;
        synchronized (rofVar) {
            lofVar = rofVar.b;
            if (lofVar != lofVar2) {
                rofVar.b = lofVar2;
            }
        }
        return lofVar;
    }

    public pof b(rof rofVar) {
        pof pofVar;
        pof pofVar2 = pof.c;
        synchronized (rofVar) {
            pofVar = rofVar.c;
            if (pofVar != pofVar2) {
                rofVar.c = pofVar2;
            }
        }
        return pofVar;
    }

    public void c(pof pofVar, pof pofVar2) {
        pofVar.b = pofVar2;
    }

    public void d(pof pofVar, Thread thread) {
        pofVar.a = thread;
    }

    public boolean e(rof rofVar, lof lofVar, lof lofVar2) {
        synchronized (rofVar) {
            if (rofVar.b != lofVar) {
                return false;
            }
            rofVar.b = lofVar2;
            return true;
        }
    }

    public boolean f(rof rofVar, Object obj, Object obj2) {
        synchronized (rofVar) {
            if (rofVar.a != obj) {
                return false;
            }
            rofVar.a = obj2;
            return true;
        }
    }

    public boolean g(rof rofVar, pof pofVar, pof pofVar2) {
        synchronized (rofVar) {
            if (rofVar.c != pofVar) {
                return false;
            }
            rofVar.c = pofVar2;
            return true;
        }
    }
}
