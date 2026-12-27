// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class e50 extends Exception {
    public final b50 a;

    public e50(String str, b50 b50Var) {
        super(str + " " + b50Var);
        this.a = b50Var;
    }

    public e50(b50 b50Var) {
        this("Unhandled input format:", b50Var);
    }
}
