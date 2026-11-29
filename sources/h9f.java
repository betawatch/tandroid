// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class h9f {
    public void a(y7f y7fVar, y7f y7fVar2) {
        y7fVar.b = y7fVar2;
    }

    public void b(y7f y7fVar, Thread thread) {
        y7fVar.a = thread;
    }

    public boolean c(ycf ycfVar, gke gkeVar, gke gkeVar2) {
        synchronized (ycfVar) {
            if (ycfVar.b != gkeVar) {
                return false;
            }
            ycfVar.b = gkeVar2;
            return true;
        }
    }

    public boolean d(ycf ycfVar, Object obj, Object obj2) {
        synchronized (ycfVar) {
            if (ycfVar.a != obj) {
                return false;
            }
            ycfVar.a = obj2;
            return true;
        }
    }

    public boolean e(ycf ycfVar, y7f y7fVar, y7f y7fVar2) {
        synchronized (ycfVar) {
            if (ycfVar.c != y7fVar) {
                return false;
            }
            ycfVar.c = y7fVar2;
            return true;
        }
    }
}
