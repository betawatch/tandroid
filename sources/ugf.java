// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class ugf {
    public void a(eff effVar, eff effVar2) {
        effVar.b = effVar2;
    }

    public void b(eff effVar, Thread thread) {
        effVar.a = thread;
    }

    public boolean c(ekf ekfVar, mre mreVar, mre mreVar2) {
        synchronized (ekfVar) {
            if (ekfVar.b != mreVar) {
                return false;
            }
            ekfVar.b = mreVar2;
            return true;
        }
    }

    public boolean d(ekf ekfVar, Object obj, Object obj2) {
        synchronized (ekfVar) {
            if (ekfVar.a != obj) {
                return false;
            }
            ekfVar.a = obj2;
            return true;
        }
    }

    public boolean e(ekf ekfVar, eff effVar, eff effVar2) {
        synchronized (ekfVar) {
            if (ekfVar.c != effVar) {
                return false;
            }
            ekfVar.c = effVar2;
            return true;
        }
    }
}
