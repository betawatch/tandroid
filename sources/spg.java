// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class spg extends a8i {
    @Override // a8i
    public final mpg a(rug rugVar) {
        mpg mpgVar;
        mpg mpgVar2 = mpg.d;
        synchronized (rugVar) {
            mpgVar = rugVar.b;
            if (mpgVar != mpgVar2) {
                rugVar.b = mpgVar2;
            }
        }
        return mpgVar;
    }

    @Override // a8i
    public final upg b(rug rugVar) {
        upg upgVar;
        upg upgVar2 = upg.c;
        synchronized (rugVar) {
            upgVar = rugVar.c;
            if (upgVar != upgVar2) {
                rugVar.c = upgVar2;
            }
        }
        return upgVar;
    }

    @Override // a8i
    public final void c(upg upgVar, upg upgVar2) {
        upgVar.b = upgVar2;
    }

    @Override // a8i
    public final void d(upg upgVar, Thread thread) {
        upgVar.a = thread;
    }

    @Override // a8i
    public final boolean e(rug rugVar, mpg mpgVar, mpg mpgVar2) {
        synchronized (rugVar) {
            if (rugVar.b != mpgVar) {
                return false;
            }
            rugVar.b = mpgVar2;
            return true;
        }
    }

    @Override // a8i
    public final boolean f(aqg aqgVar, Object obj, Object obj2) {
        synchronized (aqgVar) {
            if (aqgVar.a != obj) {
                return false;
            }
            aqgVar.a = obj2;
            return true;
        }
    }

    @Override // a8i
    public final boolean g(aqg aqgVar, upg upgVar, upg upgVar2) {
        synchronized (aqgVar) {
            if (aqgVar.c != upgVar) {
                return false;
            }
            aqgVar.c = upgVar2;
            return true;
        }
    }
}
