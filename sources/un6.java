// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class un6 extends xne {
    public static final zn2 d = new zn2((byte) 22);
    public final o7b b = new o7b();
    public boolean c = false;

    @Override // xne
    public final void b() {
        o7b o7bVar = this.b;
        int i = o7bVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            tn6 tn6Var = (tn6) o7bVar.b[i2];
            zff zffVar = tn6Var.l;
            zffVar.b();
            zffVar.c = true;
            h61 h61Var = tn6Var.n;
            if (h61Var != null) {
                tn6Var.h(h61Var);
            }
            tn6 tn6Var2 = zffVar.a;
            if (tn6Var2 == null) {
                dld.b("No listener register");
                return;
            }
            if (tn6Var2 != tn6Var) {
                po6.j("Attempting to unregister the wrong listener");
                return;
            }
            zffVar.a = null;
            zffVar.d = true;
            zffVar.b = false;
            zffVar.c = false;
            zffVar.e = false;
        }
        int i3 = o7bVar.c;
        Object[] objArr = o7bVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        o7bVar.c = 0;
    }
}
