// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class ihf {
    public void a(sff sffVar, sff sffVar2) {
        sffVar.b = sffVar2;
    }

    public void b(sff sffVar, Thread thread) {
        sffVar.a = thread;
    }

    public boolean c(skf skfVar, ase aseVar, ase aseVar2) {
        synchronized (skfVar) {
            if (skfVar.b != aseVar) {
                return false;
            }
            skfVar.b = aseVar2;
            return true;
        }
    }

    public boolean d(skf skfVar, Object obj, Object obj2) {
        synchronized (skfVar) {
            if (skfVar.a != obj) {
                return false;
            }
            skfVar.a = obj2;
            return true;
        }
    }

    public boolean e(skf skfVar, sff sffVar, sff sffVar2) {
        synchronized (skfVar) {
            if (skfVar.c != sffVar) {
                return false;
            }
            skfVar.c = sffVar2;
            return true;
        }
    }
}
