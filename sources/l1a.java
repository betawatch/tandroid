// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class l1a extends c2 implements yz2 {
    public final bz2 e;

    public l1a(bz2 bz2Var, oz2 oz2Var) {
        super(oz2Var, true);
        this.e = bz2Var;
    }

    @Override // f06
    public final boolean A() {
        return true;
    }

    @Override // f06
    public void f(Object obj) {
        nfc.c(lye.a(this.e), g7e.a(obj));
    }

    @Override // f06
    public void g(Object obj) {
        this.e.resumeWith(g7e.a(obj));
    }

    @Override // yz2
    public final yz2 getCallerFrame() {
        bz2 bz2Var = this.e;
        if (bz2Var instanceof yz2) {
            return (yz2) bz2Var;
        }
        return null;
    }
}
