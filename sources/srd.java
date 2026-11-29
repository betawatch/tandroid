// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class srd extends y8f {
    @Override // y8f
    public final mrd a(twd twdVar) {
        mrd mrdVar;
        mrd mrdVar2 = mrd.d;
        synchronized (twdVar) {
            mrdVar = twdVar.b;
            if (mrdVar != mrdVar2) {
                twdVar.b = mrdVar2;
            }
        }
        return mrdVar;
    }

    @Override // y8f
    public final urd b(twd twdVar) {
        urd urdVar;
        urd urdVar2 = urd.c;
        synchronized (twdVar) {
            urdVar = twdVar.c;
            if (urdVar != urdVar2) {
                twdVar.c = urdVar2;
            }
        }
        return urdVar;
    }

    @Override // y8f
    public final void c(urd urdVar, urd urdVar2) {
        urdVar.b = urdVar2;
    }

    @Override // y8f
    public final void d(urd urdVar, Thread thread) {
        urdVar.a = thread;
    }

    @Override // y8f
    public final boolean e(twd twdVar, mrd mrdVar, mrd mrdVar2) {
        synchronized (twdVar) {
            if (twdVar.b != mrdVar) {
                return false;
            }
            twdVar.b = mrdVar2;
            return true;
        }
    }

    @Override // y8f
    public final boolean f(asd asdVar, Object obj, Object obj2) {
        synchronized (asdVar) {
            if (asdVar.a != obj) {
                return false;
            }
            asdVar.a = obj2;
            return true;
        }
    }

    @Override // y8f
    public final boolean g(asd asdVar, urd urdVar, urd urdVar2) {
        synchronized (asdVar) {
            if (asdVar.c != urdVar) {
                return false;
            }
            asdVar.c = urdVar2;
            return true;
        }
    }
}
