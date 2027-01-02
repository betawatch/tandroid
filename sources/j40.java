// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class j40 extends Exception {
    public final g40 a;

    public j40(String str, g40 g40Var) {
        super(str + " " + g40Var);
        this.a = g40Var;
    }

    public j40(g40 g40Var) {
        this("Unhandled input format:", g40Var);
    }
}
