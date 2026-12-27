// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rvf extends qdh {
    @Override // qdh
    public final lvf a(p0g p0gVar) {
        lvf lvfVar;
        lvf lvfVar2 = lvf.d;
        synchronized (p0gVar) {
            lvfVar = p0gVar.b;
            if (lvfVar != lvfVar2) {
                p0gVar.b = lvfVar2;
            }
        }
        return lvfVar;
    }

    @Override // qdh
    public final tvf b(p0g p0gVar) {
        tvf tvfVar;
        tvf tvfVar2 = tvf.c;
        synchronized (p0gVar) {
            tvfVar = p0gVar.c;
            if (tvfVar != tvfVar2) {
                p0gVar.c = tvfVar2;
            }
        }
        return tvfVar;
    }

    @Override // qdh
    public final void c(tvf tvfVar, tvf tvfVar2) {
        tvfVar.b = tvfVar2;
    }

    @Override // qdh
    public final void d(tvf tvfVar, Thread thread) {
        tvfVar.a = thread;
    }

    @Override // qdh
    public final boolean e(p0g p0gVar, lvf lvfVar, lvf lvfVar2) {
        synchronized (p0gVar) {
            if (p0gVar.b != lvfVar) {
                return false;
            }
            p0gVar.b = lvfVar2;
            return true;
        }
    }

    @Override // qdh
    public final boolean f(zvf zvfVar, Object obj, Object obj2) {
        synchronized (zvfVar) {
            if (zvfVar.a != obj) {
                return false;
            }
            zvfVar.a = obj2;
            return true;
        }
    }

    @Override // qdh
    public final boolean g(zvf zvfVar, tvf tvfVar, tvf tvfVar2) {
        synchronized (zvfVar) {
            if (zvfVar.c != tvfVar) {
                return false;
            }
            zvfVar.c = tvfVar2;
            return true;
        }
    }
}
