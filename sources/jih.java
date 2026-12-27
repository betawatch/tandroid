// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class jih {
    public hnh a(nnh nnhVar) {
        hnh hnhVar;
        hnh hnhVar2 = hnh.d;
        synchronized (nnhVar) {
            hnhVar = nnhVar.b;
            if (hnhVar != hnhVar2) {
                nnhVar.b = hnhVar2;
            }
        }
        return hnhVar;
    }

    public lnh b(nnh nnhVar) {
        lnh lnhVar;
        lnh lnhVar2 = lnh.c;
        synchronized (nnhVar) {
            lnhVar = nnhVar.c;
            if (lnhVar != lnhVar2) {
                nnhVar.c = lnhVar2;
            }
        }
        return lnhVar;
    }

    public void c(lnh lnhVar, lnh lnhVar2) {
        lnhVar.b = lnhVar2;
    }

    public void d(lnh lnhVar, Thread thread) {
        lnhVar.a = thread;
    }

    public boolean e(nnh nnhVar, hnh hnhVar, hnh hnhVar2) {
        synchronized (nnhVar) {
            if (nnhVar.b != hnhVar) {
                return false;
            }
            nnhVar.b = hnhVar2;
            return true;
        }
    }

    public boolean f(nnh nnhVar, Object obj, Object obj2) {
        synchronized (nnhVar) {
            if (nnhVar.a != obj) {
                return false;
            }
            nnhVar.a = obj2;
            return true;
        }
    }

    public boolean g(nnh nnhVar, lnh lnhVar, lnh lnhVar2) {
        synchronized (nnhVar) {
            if (nnhVar.c != lnhVar) {
                return false;
            }
            nnhVar.c = lnhVar2;
            return true;
        }
    }
}
