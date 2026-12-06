// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class jf6 extends lpc {
    public static final zj5 d = new zj5(21);
    public final yva b = new yva();
    public boolean c = false;

    @Override // lpc
    public final void b() {
        yva yvaVar = this.b;
        int i = yvaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            if6 if6Var = (if6) yvaVar.b[i2];
            zgd zgdVar = if6Var.l;
            zgdVar.b();
            zgdVar.c = true;
            r41 r41Var = if6Var.n;
            if (r41Var != null) {
                if6Var.h(r41Var);
            }
            if6 if6Var2 = zgdVar.a;
            if (if6Var2 == null) {
                fpb.c("No listener register");
                return;
            }
            if (if6Var2 != if6Var) {
                eg6.i("Attempting to unregister the wrong listener");
                return;
            }
            zgdVar.a = null;
            zgdVar.d = true;
            zgdVar.b = false;
            zgdVar.c = false;
            zgdVar.e = false;
        }
        int i3 = yvaVar.c;
        Object[] objArr = yvaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        yvaVar.c = 0;
    }
}
