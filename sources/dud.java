// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class dud extends lbf {
    @Override // lbf
    public final xtd a(czd czdVar) {
        xtd xtdVar;
        xtd xtdVar2 = xtd.d;
        synchronized (czdVar) {
            xtdVar = czdVar.b;
            if (xtdVar != xtdVar2) {
                czdVar.b = xtdVar2;
            }
        }
        return xtdVar;
    }

    @Override // lbf
    public final fud b(czd czdVar) {
        fud fudVar;
        fud fudVar2 = fud.c;
        synchronized (czdVar) {
            fudVar = czdVar.c;
            if (fudVar != fudVar2) {
                czdVar.c = fudVar2;
            }
        }
        return fudVar;
    }

    @Override // lbf
    public final void c(fud fudVar, fud fudVar2) {
        fudVar.b = fudVar2;
    }

    @Override // lbf
    public final void d(fud fudVar, Thread thread) {
        fudVar.a = thread;
    }

    @Override // lbf
    public final boolean e(czd czdVar, xtd xtdVar, xtd xtdVar2) {
        synchronized (czdVar) {
            if (czdVar.b != xtdVar) {
                return false;
            }
            czdVar.b = xtdVar2;
            return true;
        }
    }

    @Override // lbf
    public final boolean f(lud ludVar, Object obj, Object obj2) {
        synchronized (ludVar) {
            if (ludVar.a != obj) {
                return false;
            }
            ludVar.a = obj2;
            return true;
        }
    }

    @Override // lbf
    public final boolean g(lud ludVar, fud fudVar, fud fudVar2) {
        synchronized (ludVar) {
            if (ludVar.c != fudVar) {
                return false;
            }
            ludVar.c = fudVar2;
            return true;
        }
    }
}
