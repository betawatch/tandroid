// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class umh implements doh {
    public final x4h a;
    public final ltf b;

    public umh(ltf ltfVar, x4h x4hVar) {
        ulf ulfVar = gbh.a;
        this.b = ltfVar;
        this.a = x4hVar;
    }

    @Override // doh
    public final void a(Object obj, byte[] bArr, int i, int i2, pn6 pn6Var) {
        hfh hfhVar = (hfh) obj;
        if (hfhVar.zzc == krh.f) {
            hfhVar.zzc = krh.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // doh
    public final boolean b(hfh hfhVar, hfh hfhVar2) {
        return hfhVar.zzc.equals(hfhVar2.zzc);
    }

    @Override // doh
    public final int c(hfh hfhVar) {
        return hfhVar.zzc.hashCode();
    }

    @Override // doh
    public final boolean d(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // doh
    public final int e(hfh hfhVar) {
        krh krhVar = hfhVar.zzc;
        int i = krhVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < krhVar.a; i3++) {
            int i4 = krhVar.b[i3] >>> 3;
            e8h e8hVar = (e8h) krhVar.c[i3];
            int b = h9h.b(8) << 1;
            int b2 = h9h.b(i4) + h9h.b(16);
            int b3 = h9h.b(24);
            int h = e8hVar.h();
            i2 += b + b2 + zlg.d(h, h, b3);
        }
        krhVar.d = i2;
        return i2;
    }

    @Override // doh
    public final void f(Object obj, pqf pqfVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // doh
    public final hfh zze() {
        x4h x4hVar = this.a;
        if (x4hVar instanceof hfh) {
            return (hfh) ((hfh) x4hVar).d(4);
        }
        jdh jdhVar = (jdh) ((hfh) x4hVar).d(5);
        boolean m = jdhVar.b.m();
        hfh hfhVar = jdhVar.b;
        if (!m) {
            return hfhVar;
        }
        hfhVar.getClass();
        mnh.c.a(hfhVar.getClass()).zzf(hfhVar);
        hfhVar.j();
        return jdhVar.b;
    }

    @Override // doh
    public final void zzf(Object obj) {
        this.b.getClass();
        krh krhVar = ((hfh) obj).zzc;
        if (krhVar.e) {
            krhVar.e = false;
        }
        ulf ulfVar = gbh.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // doh
    public final void zzg(Object obj, Object obj2) {
        roh.o(obj, obj2);
    }
}
