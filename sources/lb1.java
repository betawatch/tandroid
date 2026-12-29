// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class lb1 extends b4 {
    public final /* synthetic */ mb1 n;

    public lb1(mb1 mb1Var) {
        this.n = mb1Var;
    }

    @Override // b4
    public final String i() {
        kb1 kb1Var = (kb1) this.n.a.get();
        if (kb1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + kb1Var.a + "]";
    }
}
