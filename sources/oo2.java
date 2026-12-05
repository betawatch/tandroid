// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class oo2 implements jv4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ oo2(byte b) {
        this.a = b;
    }

    @Override // jv4
    public final Object invoke(Object obj, Object obj2) {
        po2 po2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                hz2 hz2Var = (hz2) obj2;
                str.getClass();
                hz2Var.getClass();
                if (str.length() == 0) {
                    return hz2Var.toString();
                }
                return str + ", " + hz2Var;
            case 1:
                jz2 jz2Var = (jz2) obj;
                hz2 hz2Var2 = (hz2) obj2;
                jz2Var.getClass();
                hz2Var2.getClass();
                jz2 minusKey = jz2Var.minusKey(hz2Var2.getKey());
                y44 y44Var = y44.a;
                if (minusKey == y44Var) {
                    return hz2Var2;
                }
                gl2 gl2Var = gl2.b;
                mz2 mz2Var = (mz2) minusKey.get(gl2Var);
                if (mz2Var == null) {
                    po2Var = new po2(hz2Var2, minusKey);
                } else {
                    jz2 minusKey2 = minusKey.minusKey(gl2Var);
                    if (minusKey2 == y44Var) {
                        return new po2(mz2Var, hz2Var2);
                    }
                    po2Var = new po2(mz2Var, new po2(hz2Var2, minusKey2));
                }
                return po2Var;
            case 2:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((jz2) obj).plus((hz2) obj2);
            case 4:
                return ((jz2) obj).plus((hz2) obj2);
            case 5:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                return obj;
            case 7:
                if (obj == null) {
                    return null;
                }
                ucc.d();
                return null;
            default:
                return (syb) obj;
        }
    }
}
