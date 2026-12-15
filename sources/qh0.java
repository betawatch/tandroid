// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class qh0 implements ph0 {
    public final /* synthetic */ jua a;

    public qh0(jua juaVar) {
        this.a = juaVar;
    }

    @Override // ph0
    public final void a(mv2 mv2Var) {
        boolean c = mv2Var.c();
        jua juaVar = this.a;
        if (c) {
            juaVar.j(null, juaVar.E);
            return;
        }
        jv8 jv8Var = juaVar.u;
        if (jv8Var != null) {
            ((h65) jv8Var.b).onConnectionFailed(mv2Var);
        }
    }
}
