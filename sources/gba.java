// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class gba extends b2 implements l23 {
    public final o13 e;

    public gba(o13 o13Var, b23 b23Var) {
        super(b23Var, true);
        this.e = o13Var;
    }

    @Override // l86
    public final boolean A() {
        return true;
    }

    @Override // l86
    public void f(Object obj) {
        m9f.a(hwg.a(this.e), xjg.a(obj));
    }

    @Override // l86
    public void g(Object obj) {
        this.e.resumeWith(xjg.a(obj));
    }

    @Override // l23
    public final l23 getCallerFrame() {
        o13 o13Var = this.e;
        if (o13Var instanceof l23) {
            return (l23) o13Var;
        }
        return null;
    }
}
