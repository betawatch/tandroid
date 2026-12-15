// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class jkf {
    public frf a(lrf lrfVar) {
        frf frfVar;
        frf frfVar2 = frf.d;
        synchronized (lrfVar) {
            frfVar = lrfVar.b;
            if (frfVar != frfVar2) {
                lrfVar.b = frfVar2;
            }
        }
        return frfVar;
    }

    public jrf b(lrf lrfVar) {
        jrf jrfVar;
        jrf jrfVar2 = jrf.c;
        synchronized (lrfVar) {
            jrfVar = lrfVar.c;
            if (jrfVar != jrfVar2) {
                lrfVar.c = jrfVar2;
            }
        }
        return jrfVar;
    }

    public void c(jrf jrfVar, jrf jrfVar2) {
        jrfVar.b = jrfVar2;
    }

    public void d(jrf jrfVar, Thread thread) {
        jrfVar.a = thread;
    }

    public boolean e(lrf lrfVar, frf frfVar, frf frfVar2) {
        synchronized (lrfVar) {
            if (lrfVar.b != frfVar) {
                return false;
            }
            lrfVar.b = frfVar2;
            return true;
        }
    }

    public boolean f(lrf lrfVar, Object obj, Object obj2) {
        synchronized (lrfVar) {
            if (lrfVar.a != obj) {
                return false;
            }
            lrfVar.a = obj2;
            return true;
        }
    }

    public boolean g(lrf lrfVar, jrf jrfVar, jrf jrfVar2) {
        synchronized (lrfVar) {
            if (lrfVar.c != jrfVar) {
                return false;
            }
            lrfVar.c = jrfVar2;
            return true;
        }
    }
}
