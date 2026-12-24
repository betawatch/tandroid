// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class qnf {
    public ruf a(xuf xufVar) {
        ruf rufVar;
        ruf rufVar2 = ruf.d;
        synchronized (xufVar) {
            rufVar = xufVar.b;
            if (rufVar != rufVar2) {
                xufVar.b = rufVar2;
            }
        }
        return rufVar;
    }

    public vuf b(xuf xufVar) {
        vuf vufVar;
        vuf vufVar2 = vuf.c;
        synchronized (xufVar) {
            vufVar = xufVar.c;
            if (vufVar != vufVar2) {
                xufVar.c = vufVar2;
            }
        }
        return vufVar;
    }

    public void c(vuf vufVar, vuf vufVar2) {
        vufVar.b = vufVar2;
    }

    public void d(vuf vufVar, Thread thread) {
        vufVar.a = thread;
    }

    public boolean e(xuf xufVar, ruf rufVar, ruf rufVar2) {
        synchronized (xufVar) {
            if (xufVar.b != rufVar) {
                return false;
            }
            xufVar.b = rufVar2;
            return true;
        }
    }

    public boolean f(xuf xufVar, Object obj, Object obj2) {
        synchronized (xufVar) {
            if (xufVar.a != obj) {
                return false;
            }
            xufVar.a = obj2;
            return true;
        }
    }

    public boolean g(xuf xufVar, vuf vufVar, vuf vufVar2) {
        synchronized (xufVar) {
            if (xufVar.c != vufVar) {
                return false;
            }
            xufVar.c = vufVar2;
            return true;
        }
    }
}
