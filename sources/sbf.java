// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class sbf {
    public void a(haf hafVar, haf hafVar2) {
        hafVar.b = hafVar2;
    }

    public void b(haf hafVar, Thread thread) {
        hafVar.a = thread;
    }

    public boolean c(hff hffVar, pme pmeVar, pme pmeVar2) {
        synchronized (hffVar) {
            if (hffVar.b != pmeVar) {
                return false;
            }
            hffVar.b = pmeVar2;
            return true;
        }
    }

    public boolean d(hff hffVar, Object obj, Object obj2) {
        synchronized (hffVar) {
            if (hffVar.a != obj) {
                return false;
            }
            hffVar.a = obj2;
            return true;
        }
    }

    public boolean e(hff hffVar, haf hafVar, haf hafVar2) {
        synchronized (hffVar) {
            if (hffVar.c != hafVar) {
                return false;
            }
            hffVar.c = hafVar2;
            return true;
        }
    }
}
