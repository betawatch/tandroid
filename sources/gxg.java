// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gxg extends uhi {
    @Override // uhi
    public final axg a(f2h f2hVar) {
        axg axgVar;
        axg axgVar2 = axg.d;
        synchronized (f2hVar) {
            axgVar = f2hVar.b;
            if (axgVar != axgVar2) {
                f2hVar.b = axgVar2;
            }
        }
        return axgVar;
    }

    @Override // uhi
    public final ixg b(f2h f2hVar) {
        ixg ixgVar;
        ixg ixgVar2 = ixg.c;
        synchronized (f2hVar) {
            ixgVar = f2hVar.c;
            if (ixgVar != ixgVar2) {
                f2hVar.c = ixgVar2;
            }
        }
        return ixgVar;
    }

    @Override // uhi
    public final void c(ixg ixgVar, ixg ixgVar2) {
        ixgVar.b = ixgVar2;
    }

    @Override // uhi
    public final void d(ixg ixgVar, Thread thread) {
        ixgVar.a = thread;
    }

    @Override // uhi
    public final boolean e(f2h f2hVar, axg axgVar, axg axgVar2) {
        synchronized (f2hVar) {
            if (f2hVar.b != axgVar) {
                return false;
            }
            f2hVar.b = axgVar2;
            return true;
        }
    }

    @Override // uhi
    public final boolean f(oxg oxgVar, Object obj, Object obj2) {
        synchronized (oxgVar) {
            if (oxgVar.a != obj) {
                return false;
            }
            oxgVar.a = obj2;
            return true;
        }
    }

    @Override // uhi
    public final boolean g(oxg oxgVar, ixg ixgVar, ixg ixgVar2) {
        synchronized (oxgVar) {
            if (oxgVar.c != ixgVar) {
                return false;
            }
            oxgVar.c = ixgVar2;
            return true;
        }
    }
}
