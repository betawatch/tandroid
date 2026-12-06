// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class pef {
    public void a(bdf bdfVar, bdf bdfVar2) {
        bdfVar.b = bdfVar2;
    }

    public void b(bdf bdfVar, Thread thread) {
        bdfVar.a = thread;
    }

    public boolean c(bif bifVar, ipe ipeVar, ipe ipeVar2) {
        synchronized (bifVar) {
            if (bifVar.b != ipeVar) {
                return false;
            }
            bifVar.b = ipeVar2;
            return true;
        }
    }

    public boolean d(bif bifVar, Object obj, Object obj2) {
        synchronized (bifVar) {
            if (bifVar.a != obj) {
                return false;
            }
            bifVar.a = obj2;
            return true;
        }
    }

    public boolean e(bif bifVar, bdf bdfVar, bdf bdfVar2) {
        synchronized (bifVar) {
            if (bifVar.c != bdfVar) {
                return false;
            }
            bifVar.c = bdfVar2;
            return true;
        }
    }
}
