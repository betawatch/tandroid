// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class t85 implements mkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ g61 b;
    public final /* synthetic */ g61 c;
    public final /* synthetic */ mp7 d;
    public final /* synthetic */ nvb e;
    public final /* synthetic */ d95 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ t85(g61 g61Var, g61 g61Var2, h95 h95Var, d95 d95Var, mp7 mp7Var, nvb nvbVar, ei4 ei4Var) {
        this.b = g61Var;
        this.c = g61Var2;
        this.g = h95Var;
        this.f = d95Var;
        this.d = mp7Var;
        this.e = nvbVar;
        this.h = ei4Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                h95 h95Var = (h95) obj3;
                ei4 ei4Var = (ei4) obj2;
                Boolean bool = (Boolean) obj;
                g61 g61Var = this.b;
                g61Var.setEnabled(false);
                g61 g61Var2 = this.c;
                g61Var2.setEnabled(false);
                (bool.booleanValue() ? g61Var2 : g61Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                mp7 mp7Var = this.d;
                nvb nvbVar = this.e;
                d95 d95Var = this.f;
                h95Var.e(d95Var, booleanValue, new v85(g61Var, g61Var2, mp7Var, nvbVar, ei4Var, d95Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                g61 g61Var3 = this.b;
                g61Var3.setLoading(false);
                g61 g61Var4 = this.c;
                g61Var4.setLoading(false);
                mp7 mp7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        h41.d0(str, mp7Var2.E, this.e);
                        d95 d95Var2 = this.f;
                        g61Var3.setEnabled(!d95Var2.n && zArr2[0]);
                        if (!d95Var2.n && !d95Var2.o) {
                            z = true;
                        }
                        g61Var4.setEnabled(z);
                        break;
                    } else {
                        h41.c0(str);
                        break;
                    }
                } else {
                    mp7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ t85(g61 g61Var, g61 g61Var2, mp7 mp7Var, boolean[] zArr, nvb nvbVar, d95 d95Var, boolean[] zArr2) {
        this.b = g61Var;
        this.c = g61Var2;
        this.d = mp7Var;
        this.g = zArr;
        this.e = nvbVar;
        this.f = d95Var;
        this.h = zArr2;
    }
}
