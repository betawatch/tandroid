// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class q4i {
    public void a(z1i z1iVar, z1i z1iVar2) {
        z1iVar.b = z1iVar2;
    }

    public void b(z1i z1iVar, Thread thread) {
        z1iVar.a = thread;
    }

    public boolean c(a7i a7iVar, heh hehVar, heh hehVar2) {
        synchronized (a7iVar) {
            if (a7iVar.b != hehVar) {
                return false;
            }
            a7iVar.b = hehVar2;
            return true;
        }
    }

    public boolean d(a7i a7iVar, Object obj, Object obj2) {
        synchronized (a7iVar) {
            if (a7iVar.a != obj) {
                return false;
            }
            a7iVar.a = obj2;
            return true;
        }
    }

    public boolean e(a7i a7iVar, z1i z1iVar, z1i z1iVar2) {
        synchronized (a7iVar) {
            if (a7iVar.c != z1iVar) {
                return false;
            }
            a7iVar.c = z1iVar2;
            return true;
        }
    }
}
