// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class sdb extends jw2 implements lt4 {
    private final int arity;

    public sdb(int i, iw2 iw2Var) {
        super(iw2Var);
        this.arity = i;
    }

    @Override // lt4
    public int getArity() {
        return this.arity;
    }

    @Override // hh0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        m99.a.getClass();
        return n99.a(this);
    }
}
