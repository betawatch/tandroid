// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
