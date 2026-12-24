// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class pkf {
    public void a(bjf bjfVar, bjf bjfVar2) {
        bjfVar.b = bjfVar2;
    }

    public void b(bjf bjfVar, Thread thread) {
        bjfVar.a = thread;
    }

    public boolean c(bof bofVar, ive iveVar, ive iveVar2) {
        synchronized (bofVar) {
            if (bofVar.b != iveVar) {
                return false;
            }
            bofVar.b = iveVar2;
            return true;
        }
    }

    public boolean d(bof bofVar, Object obj, Object obj2) {
        synchronized (bofVar) {
            if (bofVar.a != obj) {
                return false;
            }
            bofVar.a = obj2;
            return true;
        }
    }

    public boolean e(bof bofVar, bjf bjfVar, bjf bjfVar2) {
        synchronized (bofVar) {
            if (bofVar.c != bjfVar) {
                return false;
            }
            bofVar.c = bjfVar2;
            return true;
        }
    }
}
