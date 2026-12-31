// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qp6 extends dr4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public qp6(zye zyeVar, Object obj, Object obj2) {
        super(zyeVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // dr4, zye
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // dr4, zye
    public final wye f(int i, wye wyeVar, boolean z) {
        this.e.f(i, wyeVar, z);
        if (Objects.equals(wyeVar.b, this.g) && z) {
            wyeVar.b = h;
        }
        return wyeVar;
    }

    @Override // dr4, zye
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // dr4, zye
    public final yye m(int i, yye yyeVar, long j) {
        this.e.m(i, yyeVar, j);
        if (Objects.equals(yyeVar.a, this.f)) {
            yyeVar.a = yye.p;
        }
        return yyeVar;
    }
}
