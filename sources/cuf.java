// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cuf extends cch {
    @Override // cch
    public final wtf a(azf azfVar) {
        wtf wtfVar;
        wtf wtfVar2 = wtf.d;
        synchronized (azfVar) {
            wtfVar = azfVar.b;
            if (wtfVar != wtfVar2) {
                azfVar.b = wtfVar2;
            }
        }
        return wtfVar;
    }

    @Override // cch
    public final euf b(azf azfVar) {
        euf eufVar;
        euf eufVar2 = euf.c;
        synchronized (azfVar) {
            eufVar = azfVar.c;
            if (eufVar != eufVar2) {
                azfVar.c = eufVar2;
            }
        }
        return eufVar;
    }

    @Override // cch
    public final void c(euf eufVar, euf eufVar2) {
        eufVar.b = eufVar2;
    }

    @Override // cch
    public final void d(euf eufVar, Thread thread) {
        eufVar.a = thread;
    }

    @Override // cch
    public final boolean e(azf azfVar, wtf wtfVar, wtf wtfVar2) {
        synchronized (azfVar) {
            if (azfVar.b != wtfVar) {
                return false;
            }
            azfVar.b = wtfVar2;
            return true;
        }
    }

    @Override // cch
    public final boolean f(kuf kufVar, Object obj, Object obj2) {
        synchronized (kufVar) {
            if (kufVar.a != obj) {
                return false;
            }
            kufVar.a = obj2;
            return true;
        }
    }

    @Override // cch
    public final boolean g(kuf kufVar, euf eufVar, euf eufVar2) {
        synchronized (kufVar) {
            if (kufVar.c != eufVar) {
                return false;
            }
            kufVar.c = eufVar2;
            return true;
        }
    }
}
