// default package

import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class h8f {
    public static pcc a(pcc pccVar, String[] strArr, Map map) {
        int i = 0;
        if (pccVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (pcc) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                pcc pccVar2 = new pcc();
                int length = strArr.length;
                while (i < length) {
                    pccVar2.a((pcc) map.get(strArr[i]));
                    i++;
                }
                return pccVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                pccVar.a((pcc) map.get(strArr[0]));
                return pccVar;
            }
            if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    pccVar.a((pcc) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return pccVar;
    }
}
