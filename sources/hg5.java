// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hg5 implements ege {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ y71 b;
    public final /* synthetic */ y71 c;
    public final /* synthetic */ gy7 d;
    public final /* synthetic */ bqd e;
    public final /* synthetic */ rg5 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ hg5(y71 y71Var, y71 y71Var2, ug5 ug5Var, rg5 rg5Var, gy7 gy7Var, bqd bqdVar, in4 in4Var) {
        this.b = y71Var;
        this.c = y71Var2;
        this.g = ug5Var;
        this.f = rg5Var;
        this.d = gy7Var;
        this.e = bqdVar;
        this.h = in4Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                ug5 ug5Var = (ug5) obj3;
                in4 in4Var = (in4) obj2;
                Boolean bool = (Boolean) obj;
                y71 y71Var = this.b;
                y71Var.setEnabled(false);
                y71 y71Var2 = this.c;
                y71Var2.setEnabled(false);
                (bool.booleanValue() ? y71Var2 : y71Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                gy7 gy7Var = this.d;
                bqd bqdVar = this.e;
                rg5 rg5Var = this.f;
                ug5Var.e(rg5Var, booleanValue, new jg5(y71Var, y71Var2, gy7Var, bqdVar, in4Var, rg5Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                y71 y71Var3 = this.b;
                y71Var3.setLoading(false);
                y71 y71Var4 = this.c;
                y71Var4.setLoading(false);
                gy7 gy7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        w51.d0(str, gy7Var2.H, this.e);
                        rg5 rg5Var2 = this.f;
                        y71Var3.setEnabled(!rg5Var2.n && zArr2[0]);
                        if (!rg5Var2.n && !rg5Var2.o) {
                            z = true;
                        }
                        y71Var4.setEnabled(z);
                        break;
                    } else {
                        w51.c0(str);
                        break;
                    }
                } else {
                    gy7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ hg5(y71 y71Var, y71 y71Var2, gy7 gy7Var, boolean[] zArr, bqd bqdVar, rg5 rg5Var, boolean[] zArr2) {
        this.b = y71Var;
        this.c = y71Var2;
        this.d = gy7Var;
        this.g = zArr;
        this.e = bqdVar;
        this.f = rg5Var;
        this.h = zArr2;
    }
}
