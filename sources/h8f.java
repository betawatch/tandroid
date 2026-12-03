// default package

import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class h8f {
    public static occ a(occ occVar, String[] strArr, Map map) {
        int i = 0;
        if (occVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (occ) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                occ occVar2 = new occ();
                int length = strArr.length;
                while (i < length) {
                    occVar2.a((occ) map.get(strArr[i]));
                    i++;
                }
                return occVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                occVar.a((occ) map.get(strArr[0]));
                return occVar;
            }
            if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    occVar.a((occ) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return occVar;
    }
}
