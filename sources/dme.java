// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class dme {
    public static final jz2 a(jz2 jz2Var, jz2 jz2Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) jz2Var.fold(bool, new oo2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) jz2Var2.fold(bool, new oo2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return jz2Var.plus(jz2Var2);
        }
        oo2 oo2Var = new oo2((byte) 3);
        y44 y44Var = y44.a;
        jz2 jz2Var3 = (jz2) jz2Var.fold(y44Var, oo2Var);
        Object obj = jz2Var2;
        if (booleanValue2) {
            obj = jz2Var2.fold(y44Var, new oo2((byte) 4));
        }
        return jz2Var3.plus((jz2) obj);
    }

    public static final jz2 b(rz2 rz2Var, jz2 jz2Var) {
        jz2 a = a(rz2Var.c(), jz2Var, true);
        pe3 pe3Var = dr3.a;
        return (a == pe3Var || a.get(gl2.b) != null) ? a : a.plus(pe3Var);
    }

    public static final ngc c(wy2 wy2Var, jz2 jz2Var, Object obj) {
        ngc ngcVar = null;
        if ((wy2Var instanceof tz2) && jz2Var.get(ogc.a) != null) {
            tz2 tz2Var = (tz2) wy2Var;
            while (true) {
                if ((tz2Var instanceof br3) || (tz2Var = tz2Var.getCallerFrame()) == null) {
                    break;
                }
                if (tz2Var instanceof ngc) {
                    ngcVar = (ngc) tz2Var;
                    break;
                }
            }
            if (ngcVar != null) {
                ngcVar.T(jz2Var, obj);
            }
        }
        return ngcVar;
    }
}
