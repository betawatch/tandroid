// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class h8i {
    public void a(s5i s5iVar, s5i s5iVar2) {
        s5iVar.b = s5iVar2;
    }

    public void b(s5i s5iVar, Thread thread) {
        s5iVar.a = thread;
    }

    public boolean c(tai taiVar, bih bihVar, bih bihVar2) {
        synchronized (taiVar) {
            if (taiVar.b != bihVar) {
                return false;
            }
            taiVar.b = bihVar2;
            return true;
        }
    }

    public boolean d(tai taiVar, Object obj, Object obj2) {
        synchronized (taiVar) {
            if (taiVar.a != obj) {
                return false;
            }
            taiVar.a = obj2;
            return true;
        }
    }

    public boolean e(tai taiVar, s5i s5iVar, s5i s5iVar2) {
        synchronized (taiVar) {
            if (taiVar.c != s5iVar) {
                return false;
            }
            taiVar.c = s5iVar2;
            return true;
        }
    }
}
