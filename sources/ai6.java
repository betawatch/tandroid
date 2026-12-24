// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class ai6 extends hvc {
    public static final nm5 d = new nm5(21);
    public final b0b b = new b0b();
    public boolean c = false;

    @Override // hvc
    public final void b() {
        b0b b0bVar = this.b;
        int i = b0bVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            zh6 zh6Var = (zh6) b0bVar.b[i2];
            zmd zmdVar = zh6Var.l;
            zmdVar.b();
            zmdVar.c = true;
            t41 t41Var = zh6Var.n;
            if (t41Var != null) {
                zh6Var.h(t41Var);
            }
            zh6 zh6Var2 = zmdVar.a;
            if (zh6Var2 == null) {
                cub.b("No listener register");
                return;
            }
            if (zh6Var2 != zh6Var) {
                vi6.i("Attempting to unregister the wrong listener");
                return;
            }
            zmdVar.a = null;
            zmdVar.d = true;
            zmdVar.b = false;
            zmdVar.c = false;
            zmdVar.e = false;
        }
        int i3 = b0bVar.c;
        Object[] objArr = b0bVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        b0bVar.c = 0;
    }
}
