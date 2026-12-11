// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum t2c extends a5c {
    public t2c() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        if (rl1Var.o()) {
            k2cVar.d(false);
            k2cVar.c = a5c.I;
        } else {
            k2cVar.h("</");
            k2cVar.c = a5c.f;
        }
    }
}
