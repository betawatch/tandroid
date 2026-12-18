// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nq2 implements l05 {
    public final /* synthetic */ byte a;

    public /* synthetic */ nq2(byte b) {
        this.a = b;
    }

    @Override // l05
    public final Object invoke(Object obj, Object obj2) {
        oq2 oq2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                g13 g13Var = (g13) obj2;
                str.getClass();
                g13Var.getClass();
                if (str.length() == 0) {
                    return g13Var.toString();
                }
                return str + ", " + g13Var;
            case 1:
                i13 i13Var = (i13) obj;
                g13 g13Var2 = (g13) obj2;
                i13Var.getClass();
                g13Var2.getClass();
                i13 minusKey = i13Var.minusKey(g13Var2.getKey());
                o84 o84Var = o84.a;
                if (minusKey == o84Var) {
                    return g13Var2;
                }
                uq5 uq5Var = uq5.a;
                l13 l13Var = (l13) minusKey.get(uq5Var);
                if (l13Var == null) {
                    oq2Var = new oq2(g13Var2, minusKey);
                } else {
                    i13 minusKey2 = minusKey.minusKey(uq5Var);
                    if (minusKey2 == o84Var) {
                        return new oq2(l13Var, g13Var2);
                    }
                    oq2Var = new oq2(l13Var, new oq2(g13Var2, minusKey2));
                }
                return oq2Var;
            case 2:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((i13) obj).plus((g13) obj2);
            case 4:
                return ((i13) obj).plus((g13) obj2);
            case 5:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                return obj;
            case 7:
                if (obj == null) {
                    return null;
                }
                nhc.g();
                return null;
            default:
                return (v9c) obj;
        }
    }
}
