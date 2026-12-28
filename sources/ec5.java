// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ec5 implements d8f {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ v61 b;
    public final /* synthetic */ v61 c;
    public final /* synthetic */ or7 d;
    public final /* synthetic */ wie e;
    public final /* synthetic */ pc5 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ec5(v61 v61Var, v61 v61Var2, sc5 sc5Var, pc5 pc5Var, or7 or7Var, wie wieVar, rj4 rj4Var) {
        this.b = v61Var;
        this.c = v61Var2;
        this.g = sc5Var;
        this.f = pc5Var;
        this.d = or7Var;
        this.e = wieVar;
        this.h = rj4Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                sc5 sc5Var = (sc5) obj3;
                rj4 rj4Var = (rj4) obj2;
                Boolean bool = (Boolean) obj;
                v61 v61Var = this.b;
                v61Var.setEnabled(false);
                v61 v61Var2 = this.c;
                v61Var2.setEnabled(false);
                (bool.booleanValue() ? v61Var2 : v61Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                or7 or7Var = this.d;
                wie wieVar = this.e;
                pc5 pc5Var = this.f;
                sc5Var.e(pc5Var, booleanValue, new gc5(v61Var, v61Var2, or7Var, wieVar, rj4Var, pc5Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                v61 v61Var3 = this.b;
                v61Var3.setLoading(false);
                v61 v61Var4 = this.c;
                v61Var4.setLoading(false);
                or7 or7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        u41.d0(str, or7Var2.H, this.e);
                        pc5 pc5Var2 = this.f;
                        v61Var3.setEnabled(!pc5Var2.n && zArr2[0]);
                        if (!pc5Var2.n && !pc5Var2.o) {
                            z = true;
                        }
                        v61Var4.setEnabled(z);
                        break;
                    } else {
                        u41.c0(str);
                        break;
                    }
                } else {
                    or7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ec5(v61 v61Var, v61 v61Var2, or7 or7Var, boolean[] zArr, wie wieVar, pc5 pc5Var, boolean[] zArr2) {
        this.b = v61Var;
        this.c = v61Var2;
        this.d = or7Var;
        this.g = zArr;
        this.e = wieVar;
        this.f = pc5Var;
        this.h = zArr2;
    }
}
