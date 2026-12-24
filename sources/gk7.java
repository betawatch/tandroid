// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gk7 implements jca {
    public final h45 a;
    public final bvc b;
    public final jf4 c;

    public gk7(bvc bvcVar, jf4 jf4Var, h45 h45Var) {
        this.b = bvcVar;
        jf4Var.getClass();
        this.c = jf4Var;
        this.a = h45Var;
    }

    @Override // jca
    public final h45 a() {
        h45 h45Var = this.a;
        return j19.B(h45Var) ? h45Var.i() : ((f45) h45Var.c(5)).b();
    }

    @Override // jca
    public final void b(Object obj, Object obj2) {
        mca.k(this.b, obj, obj2);
    }

    @Override // jca
    public final void c(Object obj) {
        this.b.getClass();
        avc avcVar = ((h45) obj).unknownFields;
        if (avcVar.e) {
            avcVar.e = false;
        }
        this.c.getClass();
        ax2.u(obj);
        throw null;
    }

    @Override // jca
    public final boolean d(Object obj) {
        this.c.getClass();
        ax2.u(obj);
        throw null;
    }

    @Override // jca
    public final boolean e(h45 h45Var, h45 h45Var2) {
        this.b.getClass();
        return h45Var.unknownFields.equals(h45Var2.unknownFields);
    }

    @Override // jca
    public final int f(h45 h45Var) {
        this.b.getClass();
        return h45Var.unknownFields.hashCode();
    }

    @Override // jca
    public final void g(Object obj, fxd fxdVar) {
        this.c.getClass();
        ax2.u(obj);
        throw null;
    }

    @Override // jca
    public final int h(h45 h45Var) {
        this.b.getClass();
        avc avcVar = h45Var.unknownFields;
        int i = avcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < avcVar.a; i3++) {
            int i4 = avcVar.b[i3] >>> 3;
            q81 q81Var = (q81) avcVar.c[i3];
            int h = op2.h(i4) + op2.g(2) + (op2.g(1) << 1);
            int g = op2.g(3);
            int size = q81Var.size();
            i2 += op2.h(size) + size + g + h;
        }
        avcVar.d = i2;
        return i2;
    }

    @Override // jca
    public final void i(Object obj, xh0 xh0Var, if4 if4Var) {
        this.b.getClass();
        bvc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
