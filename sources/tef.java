// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
