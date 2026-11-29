// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class sc6 extends qkc {
    public static final jh5 d = new jh5(21);
    public final gra b = new gra();
    public boolean c = false;

    @Override // qkc
    public final void b() {
        gra graVar = this.b;
        int i = graVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            rc6 rc6Var = (rc6) graVar.b[i2];
            wbd wbdVar = rc6Var.l;
            wbdVar.b();
            wbdVar.c = true;
            n41 n41Var = rc6Var.n;
            if (n41Var != null) {
                rc6Var.h(n41Var);
            }
            rc6 rc6Var2 = wbdVar.a;
            if (rc6Var2 == null) {
                okb.g("No listener register");
                return;
            }
            if (rc6Var2 != rc6Var) {
                no5.i("Attempting to unregister the wrong listener");
                return;
            }
            wbdVar.a = null;
            wbdVar.d = true;
            wbdVar.b = false;
            wbdVar.c = false;
            wbdVar.e = false;
        }
        int i3 = graVar.c;
        Object[] objArr = graVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        graVar.c = 0;
    }
}
