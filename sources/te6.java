// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class te6 extends pnc {
    public static final kj5 d = new kj5(21);
    public final dua b = new dua();
    public boolean c = false;

    @Override // pnc
    public final void b() {
        dua duaVar = this.b;
        int i = duaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            se6 se6Var = (se6) duaVar.b[i2];
            ffd ffdVar = se6Var.l;
            ffdVar.b();
            ffdVar.c = true;
            l41 l41Var = se6Var.n;
            if (l41Var != null) {
                se6Var.h(l41Var);
            }
            se6 se6Var2 = ffdVar.a;
            if (se6Var2 == null) {
                knb.g("No listener register");
                return;
            }
            if (se6Var2 != se6Var) {
                of6.i("Attempting to unregister the wrong listener");
                return;
            }
            ffdVar.a = null;
            ffdVar.d = true;
            ffdVar.b = false;
            ffdVar.c = false;
            ffdVar.e = false;
        }
        int i3 = duaVar.c;
        Object[] objArr = duaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        duaVar.c = 0;
    }
}
