// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class uyb extends p13 implements t15 {
    private final int arity;

    public uyb(int i, o13 o13Var) {
        super(o13Var);
        this.arity = i;
    }

    @Override // t15
    public int getArity() {
        return this.arity;
    }

    @Override // hi0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        dp9.a.getClass();
        return ep9.a(this);
    }
}
