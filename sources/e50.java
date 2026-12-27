// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
