// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class rcf {
    public void a(gbf gbfVar, gbf gbfVar2) {
        gbfVar.b = gbfVar2;
    }

    public void b(gbf gbfVar, Thread thread) {
        gbfVar.a = thread;
    }

    public boolean c(ggf ggfVar, nne nneVar, nne nneVar2) {
        synchronized (ggfVar) {
            if (ggfVar.b != nneVar) {
                return false;
            }
            ggfVar.b = nneVar2;
            return true;
        }
    }

    public boolean d(ggf ggfVar, Object obj, Object obj2) {
        synchronized (ggfVar) {
            if (ggfVar.a != obj) {
                return false;
            }
            ggfVar.a = obj2;
            return true;
        }
    }

    public boolean e(ggf ggfVar, gbf gbfVar, gbf gbfVar2) {
        synchronized (ggfVar) {
            if (ggfVar.c != gbfVar) {
                return false;
            }
            ggfVar.c = gbfVar2;
            return true;
        }
    }
}
