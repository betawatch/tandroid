// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
