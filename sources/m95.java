// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class m95 implements yjf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ k61 b;
    public final /* synthetic */ k61 c;
    public final /* synthetic */ no7 d;
    public final /* synthetic */ wue e;
    public final /* synthetic */ x95 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ m95(k61 k61Var, k61 k61Var2, aa5 aa5Var, x95 x95Var, no7 no7Var, wue wueVar, ih4 ih4Var) {
        this.b = k61Var;
        this.c = k61Var2;
        this.g = aa5Var;
        this.f = x95Var;
        this.d = no7Var;
        this.e = wueVar;
        this.h = ih4Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                aa5 aa5Var = (aa5) obj3;
                ih4 ih4Var = (ih4) obj2;
                Boolean bool = (Boolean) obj;
                k61 k61Var = this.b;
                k61Var.setEnabled(false);
                k61 k61Var2 = this.c;
                k61Var2.setEnabled(false);
                (bool.booleanValue() ? k61Var2 : k61Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                no7 no7Var = this.d;
                wue wueVar = this.e;
                x95 x95Var = this.f;
                aa5Var.e(x95Var, booleanValue, new o95(k61Var, k61Var2, no7Var, wueVar, ih4Var, x95Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                k61 k61Var3 = this.b;
                k61Var3.setLoading(false);
                k61 k61Var4 = this.c;
                k61Var4.setLoading(false);
                no7 no7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        j41.e0(str, no7Var2.H, this.e);
                        x95 x95Var2 = this.f;
                        k61Var3.setEnabled(!x95Var2.n && zArr2[0]);
                        if (!x95Var2.n && !x95Var2.o) {
                            z = true;
                        }
                        k61Var4.setEnabled(z);
                        break;
                    } else {
                        j41.d0(str);
                        break;
                    }
                } else {
                    no7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ m95(k61 k61Var, k61 k61Var2, no7 no7Var, boolean[] zArr, wue wueVar, x95 x95Var, boolean[] zArr2) {
        this.b = k61Var;
        this.c = k61Var2;
        this.d = no7Var;
        this.g = zArr;
        this.e = wueVar;
        this.f = x95Var;
        this.h = zArr2;
    }
}
