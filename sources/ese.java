// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class ese {
    public static final a03 a(a03 a03Var, a03 a03Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) a03Var.fold(bool, new hp2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) a03Var2.fold(bool, new hp2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return a03Var.plus(a03Var2);
        }
        hp2 hp2Var = new hp2((byte) 3);
        t54 t54Var = t54.a;
        a03 a03Var3 = (a03) a03Var.fold(t54Var, hp2Var);
        Object obj = a03Var2;
        if (booleanValue2) {
            obj = a03Var2.fold(t54Var, new hp2((byte) 4));
        }
        return a03Var3.plus((a03) obj);
    }

    public static final a03 b(i03 i03Var, a03 a03Var) {
        a03 a = a(i03Var.c(), a03Var, true);
        if3 if3Var = es3.a;
        return (a == if3Var || a.get(bm2.b) != null) ? a : a.plus(if3Var);
    }

    public static final vlc c(nz2 nz2Var, a03 a03Var, Object obj) {
        vlc vlcVar = null;
        if ((nz2Var instanceof k03) && a03Var.get(wlc.a) != null) {
            k03 k03Var = (k03) nz2Var;
            while (true) {
                if ((k03Var instanceof cs3) || (k03Var = k03Var.getCallerFrame()) == null) {
                    break;
                }
                if (k03Var instanceof vlc) {
                    vlcVar = (vlc) k03Var;
                    break;
                }
            }
            if (vlcVar != null) {
                vlcVar.T(a03Var, obj);
            }
        }
        return vlcVar;
    }
}
