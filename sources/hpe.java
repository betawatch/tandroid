// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hpe implements rqe {
    public final j7e a;
    public final rld b;

    public hpe(rld rldVar, j7e j7eVar) {
        asd asdVar = sde.a;
        this.b = rldVar;
        this.a = j7eVar;
    }

    @Override // rqe
    public final void a(Object obj, byte[] bArr, int i, int i2, hs6 hs6Var) {
        the theVar = (the) obj;
        if (theVar.zzc == yte.f) {
            theVar.zzc = yte.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // rqe
    public final boolean b(the theVar, the theVar2) {
        return theVar.zzc.equals(theVar2.zzc);
    }

    @Override // rqe
    public final int c(the theVar) {
        return theVar.zzc.hashCode();
    }

    @Override // rqe
    public final boolean d(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // rqe
    public final int e(the theVar) {
        yte yteVar = theVar.zzc;
        int i = yteVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < yteVar.a; i3++) {
            int i4 = yteVar.b[i3] >>> 3;
            qae qaeVar = (qae) yteVar.c[i3];
            int b = tbe.b(8) << 1;
            int b2 = tbe.b(i4) + tbe.b(16);
            int b3 = tbe.b(24);
            int j = qaeVar.j();
            i2 += b + b2 + j4c.g(j, j, b3);
        }
        yteVar.d = i2;
        return i2;
    }

    @Override // rqe
    public final void f(Object obj, r89 r89Var) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // rqe
    public final the zze() {
        j7e j7eVar = this.a;
        if (j7eVar instanceof the) {
            return (the) ((the) j7eVar).d(4);
        }
        vfe vfeVar = (vfe) ((the) j7eVar).d(5);
        boolean m = vfeVar.b.m();
        the theVar = vfeVar.b;
        if (!m) {
            return theVar;
        }
        theVar.getClass();
        zpe.c.a(theVar.getClass()).zzf(theVar);
        theVar.j();
        return vfeVar.b;
    }

    @Override // rqe
    public final void zzf(Object obj) {
        this.b.getClass();
        yte yteVar = ((the) obj).zzc;
        if (yteVar.e) {
            yteVar.e = false;
        }
        asd asdVar = sde.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // rqe
    public final void zzg(Object obj, Object obj2) {
        fre.o(obj, obj2);
    }
}
