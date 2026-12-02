// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class scf {
    public void a(hbf hbfVar, hbf hbfVar2) {
        hbfVar.b = hbfVar2;
    }

    public void b(hbf hbfVar, Thread thread) {
        hbfVar.a = thread;
    }

    public boolean c(hgf hgfVar, one oneVar, one oneVar2) {
        synchronized (hgfVar) {
            if (hgfVar.b != oneVar) {
                return false;
            }
            hgfVar.b = oneVar2;
            return true;
        }
    }

    public boolean d(hgf hgfVar, Object obj, Object obj2) {
        synchronized (hgfVar) {
            if (hgfVar.a != obj) {
                return false;
            }
            hgfVar.a = obj2;
            return true;
        }
    }

    public boolean e(hgf hgfVar, hbf hbfVar, hbf hbfVar2) {
        synchronized (hgfVar) {
            if (hgfVar.c != hbfVar) {
                return false;
            }
            hgfVar.c = hbfVar2;
            return true;
        }
    }
}
