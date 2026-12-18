// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class f40 extends Exception {
    public final c40 a;

    public f40(String str, c40 c40Var) {
        super(str + " " + c40Var);
        this.a = c40Var;
    }

    public f40(c40 c40Var) {
        this("Unhandled input format:", c40Var);
    }
}
