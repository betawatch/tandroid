// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum c3c extends a5c {
    public c3c() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        if (!rl1Var.o()) {
            k2cVar.h("</");
            k2cVar.c = a5c.L;
            return;
        }
        k2cVar.d(false);
        f2c f2cVar = k2cVar.i;
        char i = rl1Var.i();
        f2cVar.getClass();
        f2cVar.y(String.valueOf(i));
        k2cVar.h.append(rl1Var.i());
        k2cVar.a(a5c.Q);
    }
}
