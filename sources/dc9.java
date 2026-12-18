// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dc9 implements rb7 {
    public final gb3 a;
    public final td8 b;
    public final re3 c;
    public final ewe d;
    public final int e;

    public dc9(gb3 gb3Var, uf3 uf3Var) {
        td8 td8Var = new td8(uf3Var, (byte) 23);
        re3 re3Var = new re3((byte) 2);
        ewe eweVar = new ewe();
        this.a = gb3Var;
        this.b = td8Var;
        this.c = re3Var;
        this.d = eweVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // rb7
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final ec9 d(g57 g57Var) {
        g57Var.b.getClass();
        return new ec9(g57Var, this.a, this.b, this.c.s(g57Var), this.d, this.e, null);
    }

    @Override // rb7
    public final rb7 a() {
        return this;
    }

    @Override // rb7
    public final rb7 c() {
        return this;
    }

    @Override // rb7
    public final rb7 b(jsf jsfVar) {
        return this;
    }
}
