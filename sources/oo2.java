// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class oo2 implements bv4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ oo2(byte b) {
        this.a = b;
    }

    @Override // bv4
    public final Object invoke(Object obj, Object obj2) {
        po2 po2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                iz2 iz2Var = (iz2) obj2;
                str.getClass();
                iz2Var.getClass();
                if (str.length() == 0) {
                    return iz2Var.toString();
                }
                return str + ", " + iz2Var;
            case 1:
                kz2 kz2Var = (kz2) obj;
                iz2 iz2Var2 = (iz2) obj2;
                kz2Var.getClass();
                iz2Var2.getClass();
                kz2 minusKey = kz2Var.minusKey(iz2Var2.getKey());
                y44 y44Var = y44.a;
                if (minusKey == y44Var) {
                    return iz2Var2;
                }
                hl2 hl2Var = hl2.b;
                nz2 nz2Var = (nz2) minusKey.get(hl2Var);
                if (nz2Var == null) {
                    po2Var = new po2(iz2Var2, minusKey);
                } else {
                    kz2 minusKey2 = minusKey.minusKey(hl2Var);
                    if (minusKey2 == y44Var) {
                        return new po2(nz2Var, iz2Var2);
                    }
                    po2Var = new po2(nz2Var, new po2(iz2Var2, minusKey2));
                }
                return po2Var;
            case 2:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((kz2) obj).plus((iz2) obj2);
            case 4:
                return ((kz2) obj).plus((iz2) obj2);
            case 5:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                return obj;
            case 7:
                if (obj == null) {
                    return null;
                }
                rkc.c();
                return null;
            default:
                return (bxb) obj;
        }
    }
}
