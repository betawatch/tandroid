// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ng5 implements cxc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ d81 b;
    public final /* synthetic */ d81 c;
    public final /* synthetic */ jy7 d;
    public final /* synthetic */ z6c e;
    public final /* synthetic */ xg5 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ng5(d81 d81Var, d81 d81Var2, bh5 bh5Var, xg5 xg5Var, jy7 jy7Var, z6c z6cVar, on4 on4Var) {
        this.b = d81Var;
        this.c = d81Var2;
        this.g = bh5Var;
        this.f = xg5Var;
        this.d = jy7Var;
        this.e = z6cVar;
        this.h = on4Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                bh5 bh5Var = (bh5) obj3;
                on4 on4Var = (on4) obj2;
                Boolean bool = (Boolean) obj;
                d81 d81Var = this.b;
                d81Var.setEnabled(false);
                d81 d81Var2 = this.c;
                d81Var2.setEnabled(false);
                (bool.booleanValue() ? d81Var2 : d81Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                jy7 jy7Var = this.d;
                z6c z6cVar = this.e;
                xg5 xg5Var = this.f;
                bh5Var.e(xg5Var, booleanValue, new pg5(d81Var, d81Var2, jy7Var, z6cVar, on4Var, xg5Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                d81 d81Var3 = this.b;
                d81Var3.setLoading(false);
                d81 d81Var4 = this.c;
                d81Var4.setLoading(false);
                jy7 jy7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        b61.d0(str, jy7Var2.H, this.e);
                        xg5 xg5Var2 = this.f;
                        d81Var3.setEnabled(!xg5Var2.n && zArr2[0]);
                        if (!xg5Var2.n && !xg5Var2.o) {
                            z = true;
                        }
                        d81Var4.setEnabled(z);
                        break;
                    } else {
                        b61.c0(str);
                        break;
                    }
                } else {
                    jy7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ng5(d81 d81Var, d81 d81Var2, jy7 jy7Var, boolean[] zArr, z6c z6cVar, xg5 xg5Var, boolean[] zArr2) {
        this.b = d81Var;
        this.c = d81Var2;
        this.d = jy7Var;
        this.g = zArr;
        this.e = z6cVar;
        this.f = xg5Var;
        this.h = zArr2;
    }
}
