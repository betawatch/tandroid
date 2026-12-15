// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ozd extends chf {
    @Override // chf
    public final izd a(o4e o4eVar) {
        izd izdVar;
        izd izdVar2 = izd.d;
        synchronized (o4eVar) {
            izdVar = o4eVar.b;
            if (izdVar != izdVar2) {
                o4eVar.b = izdVar2;
            }
        }
        return izdVar;
    }

    @Override // chf
    public final qzd b(o4e o4eVar) {
        qzd qzdVar;
        qzd qzdVar2 = qzd.c;
        synchronized (o4eVar) {
            qzdVar = o4eVar.c;
            if (qzdVar != qzdVar2) {
                o4eVar.c = qzdVar2;
            }
        }
        return qzdVar;
    }

    @Override // chf
    public final void c(qzd qzdVar, qzd qzdVar2) {
        qzdVar.b = qzdVar2;
    }

    @Override // chf
    public final void d(qzd qzdVar, Thread thread) {
        qzdVar.a = thread;
    }

    @Override // chf
    public final boolean e(o4e o4eVar, izd izdVar, izd izdVar2) {
        synchronized (o4eVar) {
            if (o4eVar.b != izdVar) {
                return false;
            }
            o4eVar.b = izdVar2;
            return true;
        }
    }

    @Override // chf
    public final boolean f(wzd wzdVar, Object obj, Object obj2) {
        synchronized (wzdVar) {
            if (wzdVar.a != obj) {
                return false;
            }
            wzdVar.a = obj2;
            return true;
        }
    }

    @Override // chf
    public final boolean g(wzd wzdVar, qzd qzdVar, qzd qzdVar2) {
        synchronized (wzdVar) {
            if (wzdVar.c != qzdVar) {
                return false;
            }
            wzdVar.c = qzdVar2;
            return true;
        }
    }
}
