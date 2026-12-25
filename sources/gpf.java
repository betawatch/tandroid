// default package

import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class gpf {
    public static oqc a(oqc oqcVar, String[] strArr, Map map) {
        int i = 0;
        if (oqcVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (oqc) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                oqc oqcVar2 = new oqc();
                int length = strArr.length;
                while (i < length) {
                    oqcVar2.a((oqc) map.get(strArr[i]));
                    i++;
                }
                return oqcVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                oqcVar.a((oqc) map.get(strArr[0]));
                return oqcVar;
            }
            if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    oqcVar.a((oqc) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return oqcVar;
    }
}
