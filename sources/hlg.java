// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class hlg {
    public static final b23 a(b23 b23Var, b23 b23Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) b23Var.fold(bool, new hr2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) b23Var2.fold(bool, new hr2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return b23Var.plus(b23Var2);
        }
        hr2 hr2Var = new hr2((byte) 3);
        o94 o94Var = o94.a;
        b23 b23Var3 = (b23) b23Var.fold(o94Var, hr2Var);
        Object obj = b23Var2;
        if (booleanValue2) {
            obj = b23Var2.fold(o94Var, new hr2((byte) 4));
        }
        return b23Var3.plus((b23) obj);
    }

    public static final b23 b(j23 j23Var, b23 b23Var) {
        b23 a = a(j23Var.c(), b23Var, true);
        ci3 ci3Var = qv3.a;
        return (a == ci3Var || a.get(qr5.a) != null) ? a : a.plus(ci3Var);
    }

    public static final wbe c(o13 o13Var, b23 b23Var, Object obj) {
        wbe wbeVar = null;
        if ((o13Var instanceof l23) && b23Var.get(xbe.a) != null) {
            l23 l23Var = (l23) o13Var;
            while (true) {
                if ((l23Var instanceof ov3) || (l23Var = l23Var.getCallerFrame()) == null) {
                    break;
                }
                if (l23Var instanceof wbe) {
                    wbeVar = (wbe) l23Var;
                    break;
                }
            }
            if (wbeVar != null) {
                wbeVar.T(b23Var, obj);
            }
        }
        return wbeVar;
    }
}
