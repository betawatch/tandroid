// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class ue6 extends pnc {
    public static final lj5 d = new lj5(21);
    public final dua b = new dua();
    public boolean c = false;

    @Override // pnc
    public final void b() {
        dua duaVar = this.b;
        int i = duaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            te6 te6Var = (te6) duaVar.b[i2];
            efd efdVar = te6Var.l;
            efdVar.b();
            efdVar.c = true;
            m41 m41Var = te6Var.n;
            if (m41Var != null) {
                te6Var.h(m41Var);
            }
            te6 te6Var2 = efdVar.a;
            if (te6Var2 == null) {
                knb.g("No listener register");
                return;
            }
            if (te6Var2 != te6Var) {
                pf6.i("Attempting to unregister the wrong listener");
                return;
            }
            efdVar.a = null;
            efdVar.d = true;
            efdVar.b = false;
            efdVar.c = false;
            efdVar.e = false;
        }
        int i3 = duaVar.c;
        Object[] objArr = duaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        duaVar.c = 0;
    }
}
