// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class hch {
    public void a(cah cahVar, cah cahVar2) {
        cahVar.b = cahVar2;
    }

    public void b(cah cahVar, Thread thread) {
        cahVar.a = thread;
    }

    public boolean c(dfh dfhVar, lmg lmgVar, lmg lmgVar2) {
        synchronized (dfhVar) {
            if (dfhVar.b != lmgVar) {
                return false;
            }
            dfhVar.b = lmgVar2;
            return true;
        }
    }

    public boolean d(dfh dfhVar, Object obj, Object obj2) {
        synchronized (dfhVar) {
            if (dfhVar.a != obj) {
                return false;
            }
            dfhVar.a = obj2;
            return true;
        }
    }

    public boolean e(dfh dfhVar, cah cahVar, cah cahVar2) {
        synchronized (dfhVar) {
            if (dfhVar.c != cahVar) {
                return false;
            }
            dfhVar.c = cahVar2;
            return true;
        }
    }
}
