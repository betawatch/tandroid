// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class cc6 extends jqf {
    public static final kci d = new kci((byte) 22);
    public final tma b = new tma();
    public boolean c = false;

    @Override // jqf
    public final void b() {
        tma tmaVar = this.b;
        int i = tmaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            bc6 bc6Var = (bc6) tmaVar.b[i2];
            lhg lhgVar = bc6Var.l;
            lhgVar.b();
            lhgVar.c = true;
            n41 n41Var = bc6Var.n;
            if (n41Var != null) {
                bc6Var.h(n41Var);
            }
            bc6 bc6Var2 = lhgVar.a;
            if (bc6Var2 == null) {
                fce.b("No listener register");
                return;
            }
            if (bc6Var2 != bc6Var) {
                ld6.l("Attempting to unregister the wrong listener");
                return;
            }
            lhgVar.a = null;
            lhgVar.d = true;
            lhgVar.b = false;
            lhgVar.c = false;
            lhgVar.e = false;
        }
        int i3 = tmaVar.c;
        Object[] objArr = tmaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        tmaVar.c = 0;
    }
}
