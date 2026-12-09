// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class g2a extends c2 implements d03 {
    public final gz2 e;

    public g2a(gz2 gz2Var, tz2 tz2Var) {
        super(tz2Var, true);
        this.e = gz2Var;
    }

    @Override // j16
    public final boolean A() {
        return true;
    }

    @Override // j16
    public void f(Object obj) {
        hgc.c(ize.a(this.e), z7e.a(obj));
    }

    @Override // j16
    public void g(Object obj) {
        this.e.resumeWith(z7e.a(obj));
    }

    @Override // d03
    public final d03 getCallerFrame() {
        gz2 gz2Var = this.e;
        if (gz2Var instanceof d03) {
            return (d03) gz2Var;
        }
        return null;
    }
}
