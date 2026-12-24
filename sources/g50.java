// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class g50 extends Exception {
    public final d50 a;

    public g50(String str, d50 d50Var) {
        super(str + " " + d50Var);
        this.a = d50Var;
    }

    public g50(d50 d50Var) {
        this("Unhandled input format:", d50Var);
    }
}
