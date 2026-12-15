// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class kzd extends ygf {
    @Override // ygf
    public final ezd a(k4e k4eVar) {
        ezd ezdVar;
        ezd ezdVar2 = ezd.d;
        synchronized (k4eVar) {
            ezdVar = k4eVar.b;
            if (ezdVar != ezdVar2) {
                k4eVar.b = ezdVar2;
            }
        }
        return ezdVar;
    }

    @Override // ygf
    public final mzd b(k4e k4eVar) {
        mzd mzdVar;
        mzd mzdVar2 = mzd.c;
        synchronized (k4eVar) {
            mzdVar = k4eVar.c;
            if (mzdVar != mzdVar2) {
                k4eVar.c = mzdVar2;
            }
        }
        return mzdVar;
    }

    @Override // ygf
    public final void c(mzd mzdVar, mzd mzdVar2) {
        mzdVar.b = mzdVar2;
    }

    @Override // ygf
    public final void d(mzd mzdVar, Thread thread) {
        mzdVar.a = thread;
    }

    @Override // ygf
    public final boolean e(k4e k4eVar, ezd ezdVar, ezd ezdVar2) {
        synchronized (k4eVar) {
            if (k4eVar.b != ezdVar) {
                return false;
            }
            k4eVar.b = ezdVar2;
            return true;
        }
    }

    @Override // ygf
    public final boolean f(szd szdVar, Object obj, Object obj2) {
        synchronized (szdVar) {
            if (szdVar.a != obj) {
                return false;
            }
            szdVar.a = obj2;
            return true;
        }
    }

    @Override // ygf
    public final boolean g(szd szdVar, mzd mzdVar, mzd mzdVar2) {
        synchronized (szdVar) {
            if (szdVar.c != mzdVar) {
                return false;
            }
            szdVar.c = mzdVar2;
            return true;
        }
    }
}
