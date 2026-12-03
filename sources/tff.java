// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class tff {
    public xmf a(dnf dnfVar) {
        xmf xmfVar;
        xmf xmfVar2 = xmf.d;
        synchronized (dnfVar) {
            xmfVar = dnfVar.b;
            if (xmfVar != xmfVar2) {
                dnfVar.b = xmfVar2;
            }
        }
        return xmfVar;
    }

    public bnf b(dnf dnfVar) {
        bnf bnfVar;
        bnf bnfVar2 = bnf.c;
        synchronized (dnfVar) {
            bnfVar = dnfVar.c;
            if (bnfVar != bnfVar2) {
                dnfVar.c = bnfVar2;
            }
        }
        return bnfVar;
    }

    public void c(bnf bnfVar, bnf bnfVar2) {
        bnfVar.b = bnfVar2;
    }

    public void d(bnf bnfVar, Thread thread) {
        bnfVar.a = thread;
    }

    public boolean e(dnf dnfVar, xmf xmfVar, xmf xmfVar2) {
        synchronized (dnfVar) {
            if (dnfVar.b != xmfVar) {
                return false;
            }
            dnfVar.b = xmfVar2;
            return true;
        }
    }

    public boolean f(dnf dnfVar, Object obj, Object obj2) {
        synchronized (dnfVar) {
            if (dnfVar.a != obj) {
                return false;
            }
            dnfVar.a = obj2;
            return true;
        }
    }

    public boolean g(dnf dnfVar, bnf bnfVar, bnf bnfVar2) {
        synchronized (dnfVar) {
            if (dnfVar.c != bnfVar) {
                return false;
            }
            dnfVar.c = bnfVar2;
            return true;
        }
    }
}
