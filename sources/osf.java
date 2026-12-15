// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class osf extends skf {
    public final /* synthetic */ cuf n;

    public osf(cuf cufVar) {
        this.n = cufVar;
    }

    @Override // skf
    public final String a() {
        bnf bnfVar = (bnf) this.n.a.get();
        return bnfVar == null ? "Completer object has been garbage collected, future will fail soon" : jo4.x("tag=[", String.valueOf(bnfVar.a), "]");
    }
}
