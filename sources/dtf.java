// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class dtf {
    public void a(crf crfVar, crf crfVar2) {
        crfVar.b = crfVar2;
    }

    public void b(crf crfVar, Thread thread) {
        crfVar.a = thread;
    }

    public boolean c(dwf dwfVar, l3f l3fVar, l3f l3fVar2) {
        synchronized (dwfVar) {
            if (dwfVar.b != l3fVar) {
                return false;
            }
            dwfVar.b = l3fVar2;
            return true;
        }
    }

    public boolean d(dwf dwfVar, Object obj, Object obj2) {
        synchronized (dwfVar) {
            if (dwfVar.a != obj) {
                return false;
            }
            dwfVar.a = obj2;
            return true;
        }
    }

    public boolean e(dwf dwfVar, crf crfVar, crf crfVar2) {
        synchronized (dwfVar) {
            if (dwfVar.c != crfVar) {
                return false;
            }
            dwfVar.c = crfVar2;
            return true;
        }
    }
}
