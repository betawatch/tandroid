// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class spi extends aii {
    public final /* synthetic */ gri n;

    public spi(gri griVar) {
        this.n = griVar;
    }

    @Override // aii
    public final String a() {
        iki ikiVar = (iki) this.n.a.get();
        return ikiVar == null ? "Completer object has been garbage collected, future will fail soon" : tm6.p("tag=[", String.valueOf(ikiVar.a), "]");
    }
}
