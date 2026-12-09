// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pxd extends dff {
    @Override // dff
    public final jxd a(p2e p2eVar) {
        jxd jxdVar;
        jxd jxdVar2 = jxd.d;
        synchronized (p2eVar) {
            jxdVar = p2eVar.b;
            if (jxdVar != jxdVar2) {
                p2eVar.b = jxdVar2;
            }
        }
        return jxdVar;
    }

    @Override // dff
    public final rxd b(p2e p2eVar) {
        rxd rxdVar;
        rxd rxdVar2 = rxd.c;
        synchronized (p2eVar) {
            rxdVar = p2eVar.c;
            if (rxdVar != rxdVar2) {
                p2eVar.c = rxdVar2;
            }
        }
        return rxdVar;
    }

    @Override // dff
    public final void c(rxd rxdVar, rxd rxdVar2) {
        rxdVar.b = rxdVar2;
    }

    @Override // dff
    public final void d(rxd rxdVar, Thread thread) {
        rxdVar.a = thread;
    }

    @Override // dff
    public final boolean e(p2e p2eVar, jxd jxdVar, jxd jxdVar2) {
        synchronized (p2eVar) {
            if (p2eVar.b != jxdVar) {
                return false;
            }
            p2eVar.b = jxdVar2;
            return true;
        }
    }

    @Override // dff
    public final boolean f(xxd xxdVar, Object obj, Object obj2) {
        synchronized (xxdVar) {
            if (xxdVar.a != obj) {
                return false;
            }
            xxdVar.a = obj2;
            return true;
        }
    }

    @Override // dff
    public final boolean g(xxd xxdVar, rxd rxdVar, rxd rxdVar2) {
        synchronized (xxdVar) {
            if (xxdVar.c != rxdVar) {
                return false;
            }
            xxdVar.c = rxdVar2;
            return true;
        }
    }
}
