// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class ao2 implements gu4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ao2(byte b) {
        this.a = b;
    }

    @Override // gu4
    public final Object invoke(Object obj, Object obj2) {
        bo2 bo2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                oy2 oy2Var = (oy2) obj2;
                str.getClass();
                oy2Var.getClass();
                if (str.length() == 0) {
                    return oy2Var.toString();
                }
                return str + ", " + oy2Var;
            case 1:
                qy2 qy2Var = (qy2) obj;
                oy2 oy2Var2 = (oy2) obj2;
                qy2Var.getClass();
                oy2Var2.getClass();
                qy2 minusKey = qy2Var.minusKey(oy2Var2.getKey());
                c44 c44Var = c44.a;
                if (minusKey == c44Var) {
                    return oy2Var2;
                }
                tk2 tk2Var = tk2.b;
                ty2 ty2Var = (ty2) minusKey.get(tk2Var);
                if (ty2Var == null) {
                    bo2Var = new bo2(oy2Var2, minusKey);
                } else {
                    qy2 minusKey2 = minusKey.minusKey(tk2Var);
                    if (minusKey2 == c44Var) {
                        return new bo2(ty2Var, oy2Var2);
                    }
                    bo2Var = new bo2(ty2Var, new bo2(oy2Var2, minusKey2));
                }
                return bo2Var;
            case 2:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((qy2) obj).plus((oy2) obj2);
            case 4:
                return ((qy2) obj).plus((oy2) obj2);
            case 5:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                return obj;
            case 7:
                if (obj == null) {
                    return null;
                }
                nic.d();
                return null;
            default:
                return (jwb) obj;
        }
    }
}
