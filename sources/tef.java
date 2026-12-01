// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class tef {
    public xlf a(dmf dmfVar) {
        xlf xlfVar;
        xlf xlfVar2 = xlf.d;
        synchronized (dmfVar) {
            xlfVar = dmfVar.b;
            if (xlfVar != xlfVar2) {
                dmfVar.b = xlfVar2;
            }
        }
        return xlfVar;
    }

    public bmf b(dmf dmfVar) {
        bmf bmfVar;
        bmf bmfVar2 = bmf.c;
        synchronized (dmfVar) {
            bmfVar = dmfVar.c;
            if (bmfVar != bmfVar2) {
                dmfVar.c = bmfVar2;
            }
        }
        return bmfVar;
    }

    public void c(bmf bmfVar, bmf bmfVar2) {
        bmfVar.b = bmfVar2;
    }

    public void d(bmf bmfVar, Thread thread) {
        bmfVar.a = thread;
    }

    public boolean e(dmf dmfVar, xlf xlfVar, xlf xlfVar2) {
        synchronized (dmfVar) {
            if (dmfVar.b != xlfVar) {
                return false;
            }
            dmfVar.b = xlfVar2;
            return true;
        }
    }

    public boolean f(dmf dmfVar, Object obj, Object obj2) {
        synchronized (dmfVar) {
            if (dmfVar.a != obj) {
                return false;
            }
            dmfVar.a = obj2;
            return true;
        }
    }

    public boolean g(dmf dmfVar, bmf bmfVar, bmf bmfVar2) {
        synchronized (dmfVar) {
            if (dmfVar.c != bmfVar) {
                return false;
            }
            dmfVar.c = bmfVar2;
            return true;
        }
    }
}
