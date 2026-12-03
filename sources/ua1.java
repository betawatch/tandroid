// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ua1 extends b4 {
    public final /* synthetic */ va1 n;

    public ua1(va1 va1Var) {
        this.n = va1Var;
    }

    @Override // b4
    public final String i() {
        ta1 ta1Var = (ta1) this.n.a.get();
        if (ta1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + ta1Var.a + "]";
    }
}
