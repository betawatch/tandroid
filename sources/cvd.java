// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class cvd extends lcf {
    @Override // lcf
    public final wud a(c0e c0eVar) {
        wud wudVar;
        wud wudVar2 = wud.d;
        synchronized (c0eVar) {
            wudVar = c0eVar.b;
            if (wudVar != wudVar2) {
                c0eVar.b = wudVar2;
            }
        }
        return wudVar;
    }

    @Override // lcf
    public final evd b(c0e c0eVar) {
        evd evdVar;
        evd evdVar2 = evd.c;
        synchronized (c0eVar) {
            evdVar = c0eVar.c;
            if (evdVar != evdVar2) {
                c0eVar.c = evdVar2;
            }
        }
        return evdVar;
    }

    @Override // lcf
    public final void c(evd evdVar, evd evdVar2) {
        evdVar.b = evdVar2;
    }

    @Override // lcf
    public final void d(evd evdVar, Thread thread) {
        evdVar.a = thread;
    }

    @Override // lcf
    public final boolean e(c0e c0eVar, wud wudVar, wud wudVar2) {
        synchronized (c0eVar) {
            if (c0eVar.b != wudVar) {
                return false;
            }
            c0eVar.b = wudVar2;
            return true;
        }
    }

    @Override // lcf
    public final boolean f(kvd kvdVar, Object obj, Object obj2) {
        synchronized (kvdVar) {
            if (kvdVar.a != obj) {
                return false;
            }
            kvdVar.a = obj2;
            return true;
        }
    }

    @Override // lcf
    public final boolean g(kvd kvdVar, evd evdVar, evd evdVar2) {
        synchronized (kvdVar) {
            if (kvdVar.c != evdVar) {
                return false;
            }
            kvdVar.c = evdVar2;
            return true;
        }
    }
}
