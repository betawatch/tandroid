// default package

/* loaded from: classes.dex */
public final class bsg {
    public static org a(Object obj, Object obj2) {
        org orgVar = (org) obj;
        org orgVar2 = (org) obj2;
        if (!orgVar2.isEmpty()) {
            if (!orgVar.a) {
                if (orgVar.isEmpty()) {
                    orgVar = new org();
                } else {
                    org orgVar3 = new org(orgVar);
                    orgVar3.a = true;
                    orgVar = orgVar3;
                }
            }
            orgVar.b();
            if (!orgVar2.isEmpty()) {
                orgVar.putAll(orgVar2);
            }
        }
        return orgVar;
    }
}
