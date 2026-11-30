// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class ubf {
    public cjf a(ijf ijfVar) {
        cjf cjfVar;
        cjf cjfVar2 = cjf.d;
        synchronized (ijfVar) {
            cjfVar = ijfVar.b;
            if (cjfVar != cjfVar2) {
                ijfVar.b = cjfVar2;
            }
        }
        return cjfVar;
    }

    public gjf b(ijf ijfVar) {
        gjf gjfVar;
        gjf gjfVar2 = gjf.c;
        synchronized (ijfVar) {
            gjfVar = ijfVar.c;
            if (gjfVar != gjfVar2) {
                ijfVar.c = gjfVar2;
            }
        }
        return gjfVar;
    }

    public void c(gjf gjfVar, gjf gjfVar2) {
        gjfVar.b = gjfVar2;
    }

    public void d(gjf gjfVar, Thread thread) {
        gjfVar.a = thread;
    }

    public boolean e(ijf ijfVar, cjf cjfVar, cjf cjfVar2) {
        synchronized (ijfVar) {
            if (ijfVar.b != cjfVar) {
                return false;
            }
            ijfVar.b = cjfVar2;
            return true;
        }
    }

    public boolean f(ijf ijfVar, Object obj, Object obj2) {
        synchronized (ijfVar) {
            if (ijfVar.a != obj) {
                return false;
            }
            ijfVar.a = obj2;
            return true;
        }
    }

    public boolean g(ijf ijfVar, gjf gjfVar, gjf gjfVar2) {
        synchronized (ijfVar) {
            if (ijfVar.c != gjfVar) {
                return false;
            }
            ijfVar.c = gjfVar2;
            return true;
        }
    }
}
