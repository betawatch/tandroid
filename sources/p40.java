// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
