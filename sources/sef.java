// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class sef {
    public wlf a(cmf cmfVar) {
        wlf wlfVar;
        wlf wlfVar2 = wlf.d;
        synchronized (cmfVar) {
            wlfVar = cmfVar.b;
            if (wlfVar != wlfVar2) {
                cmfVar.b = wlfVar2;
            }
        }
        return wlfVar;
    }

    public amf b(cmf cmfVar) {
        amf amfVar;
        amf amfVar2 = amf.c;
        synchronized (cmfVar) {
            amfVar = cmfVar.c;
            if (amfVar != amfVar2) {
                cmfVar.c = amfVar2;
            }
        }
        return amfVar;
    }

    public void c(amf amfVar, amf amfVar2) {
        amfVar.b = amfVar2;
    }

    public void d(amf amfVar, Thread thread) {
        amfVar.a = thread;
    }

    public boolean e(cmf cmfVar, wlf wlfVar, wlf wlfVar2) {
        synchronized (cmfVar) {
            if (cmfVar.b != wlfVar) {
                return false;
            }
            cmfVar.b = wlfVar2;
            return true;
        }
    }

    public boolean f(cmf cmfVar, Object obj, Object obj2) {
        synchronized (cmfVar) {
            if (cmfVar.a != obj) {
                return false;
            }
            cmfVar.a = obj2;
            return true;
        }
    }

    public boolean g(cmf cmfVar, amf amfVar, amf amfVar2) {
        synchronized (cmfVar) {
            if (cmfVar.c != amfVar) {
                return false;
            }
            cmfVar.c = amfVar2;
            return true;
        }
    }
}
