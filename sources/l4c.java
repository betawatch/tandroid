// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum l4c extends t6c {
    public l4c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // t6c
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d == '!') {
            d4cVar.h("<!");
            d4cVar.c = t6c.J;
        } else if (d == '/') {
            d4cVar.e();
            d4cVar.c = t6c.H;
        } else {
            d4cVar.h("<");
            ul1Var.q();
            d4cVar.c = t6c.f;
        }
    }
}
