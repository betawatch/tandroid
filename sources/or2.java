// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class or2 implements o15 {
    public final /* synthetic */ byte a;

    public /* synthetic */ or2(byte b) {
        this.a = b;
    }

    @Override // o15
    public final Object invoke(Object obj, Object obj2) {
        pr2 pr2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                g23 g23Var = (g23) obj2;
                str.getClass();
                g23Var.getClass();
                if (str.length() == 0) {
                    return g23Var.toString();
                }
                return str + ", " + g23Var;
            case 1:
                i23 i23Var = (i23) obj;
                g23 g23Var2 = (g23) obj2;
                i23Var.getClass();
                g23Var2.getClass();
                i23 minusKey = i23Var.minusKey(g23Var2.getKey());
                t94 t94Var = t94.a;
                if (minusKey == t94Var) {
                    return g23Var2;
                }
                xr5 xr5Var = xr5.a;
                l23 l23Var = (l23) minusKey.get(xr5Var);
                if (l23Var == null) {
                    pr2Var = new pr2(g23Var2, minusKey);
                } else {
                    i23 minusKey2 = minusKey.minusKey(xr5Var);
                    if (minusKey2 == t94Var) {
                        return new pr2(l23Var, g23Var2);
                    }
                    pr2Var = new pr2(l23Var, new pr2(g23Var2, minusKey2));
                }
                return pr2Var;
            case 2:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((i23) obj).plus((g23) obj2);
            case 4:
                return ((i23) obj).plus((g23) obj2);
            case 5:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                return obj;
            case 7:
                if (obj == null) {
                    return null;
                }
                qac.n();
                return null;
            default:
                return (oac) obj;
        }
    }
}
