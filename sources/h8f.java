// default package

import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
