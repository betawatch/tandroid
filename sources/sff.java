// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class sff {
    public wmf a(cnf cnfVar) {
        wmf wmfVar;
        wmf wmfVar2 = wmf.d;
        synchronized (cnfVar) {
            wmfVar = cnfVar.b;
            if (wmfVar != wmfVar2) {
                cnfVar.b = wmfVar2;
            }
        }
        return wmfVar;
    }

    public anf b(cnf cnfVar) {
        anf anfVar;
        anf anfVar2 = anf.c;
        synchronized (cnfVar) {
            anfVar = cnfVar.c;
            if (anfVar != anfVar2) {
                cnfVar.c = anfVar2;
            }
        }
        return anfVar;
    }

    public void c(anf anfVar, anf anfVar2) {
        anfVar.b = anfVar2;
    }

    public void d(anf anfVar, Thread thread) {
        anfVar.a = thread;
    }

    public boolean e(cnf cnfVar, wmf wmfVar, wmf wmfVar2) {
        synchronized (cnfVar) {
            if (cnfVar.b != wmfVar) {
                return false;
            }
            cnfVar.b = wmfVar2;
            return true;
        }
    }

    public boolean f(cnf cnfVar, Object obj, Object obj2) {
        synchronized (cnfVar) {
            if (cnfVar.a != obj) {
                return false;
            }
            cnfVar.a = obj2;
            return true;
        }
    }

    public boolean g(cnf cnfVar, anf anfVar, anf anfVar2) {
        synchronized (cnfVar) {
            if (cnfVar.c != anfVar) {
                return false;
            }
            cnfVar.c = anfVar2;
            return true;
        }
    }
}
