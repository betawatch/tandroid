// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
