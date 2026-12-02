// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
