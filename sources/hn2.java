// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hn2 implements kt4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ hn2(byte b) {
        this.a = b;
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        in2 in2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                vx2 vx2Var = (vx2) obj2;
                str.getClass();
                vx2Var.getClass();
                if (str.length() == 0) {
                    return vx2Var.toString();
                }
                return str + ", " + vx2Var;
            case 1:
                xx2 xx2Var = (xx2) obj;
                vx2 vx2Var2 = (vx2) obj2;
                xx2Var.getClass();
                vx2Var2.getClass();
                xx2 minusKey = xx2Var.minusKey(vx2Var2.getKey());
                g34 g34Var = g34.a;
                if (minusKey == g34Var) {
                    return vx2Var2;
                }
                ak2 ak2Var = ak2.b;
                ay2 ay2Var = (ay2) minusKey.get(ak2Var);
                if (ay2Var == null) {
                    in2Var = new in2(vx2Var2, minusKey);
                } else {
                    xx2 minusKey2 = minusKey.minusKey(ak2Var);
                    if (minusKey2 == g34Var) {
                        return new in2(ay2Var, vx2Var2);
                    }
                    in2Var = new in2(ay2Var, new in2(vx2Var2, minusKey2));
                }
                return in2Var;
            case 2:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((xx2) obj).plus((vx2) obj2);
            case 4:
                return ((xx2) obj).plus((vx2) obj2);
            case 5:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                return obj;
            case 7:
                if (obj == null) {
                    return null;
                }
                fhc.d();
                return null;
            default:
                return (cvb) obj;
        }
    }
}
