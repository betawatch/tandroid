// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class m69 implements g77 {
    public final g93 a;
    public final c18 b;
    public final cl2 c;
    public final d8i d;
    public final int e;

    public m69(g93 g93Var, ud3 ud3Var) {
        c18 c18Var = new c18(ud3Var, (byte) 29);
        cl2 cl2Var = new cl2((byte) 6);
        d8i d8iVar = new d8i((byte) 18);
        this.a = g93Var;
        this.b = c18Var;
        this.c = cl2Var;
        this.d = d8iVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // g77
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final n69 d(u07 u07Var) {
        u07Var.b.getClass();
        return new n69(u07Var, this.a, this.b, this.c.s(u07Var), this.d, this.e, null);
    }

    @Override // g77
    public final g77 a() {
        return this;
    }

    @Override // g77
    public final g77 b() {
        return this;
    }

    @Override // g77
    public final g77 c(yji yjiVar) {
        return this;
    }
}
