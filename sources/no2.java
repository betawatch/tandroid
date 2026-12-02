// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class no2 implements av4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ no2(byte b) {
        this.a = b;
    }

    @Override // av4
    public final Object invoke(Object obj, Object obj2) {
        oo2 oo2Var;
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
                x44 x44Var = x44.a;
                if (minusKey == x44Var) {
                    return hz2Var2;
                }
                gl2 gl2Var = gl2.b;
                mz2 mz2Var = (mz2) minusKey.get(gl2Var);
                if (mz2Var == null) {
                    oo2Var = new oo2(hz2Var2, minusKey);
                } else {
                    jz2 minusKey2 = minusKey.minusKey(gl2Var);
                    if (minusKey2 == x44Var) {
                        return new oo2(mz2Var, hz2Var2);
                    }
                    oo2Var = new oo2(mz2Var, new oo2(hz2Var2, minusKey2));
                }
                return oo2Var;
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
                rkc.c();
                return null;
            default:
                return (cxb) obj;
        }
    }
}
