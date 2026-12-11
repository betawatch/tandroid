// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ixd extends vef {
    @Override // vef
    public final cxd a(i2e i2eVar) {
        cxd cxdVar;
        cxd cxdVar2 = cxd.d;
        synchronized (i2eVar) {
            cxdVar = i2eVar.b;
            if (cxdVar != cxdVar2) {
                i2eVar.b = cxdVar2;
            }
        }
        return cxdVar;
    }

    @Override // vef
    public final kxd b(i2e i2eVar) {
        kxd kxdVar;
        kxd kxdVar2 = kxd.c;
        synchronized (i2eVar) {
            kxdVar = i2eVar.c;
            if (kxdVar != kxdVar2) {
                i2eVar.c = kxdVar2;
            }
        }
        return kxdVar;
    }

    @Override // vef
    public final void c(kxd kxdVar, kxd kxdVar2) {
        kxdVar.b = kxdVar2;
    }

    @Override // vef
    public final void d(kxd kxdVar, Thread thread) {
        kxdVar.a = thread;
    }

    @Override // vef
    public final boolean e(i2e i2eVar, cxd cxdVar, cxd cxdVar2) {
        synchronized (i2eVar) {
            if (i2eVar.b != cxdVar) {
                return false;
            }
            i2eVar.b = cxdVar2;
            return true;
        }
    }

    @Override // vef
    public final boolean f(qxd qxdVar, Object obj, Object obj2) {
        synchronized (qxdVar) {
            if (qxdVar.a != obj) {
                return false;
            }
            qxdVar.a = obj2;
            return true;
        }
    }

    @Override // vef
    public final boolean g(qxd qxdVar, kxd kxdVar, kxd kxdVar2) {
        synchronized (qxdVar) {
            if (qxdVar.c != kxdVar) {
                return false;
            }
            qxdVar.c = kxdVar2;
            return true;
        }
    }
}
