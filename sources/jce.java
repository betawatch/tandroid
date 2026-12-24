// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jce extends fuf {
    @Override // fuf
    public final dce a(jhe jheVar) {
        dce dceVar;
        dce dceVar2 = dce.d;
        synchronized (jheVar) {
            dceVar = jheVar.b;
            if (dceVar != dceVar2) {
                jheVar.b = dceVar2;
            }
        }
        return dceVar;
    }

    @Override // fuf
    public final lce b(jhe jheVar) {
        lce lceVar;
        lce lceVar2 = lce.c;
        synchronized (jheVar) {
            lceVar = jheVar.c;
            if (lceVar != lceVar2) {
                jheVar.c = lceVar2;
            }
        }
        return lceVar;
    }

    @Override // fuf
    public final void c(lce lceVar, lce lceVar2) {
        lceVar.b = lceVar2;
    }

    @Override // fuf
    public final void d(lce lceVar, Thread thread) {
        lceVar.a = thread;
    }

    @Override // fuf
    public final boolean e(jhe jheVar, dce dceVar, dce dceVar2) {
        synchronized (jheVar) {
            if (jheVar.b != dceVar) {
                return false;
            }
            jheVar.b = dceVar2;
            return true;
        }
    }

    @Override // fuf
    public final boolean f(rce rceVar, Object obj, Object obj2) {
        synchronized (rceVar) {
            if (rceVar.a != obj) {
                return false;
            }
            rceVar.a = obj2;
            return true;
        }
    }

    @Override // fuf
    public final boolean g(rce rceVar, lce lceVar, lce lceVar2) {
        synchronized (rceVar) {
            if (rceVar.c != lceVar) {
                return false;
            }
            rceVar.c = lceVar2;
            return true;
        }
    }
}
