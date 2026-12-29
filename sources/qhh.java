// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class qhh {
    public static final jz2 a(jz2 jz2Var, jz2 jz2Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) jz2Var.fold(bool, new uo2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) jz2Var2.fold(bool, new uo2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return jz2Var.plus(jz2Var2);
        }
        uo2 uo2Var = new uo2((byte) 3);
        a64 a64Var = a64.a;
        jz2 jz2Var3 = (jz2) jz2Var.fold(a64Var, uo2Var);
        Object obj = jz2Var2;
        if (booleanValue2) {
            obj = jz2Var2.fold(a64Var, new uo2((byte) 4));
        }
        return jz2Var3.plus((jz2) obj);
    }

    public static final jz2 b(rz2 rz2Var, jz2 jz2Var) {
        jz2 a = a(rz2Var.c(), jz2Var, true);
        kf3 kf3Var = rs3.a;
        return (a == kf3Var || a.get(fm5.b) != null) ? a : a.plus(kf3Var);
    }

    public static final r7f c(wy2 wy2Var, jz2 jz2Var, Object obj) {
        r7f r7fVar = null;
        if ((wy2Var instanceof tz2) && jz2Var.get(s7f.a) != null) {
            tz2 tz2Var = (tz2) wy2Var;
            while (true) {
                if ((tz2Var instanceof ps3) || (tz2Var = tz2Var.getCallerFrame()) == null) {
                    break;
                }
                if (tz2Var instanceof r7f) {
                    r7fVar = (r7f) tz2Var;
                    break;
                }
            }
            if (r7fVar != null) {
                r7fVar.T(jz2Var, obj);
            }
        }
        return r7fVar;
    }
}
