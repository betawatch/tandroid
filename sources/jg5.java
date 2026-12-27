// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jg5 implements qhe {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ z71 b;
    public final /* synthetic */ z71 c;
    public final /* synthetic */ uy7 d;
    public final /* synthetic */ krd e;
    public final /* synthetic */ tg5 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ jg5(z71 z71Var, z71 z71Var2, wg5 wg5Var, tg5 tg5Var, uy7 uy7Var, krd krdVar, jn4 jn4Var) {
        this.b = z71Var;
        this.c = z71Var2;
        this.g = wg5Var;
        this.f = tg5Var;
        this.d = uy7Var;
        this.e = krdVar;
        this.h = jn4Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                wg5 wg5Var = (wg5) obj3;
                jn4 jn4Var = (jn4) obj2;
                Boolean bool = (Boolean) obj;
                z71 z71Var = this.b;
                z71Var.setEnabled(false);
                z71 z71Var2 = this.c;
                z71Var2.setEnabled(false);
                (bool.booleanValue() ? z71Var2 : z71Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                uy7 uy7Var = this.d;
                krd krdVar = this.e;
                tg5 tg5Var = this.f;
                wg5Var.e(tg5Var, booleanValue, new lg5(z71Var, z71Var2, uy7Var, krdVar, jn4Var, tg5Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                z71 z71Var3 = this.b;
                z71Var3.setLoading(false);
                z71 z71Var4 = this.c;
                z71Var4.setLoading(false);
                uy7 uy7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        x51.d0(str, uy7Var2.H, this.e);
                        tg5 tg5Var2 = this.f;
                        z71Var3.setEnabled(!tg5Var2.n && zArr2[0]);
                        if (!tg5Var2.n && !tg5Var2.o) {
                            z = true;
                        }
                        z71Var4.setEnabled(z);
                        break;
                    } else {
                        x51.c0(str);
                        break;
                    }
                } else {
                    uy7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ jg5(z71 z71Var, z71 z71Var2, uy7 uy7Var, boolean[] zArr, krd krdVar, tg5 tg5Var, boolean[] zArr2) {
        this.b = z71Var;
        this.c = z71Var2;
        this.d = uy7Var;
        this.g = zArr;
        this.e = krdVar;
        this.f = tg5Var;
        this.h = zArr2;
    }
}
