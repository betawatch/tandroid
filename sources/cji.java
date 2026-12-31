// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class cji {
    public void a(gdi gdiVar, gdi gdiVar2) {
        gdiVar.b = gdiVar2;
    }

    public void b(gdi gdiVar, Thread thread) {
        gdiVar.a = thread;
    }

    public boolean c(gii giiVar, pph pphVar, pph pphVar2) {
        synchronized (giiVar) {
            if (giiVar.b != pphVar) {
                return false;
            }
            giiVar.b = pphVar2;
            return true;
        }
    }

    public boolean d(gii giiVar, Object obj, Object obj2) {
        synchronized (giiVar) {
            if (giiVar.a != obj) {
                return false;
            }
            giiVar.a = obj2;
            return true;
        }
    }

    public boolean e(gii giiVar, gdi gdiVar, gdi gdiVar2) {
        synchronized (giiVar) {
            if (giiVar.c != gdiVar) {
                return false;
            }
            giiVar.c = gdiVar2;
            return true;
        }
    }
}
