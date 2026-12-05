// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class ef6 extends epc {
    public static final tj5 d = new tj5(21);
    public final qva b = new qva();
    public boolean c = false;

    @Override // epc
    public final void b() {
        qva qvaVar = this.b;
        int i = qvaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            df6 df6Var = (df6) qvaVar.b[i2];
            tgd tgdVar = df6Var.l;
            tgdVar.b();
            tgdVar.c = true;
            m41 m41Var = df6Var.n;
            if (m41Var != null) {
                df6Var.h(m41Var);
            }
            df6 df6Var2 = tgdVar.a;
            if (df6Var2 == null) {
                xob.c("No listener register");
                return;
            }
            if (df6Var2 != df6Var) {
                zf6.i("Attempting to unregister the wrong listener");
                return;
            }
            tgdVar.a = null;
            tgdVar.d = true;
            tgdVar.b = false;
            tgdVar.c = false;
            tgdVar.e = false;
        }
        int i3 = qvaVar.c;
        Object[] objArr = qvaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        qvaVar.c = 0;
    }
}
