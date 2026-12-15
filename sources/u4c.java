// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum u4c extends e7c {
    public u4c() {
        super("RawtextEndTagOpen", 14);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            o4cVar.d(false);
            o4cVar.c = e7c.F;
        } else {
            o4cVar.h("</");
            o4cVar.c = e7c.e;
        }
    }
}
