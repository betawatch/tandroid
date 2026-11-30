// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class oaf {
    public void a(e9f e9fVar, e9f e9fVar2) {
        e9fVar.b = e9fVar2;
    }

    public void b(e9f e9fVar, Thread thread) {
        e9fVar.a = thread;
    }

    public boolean c(eef eefVar, mle mleVar, mle mleVar2) {
        synchronized (eefVar) {
            if (eefVar.b != mleVar) {
                return false;
            }
            eefVar.b = mleVar2;
            return true;
        }
    }

    public boolean d(eef eefVar, Object obj, Object obj2) {
        synchronized (eefVar) {
            if (eefVar.a != obj) {
                return false;
            }
            eefVar.a = obj2;
            return true;
        }
    }

    public boolean e(eef eefVar, e9f e9fVar, e9f e9fVar2) {
        synchronized (eefVar) {
            if (eefVar.c != e9fVar) {
                return false;
            }
            eefVar.c = e9fVar2;
            return true;
        }
    }
}
