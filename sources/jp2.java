// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class jp2 implements gw4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ jp2(byte b) {
        this.a = b;
    }

    @Override // gw4
    public final Object invoke(Object obj, Object obj2) {
        kp2 kp2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                b03 b03Var = (b03) obj2;
                str.getClass();
                b03Var.getClass();
                if (str.length() == 0) {
                    return b03Var.toString();
                }
                return str + ", " + b03Var;
            case 1:
                d03 d03Var = (d03) obj;
                b03 b03Var2 = (b03) obj2;
                d03Var.getClass();
                b03Var2.getClass();
                d03 minusKey = d03Var.minusKey(b03Var2.getKey());
                u54 u54Var = u54.a;
                if (minusKey == u54Var) {
                    return b03Var2;
                }
                bm2 bm2Var = bm2.b;
                g03 g03Var = (g03) minusKey.get(bm2Var);
                if (g03Var == null) {
                    kp2Var = new kp2(b03Var2, minusKey);
                } else {
                    d03 minusKey2 = minusKey.minusKey(bm2Var);
                    if (minusKey2 == u54Var) {
                        return new kp2(g03Var, b03Var2);
                    }
                    kp2Var = new kp2(g03Var, new kp2(b03Var2, minusKey2));
                }
                return kp2Var;
            case 2:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((d03) obj).plus((b03) obj2);
            case 4:
                return ((d03) obj).plus((b03) obj2);
            case 5:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                return obj;
            case 7:
                if (obj == null) {
                    return null;
                }
                nfc.e();
                return null;
            default:
                return (m1c) obj;
        }
    }
}
