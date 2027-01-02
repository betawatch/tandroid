// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class km2 implements bt4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ km2(byte b) {
        this.a = b;
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        lm2 lm2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                sw2 sw2Var = (sw2) obj2;
                str.getClass();
                sw2Var.getClass();
                if (str.length() == 0) {
                    return sw2Var.toString();
                }
                return str + ", " + sw2Var;
            case 1:
                uw2 uw2Var = (uw2) obj;
                sw2 sw2Var2 = (sw2) obj2;
                uw2Var.getClass();
                sw2Var2.getClass();
                uw2 minusKey = uw2Var.minusKey(sw2Var2.getKey());
                j24 j24Var = j24.a;
                if (minusKey == j24Var) {
                    return sw2Var2;
                }
                fh5 fh5Var = fh5.b;
                xw2 xw2Var = (xw2) minusKey.get(fh5Var);
                if (xw2Var == null) {
                    lm2Var = new lm2(sw2Var2, minusKey);
                } else {
                    uw2 minusKey2 = minusKey.minusKey(fh5Var);
                    if (minusKey2 == j24Var) {
                        return new lm2(xw2Var, sw2Var2);
                    }
                    lm2Var = new lm2(xw2Var, new lm2(sw2Var2, minusKey2));
                }
                return lm2Var;
            case 2:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((uw2) obj).plus((sw2) obj2);
            case 4:
                return ((uw2) obj).plus((sw2) obj2);
            case 5:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                return obj;
            case 7:
                if (obj == null) {
                    return null;
                }
                o7f.e();
                return null;
            default:
                return (eye) obj;
        }
    }
}
