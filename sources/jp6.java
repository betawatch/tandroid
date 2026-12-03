// default package

import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class jp6 extends qr4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public jp6(xxb xxbVar, Object obj, Object obj2) {
        super(xxbVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // qr4, xxb
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // qr4, xxb
    public final uxb f(int i, uxb uxbVar, boolean z) {
        this.e.f(i, uxbVar, z);
        if (Objects.equals(uxbVar.b, this.g) && z) {
            uxbVar.b = h;
        }
        return uxbVar;
    }

    @Override // qr4, xxb
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // qr4, xxb
    public final wxb m(int i, wxb wxbVar, long j) {
        this.e.m(i, wxbVar, j);
        if (Objects.equals(wxbVar.a, this.f)) {
            wxbVar.a = wxb.p;
        }
        return wxbVar;
    }
}
