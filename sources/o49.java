// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class o49 implements m57 {
    public final o93 a;
    public final p68 b;
    public final j37 c;
    public final egf d;
    public final int e;

    public o49(o93 o93Var, nd3 nd3Var) {
        p68 p68Var = new p68(nd3Var, (byte) 22);
        j37 j37Var = new j37();
        egf egfVar = new egf((byte) 17);
        this.a = o93Var;
        this.b = p68Var;
        this.c = j37Var;
        this.d = egfVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // m57
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final p49 d(yy6 yy6Var) {
        yy6Var.b.getClass();
        return new p49(yy6Var, this.a, this.b, this.c.J(yy6Var), this.d, this.e, null);
    }

    @Override // m57
    public final m57 a() {
        return this;
    }

    @Override // m57
    public final m57 b() {
        return this;
    }

    @Override // m57
    public final m57 c(zrf zrfVar) {
        return this;
    }
}
