// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class bd6 extends mlc {
    public static final sh5 d = new sh5(21);
    public final fsa b = new fsa();
    public boolean c = false;

    @Override // mlc
    public final void b() {
        fsa fsaVar = this.b;
        int i = fsaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            ad6 ad6Var = (ad6) fsaVar.b[i2];
            cdd cddVar = ad6Var.l;
            cddVar.b();
            cddVar.c = true;
            o31 o31Var = ad6Var.n;
            if (o31Var != null) {
                ad6Var.h(o31Var);
            }
            ad6 ad6Var2 = cddVar.a;
            if (ad6Var2 == null) {
                llb.g("No listener register");
                return;
            }
            if (ad6Var2 != ad6Var) {
                wd6.i("Attempting to unregister the wrong listener");
                return;
            }
            cddVar.a = null;
            cddVar.d = true;
            cddVar.b = false;
            cddVar.c = false;
            cddVar.e = false;
        }
        int i3 = fsaVar.c;
        Object[] objArr = fsaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        fsaVar.c = 0;
    }
}
