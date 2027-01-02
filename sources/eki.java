// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class eki {
    public void a(adi adiVar, adi adiVar2) {
        adiVar.b = adiVar2;
    }

    public void b(adi adiVar, Thread thread) {
        adiVar.a = thread;
    }

    public boolean c(aii aiiVar, iph iphVar, iph iphVar2) {
        synchronized (aiiVar) {
            if (aiiVar.b != iphVar) {
                return false;
            }
            aiiVar.b = iphVar2;
            return true;
        }
    }

    public boolean d(aii aiiVar, Object obj, Object obj2) {
        synchronized (aiiVar) {
            if (aiiVar.a != obj) {
                return false;
            }
            aiiVar.a = obj2;
            return true;
        }
    }

    public boolean e(aii aiiVar, adi adiVar, adi adiVar2) {
        synchronized (aiiVar) {
            if (aiiVar.c != adiVar) {
                return false;
            }
            aiiVar.c = adiVar2;
            return true;
        }
    }
}
