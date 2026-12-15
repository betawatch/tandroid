// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum m4c extends t6c {
    public m4c() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override // t6c
    public final void c(d4c d4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            d4cVar.d(false);
            d4cVar.c = t6c.I;
        } else {
            d4cVar.h("</");
            d4cVar.c = t6c.f;
        }
    }
}
