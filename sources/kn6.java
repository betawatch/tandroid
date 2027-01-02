// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kn6 extends jp4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public kn6(dze dzeVar, Object obj, Object obj2) {
        super(dzeVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // jp4, dze
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // jp4, dze
    public final aze f(int i, aze azeVar, boolean z) {
        this.e.f(i, azeVar, z);
        if (Objects.equals(azeVar.b, this.g) && z) {
            azeVar.b = h;
        }
        return azeVar;
    }

    @Override // jp4, dze
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // jp4, dze
    public final cze m(int i, cze czeVar, long j) {
        this.e.m(i, czeVar, j);
        if (Objects.equals(czeVar.a, this.f)) {
            czeVar.a = cze.p;
        }
        return czeVar;
    }
}
