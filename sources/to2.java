// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class to2 implements kx4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ to2(byte b) {
        this.a = b;
    }

    @Override // kx4
    public final Object invoke(Object obj, Object obj2) {
        uo2 uo2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                fz2 fz2Var = (fz2) obj2;
                str.getClass();
                fz2Var.getClass();
                if (str.length() == 0) {
                    return fz2Var.toString();
                }
                return str + ", " + fz2Var;
            case 1:
                hz2 hz2Var = (hz2) obj;
                fz2 fz2Var2 = (fz2) obj2;
                hz2Var.getClass();
                fz2Var2.getClass();
                hz2 minusKey = hz2Var.minusKey(fz2Var2.getKey());
                z54 z54Var = z54.a;
                if (minusKey == z54Var) {
                    return fz2Var2;
                }
                dm5 dm5Var = dm5.b;
                kz2 kz2Var = (kz2) minusKey.get(dm5Var);
                if (kz2Var == null) {
                    uo2Var = new uo2(fz2Var2, minusKey);
                } else {
                    hz2 minusKey2 = minusKey.minusKey(dm5Var);
                    if (minusKey2 == z54Var) {
                        return new uo2(kz2Var, fz2Var2);
                    }
                    uo2Var = new uo2(kz2Var, new uo2(fz2Var2, minusKey2));
                }
                return uo2Var;
            case 2:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((hz2) obj).plus((fz2) obj2);
            case 4:
                return ((hz2) obj).plus((fz2) obj2);
            case 5:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                return obj;
            case 7:
                if (obj == null) {
                    return null;
                }
                wte.g();
                return null;
            default:
                return (gme) obj;
        }
    }
}
