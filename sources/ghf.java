// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class ghf {
    public void a(qff qffVar, qff qffVar2) {
        qffVar.b = qffVar2;
    }

    public void b(qff qffVar, Thread thread) {
        qffVar.a = thread;
    }

    public boolean c(qkf qkfVar, yre yreVar, yre yreVar2) {
        synchronized (qkfVar) {
            if (qkfVar.b != yreVar) {
                return false;
            }
            qkfVar.b = yreVar2;
            return true;
        }
    }

    public boolean d(qkf qkfVar, Object obj, Object obj2) {
        synchronized (qkfVar) {
            if (qkfVar.a != obj) {
                return false;
            }
            qkfVar.a = obj2;
            return true;
        }
    }

    public boolean e(qkf qkfVar, qff qffVar, qff qffVar2) {
        synchronized (qkfVar) {
            if (qkfVar.c != qffVar) {
                return false;
            }
            qkfVar.c = qffVar2;
            return true;
        }
    }
}
