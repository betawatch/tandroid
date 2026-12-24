// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class hp2 implements ow4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ hp2(byte b) {
        this.a = b;
    }

    @Override // ow4
    public final Object invoke(Object obj, Object obj2) {
        ip2 ip2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                yz2 yz2Var = (yz2) obj2;
                str.getClass();
                yz2Var.getClass();
                if (str.length() == 0) {
                    return yz2Var.toString();
                }
                return str + ", " + yz2Var;
            case 1:
                a03 a03Var = (a03) obj;
                yz2 yz2Var2 = (yz2) obj2;
                a03Var.getClass();
                yz2Var2.getClass();
                a03 minusKey = a03Var.minusKey(yz2Var2.getKey());
                t54 t54Var = t54.a;
                if (minusKey == t54Var) {
                    return yz2Var2;
                }
                bm2 bm2Var = bm2.b;
                d03 d03Var = (d03) minusKey.get(bm2Var);
                if (d03Var == null) {
                    ip2Var = new ip2(yz2Var2, minusKey);
                } else {
                    a03 minusKey2 = minusKey.minusKey(bm2Var);
                    if (minusKey2 == t54Var) {
                        return new ip2(d03Var, yz2Var2);
                    }
                    ip2Var = new ip2(d03Var, new ip2(yz2Var2, minusKey2));
                }
                return ip2Var;
            case 2:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((a03) obj).plus((yz2) obj2);
            case 4:
                return ((a03) obj).plus((yz2) obj2);
            case 5:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                return obj;
            case 7:
                if (obj == null) {
                    return null;
                }
                gic.e();
                return null;
            default:
                return (a4c) obj;
        }
    }
}
