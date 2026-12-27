// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class hr2 implements j15 {
    public final /* synthetic */ byte a;

    public /* synthetic */ hr2(byte b) {
        this.a = b;
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        ir2 ir2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                z13 z13Var = (z13) obj2;
                str.getClass();
                z13Var.getClass();
                if (str.length() == 0) {
                    return z13Var.toString();
                }
                return str + ", " + z13Var;
            case 1:
                b23 b23Var = (b23) obj;
                z13 z13Var2 = (z13) obj2;
                b23Var.getClass();
                z13Var2.getClass();
                b23 minusKey = b23Var.minusKey(z13Var2.getKey());
                o94 o94Var = o94.a;
                if (minusKey == o94Var) {
                    return z13Var2;
                }
                qr5 qr5Var = qr5.a;
                e23 e23Var = (e23) minusKey.get(qr5Var);
                if (e23Var == null) {
                    ir2Var = new ir2(z13Var2, minusKey);
                } else {
                    b23 minusKey2 = minusKey.minusKey(qr5Var);
                    if (minusKey2 == o94Var) {
                        return new ir2(e23Var, z13Var2);
                    }
                    ir2Var = new ir2(e23Var, new ir2(z13Var2, minusKey2));
                }
                return ir2Var;
            case 2:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((b23) obj).plus((z13) obj2);
            case 4:
                return ((b23) obj).plus((z13) obj2);
            case 5:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                return obj;
            case 7:
                if (obj == null) {
                    return null;
                }
                mvd.f();
                return null;
            default:
                return (rtd) obj;
        }
    }
}
