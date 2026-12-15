// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class f59 implements v57 {
    public final aa3 a;
    public final u78 b;
    public final s37 c;
    public final ohf d;
    public final int e;

    public f59(aa3 aa3Var, zd3 zd3Var) {
        u78 u78Var = new u78(zd3Var, (byte) 21);
        s37 s37Var = new s37();
        ohf ohfVar = new ohf((byte) 17);
        this.a = aa3Var;
        this.b = u78Var;
        this.c = s37Var;
        this.d = ohfVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // v57
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final g59 d(hz6 hz6Var) {
        hz6Var.b.getClass();
        return new g59(hz6Var, this.a, this.b, this.c.G(hz6Var), this.d, this.e, null);
    }

    @Override // v57
    public final v57 a() {
        return this;
    }

    @Override // v57
    public final v57 b() {
        return this;
    }

    @Override // v57
    public final v57 c(ktf ktfVar) {
        return this;
    }
}
