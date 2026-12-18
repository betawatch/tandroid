// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class sm6 extends h2d {
    public static final en2 d = new en2((byte) 22);
    public final z5b b = new z5b();
    public boolean c = false;

    @Override // h2d
    public final void b() {
        z5b z5bVar = this.b;
        int i = z5bVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            rm6 rm6Var = (rm6) z5bVar.b[i2];
            fud fudVar = rm6Var.l;
            fudVar.b();
            fudVar.c = true;
            n51 n51Var = rm6Var.n;
            if (n51Var != null) {
                rm6Var.h(n51Var);
            }
            rm6 rm6Var2 = fudVar.a;
            if (rm6Var2 == null) {
                wzb.b("No listener register");
                return;
            }
            if (rm6Var2 != rm6Var) {
                nn6.k("Attempting to unregister the wrong listener");
                return;
            }
            fudVar.a = null;
            fudVar.d = true;
            fudVar.b = false;
            fudVar.c = false;
            fudVar.e = false;
        }
        int i3 = z5bVar.c;
        Object[] objArr = z5bVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        z5bVar.c = 0;
    }
}
