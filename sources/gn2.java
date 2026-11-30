// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class gn2 implements ft4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ gn2(byte b) {
        this.a = b;
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        hn2 hn2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                tx2 tx2Var = (tx2) obj2;
                str.getClass();
                tx2Var.getClass();
                if (str.length() == 0) {
                    return tx2Var.toString();
                }
                return str + ", " + tx2Var;
            case 1:
                vx2 vx2Var = (vx2) obj;
                tx2 tx2Var2 = (tx2) obj2;
                vx2Var.getClass();
                tx2Var2.getClass();
                vx2 minusKey = vx2Var.minusKey(tx2Var2.getKey());
                d34 d34Var = d34.a;
                if (minusKey == d34Var) {
                    return tx2Var2;
                }
                zj2 zj2Var = zj2.b;
                yx2 yx2Var = (yx2) minusKey.get(zj2Var);
                if (yx2Var == null) {
                    hn2Var = new hn2(tx2Var2, minusKey);
                } else {
                    vx2 minusKey2 = minusKey.minusKey(zj2Var);
                    if (minusKey2 == d34Var) {
                        return new hn2(yx2Var, tx2Var2);
                    }
                    hn2Var = new hn2(yx2Var, new hn2(tx2Var2, minusKey2));
                }
                return hn2Var;
            case 2:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((vx2) obj).plus((tx2) obj2);
            case 4:
                return ((vx2) obj).plus((tx2) obj2);
            case 5:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                return obj;
            case 7:
                if (obj == null) {
                    return null;
                }
                wtb.o();
                return null;
            default:
                return (utb) obj;
        }
    }
}
