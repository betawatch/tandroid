// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class luf {
    public void a(lsf lsfVar, lsf lsfVar2) {
        lsfVar.b = lsfVar2;
    }

    public void b(lsf lsfVar, Thread thread) {
        lsfVar.a = thread;
    }

    public boolean c(mxf mxfVar, u4f u4fVar, u4f u4fVar2) {
        synchronized (mxfVar) {
            if (mxfVar.b != u4fVar) {
                return false;
            }
            mxfVar.b = u4fVar2;
            return true;
        }
    }

    public boolean d(mxf mxfVar, Object obj, Object obj2) {
        synchronized (mxfVar) {
            if (mxfVar.a != obj) {
                return false;
            }
            mxfVar.a = obj2;
            return true;
        }
    }

    public boolean e(mxf mxfVar, lsf lsfVar, lsf lsfVar2) {
        synchronized (mxfVar) {
            if (mxfVar.c != lsfVar) {
                return false;
            }
            mxfVar.c = lsfVar2;
            return true;
        }
    }
}
