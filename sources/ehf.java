// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class ehf {
    public void a(off offVar, off offVar2) {
        offVar.b = offVar2;
    }

    public void b(off offVar, Thread thread) {
        offVar.a = thread;
    }

    public boolean c(okf okfVar, wre wreVar, wre wreVar2) {
        synchronized (okfVar) {
            if (okfVar.b != wreVar) {
                return false;
            }
            okfVar.b = wreVar2;
            return true;
        }
    }

    public boolean d(okf okfVar, Object obj, Object obj2) {
        synchronized (okfVar) {
            if (okfVar.a != obj) {
                return false;
            }
            okfVar.a = obj2;
            return true;
        }
    }

    public boolean e(okf okfVar, off offVar, off offVar2) {
        synchronized (okfVar) {
            if (okfVar.c != offVar) {
                return false;
            }
            okfVar.c = offVar2;
            return true;
        }
    }
}
