// default package

import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class up6 extends zr4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public up6(nzb nzbVar, Object obj, Object obj2) {
        super(nzbVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // zr4, nzb
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // zr4, nzb
    public final kzb f(int i, kzb kzbVar, boolean z) {
        this.e.f(i, kzbVar, z);
        if (Objects.equals(kzbVar.b, this.g) && z) {
            kzbVar.b = h;
        }
        return kzbVar;
    }

    @Override // zr4, nzb
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // zr4, nzb
    public final mzb m(int i, mzb mzbVar, long j) {
        this.e.m(i, mzbVar, j);
        if (Objects.equals(mzbVar.a, this.f)) {
            mzbVar.a = mzb.p;
        }
        return mzbVar;
    }
}
