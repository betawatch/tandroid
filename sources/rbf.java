// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class rbf {
    public void a(gaf gafVar, gaf gafVar2) {
        gafVar.b = gafVar2;
    }

    public void b(gaf gafVar, Thread thread) {
        gafVar.a = thread;
    }

    public boolean c(gff gffVar, ome omeVar, ome omeVar2) {
        synchronized (gffVar) {
            if (gffVar.b != omeVar) {
                return false;
            }
            gffVar.b = omeVar2;
            return true;
        }
    }

    public boolean d(gff gffVar, Object obj, Object obj2) {
        synchronized (gffVar) {
            if (gffVar.a != obj) {
                return false;
            }
            gffVar.a = obj2;
            return true;
        }
    }

    public boolean e(gff gffVar, gaf gafVar, gaf gafVar2) {
        synchronized (gffVar) {
            if (gffVar.c != gafVar) {
                return false;
            }
            gffVar.c = gafVar2;
            return true;
        }
    }
}
