// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class uo2 implements lx4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ uo2(byte b) {
        this.a = b;
    }

    @Override // lx4
    public final Object invoke(Object obj, Object obj2) {
        vo2 vo2Var;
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
                a64 a64Var = a64.a;
                if (minusKey == a64Var) {
                    return hz2Var2;
                }
                fm5 fm5Var = fm5.b;
                mz2 mz2Var = (mz2) minusKey.get(fm5Var);
                if (mz2Var == null) {
                    vo2Var = new vo2(hz2Var2, minusKey);
                } else {
                    jz2 minusKey2 = minusKey.minusKey(fm5Var);
                    if (minusKey2 == a64Var) {
                        return new vo2(mz2Var, hz2Var2);
                    }
                    vo2Var = new vo2(mz2Var, new vo2(hz2Var2, minusKey2));
                }
                return vo2Var;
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
                cze.e();
                return null;
            default:
                return (epe) obj;
        }
    }
}
