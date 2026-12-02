// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public enum g0c extends q2c {
    public g0c() {
        super("RawtextEndTagOpen", 14);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        if (jl1Var.o()) {
            a0cVar.d(false);
            a0cVar.c = q2c.F;
        } else {
            a0cVar.h("</");
            a0cVar.c = q2c.e;
        }
    }
}
