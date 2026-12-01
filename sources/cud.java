// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class cud extends kbf {
    @Override // kbf
    public final wtd a(bzd bzdVar) {
        wtd wtdVar;
        wtd wtdVar2 = wtd.d;
        synchronized (bzdVar) {
            wtdVar = bzdVar.b;
            if (wtdVar != wtdVar2) {
                bzdVar.b = wtdVar2;
            }
        }
        return wtdVar;
    }

    @Override // kbf
    public final eud b(bzd bzdVar) {
        eud eudVar;
        eud eudVar2 = eud.c;
        synchronized (bzdVar) {
            eudVar = bzdVar.c;
            if (eudVar != eudVar2) {
                bzdVar.c = eudVar2;
            }
        }
        return eudVar;
    }

    @Override // kbf
    public final void c(eud eudVar, eud eudVar2) {
        eudVar.b = eudVar2;
    }

    @Override // kbf
    public final void d(eud eudVar, Thread thread) {
        eudVar.a = thread;
    }

    @Override // kbf
    public final boolean e(bzd bzdVar, wtd wtdVar, wtd wtdVar2) {
        synchronized (bzdVar) {
            if (bzdVar.b != wtdVar) {
                return false;
            }
            bzdVar.b = wtdVar2;
            return true;
        }
    }

    @Override // kbf
    public final boolean f(kud kudVar, Object obj, Object obj2) {
        synchronized (kudVar) {
            if (kudVar.a != obj) {
                return false;
            }
            kudVar.a = obj2;
            return true;
        }
    }

    @Override // kbf
    public final boolean g(kud kudVar, eud eudVar, eud eudVar2) {
        synchronized (kudVar) {
            if (kudVar.c != eudVar) {
                return false;
            }
            kudVar.c = eudVar2;
            return true;
        }
    }
}
