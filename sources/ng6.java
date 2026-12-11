// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class ng6 extends vpc {
    public static final cl5 d = new cl5(21);
    public final owa b = new owa();
    public boolean c = false;

    @Override // vpc
    public final void b() {
        owa owaVar = this.b;
        int i = owaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            mg6 mg6Var = (mg6) owaVar.b[i2];
            khd khdVar = mg6Var.l;
            khdVar.b();
            khdVar.c = true;
            w41 w41Var = mg6Var.n;
            if (w41Var != null) {
                mg6Var.h(w41Var);
            }
            mg6 mg6Var2 = khdVar.a;
            if (mg6Var2 == null) {
                xpb.d("No listener register");
                return;
            }
            if (mg6Var2 != mg6Var) {
                ih6.i("Attempting to unregister the wrong listener");
                return;
            }
            khdVar.a = null;
            khdVar.d = true;
            khdVar.b = false;
            khdVar.c = false;
            khdVar.e = false;
        }
        int i3 = owaVar.c;
        Object[] objArr = owaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        owaVar.c = 0;
    }
}
