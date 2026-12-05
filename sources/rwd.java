// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class rwd extends def {
    @Override // def
    public final lwd a(r1e r1eVar) {
        lwd lwdVar;
        lwd lwdVar2 = lwd.d;
        synchronized (r1eVar) {
            lwdVar = r1eVar.b;
            if (lwdVar != lwdVar2) {
                r1eVar.b = lwdVar2;
            }
        }
        return lwdVar;
    }

    @Override // def
    public final twd b(r1e r1eVar) {
        twd twdVar;
        twd twdVar2 = twd.c;
        synchronized (r1eVar) {
            twdVar = r1eVar.c;
            if (twdVar != twdVar2) {
                r1eVar.c = twdVar2;
            }
        }
        return twdVar;
    }

    @Override // def
    public final void c(twd twdVar, twd twdVar2) {
        twdVar.b = twdVar2;
    }

    @Override // def
    public final void d(twd twdVar, Thread thread) {
        twdVar.a = thread;
    }

    @Override // def
    public final boolean e(r1e r1eVar, lwd lwdVar, lwd lwdVar2) {
        synchronized (r1eVar) {
            if (r1eVar.b != lwdVar) {
                return false;
            }
            r1eVar.b = lwdVar2;
            return true;
        }
    }

    @Override // def
    public final boolean f(zwd zwdVar, Object obj, Object obj2) {
        synchronized (zwdVar) {
            if (zwdVar.a != obj) {
                return false;
            }
            zwdVar.a = obj2;
            return true;
        }
    }

    @Override // def
    public final boolean g(zwd zwdVar, twd twdVar, twd twdVar2) {
        synchronized (zwdVar) {
            if (zwdVar.c != twdVar) {
                return false;
            }
            zwdVar.c = twdVar2;
            return true;
        }
    }
}
