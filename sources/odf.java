// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class odf {
    public ukf a(alf alfVar) {
        ukf ukfVar;
        ukf ukfVar2 = ukf.d;
        synchronized (alfVar) {
            ukfVar = alfVar.b;
            if (ukfVar != ukfVar2) {
                alfVar.b = ukfVar2;
            }
        }
        return ukfVar;
    }

    public ykf b(alf alfVar) {
        ykf ykfVar;
        ykf ykfVar2 = ykf.c;
        synchronized (alfVar) {
            ykfVar = alfVar.c;
            if (ykfVar != ykfVar2) {
                alfVar.c = ykfVar2;
            }
        }
        return ykfVar;
    }

    public void c(ykf ykfVar, ykf ykfVar2) {
        ykfVar.b = ykfVar2;
    }

    public void d(ykf ykfVar, Thread thread) {
        ykfVar.a = thread;
    }

    public boolean e(alf alfVar, ukf ukfVar, ukf ukfVar2) {
        synchronized (alfVar) {
            if (alfVar.b != ukfVar) {
                return false;
            }
            alfVar.b = ukfVar2;
            return true;
        }
    }

    public boolean f(alf alfVar, Object obj, Object obj2) {
        synchronized (alfVar) {
            if (alfVar.a != obj) {
                return false;
            }
            alfVar.a = obj2;
            return true;
        }
    }

    public boolean g(alf alfVar, ykf ykfVar, ykf ykfVar2) {
        synchronized (alfVar) {
            if (alfVar.c != ykfVar) {
                return false;
            }
            alfVar.c = ykfVar2;
            return true;
        }
    }
}
