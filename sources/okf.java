// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class okf {
    public void a(ajf ajfVar, ajf ajfVar2) {
        ajfVar.b = ajfVar2;
    }

    public void b(ajf ajfVar, Thread thread) {
        ajfVar.a = thread;
    }

    public boolean c(aof aofVar, ive iveVar, ive iveVar2) {
        synchronized (aofVar) {
            if (aofVar.b != iveVar) {
                return false;
            }
            aofVar.b = iveVar2;
            return true;
        }
    }

    public boolean d(aof aofVar, Object obj, Object obj2) {
        synchronized (aofVar) {
            if (aofVar.a != obj) {
                return false;
            }
            aofVar.a = obj2;
            return true;
        }
    }

    public boolean e(aof aofVar, ajf ajfVar, ajf ajfVar2) {
        synchronized (aofVar) {
            if (aofVar.c != ajfVar) {
                return false;
            }
            aofVar.c = ajfVar2;
            return true;
        }
    }
}
