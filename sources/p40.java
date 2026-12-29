// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class p40 extends Exception {
    public final m40 a;

    public p40(String str, m40 m40Var) {
        super(str + " " + m40Var);
        this.a = m40Var;
    }

    public p40(m40 m40Var) {
        this("Unhandled input format:", m40Var);
    }
}
