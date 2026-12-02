// default package

import java.util.Map;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class j7f {
    public static wbc a(wbc wbcVar, String[] strArr, Map map) {
        int i = 0;
        if (wbcVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (wbc) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                wbc wbcVar2 = new wbc();
                int length = strArr.length;
                while (i < length) {
                    wbcVar2.a((wbc) map.get(strArr[i]));
                    i++;
                }
                return wbcVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                wbcVar.a((wbc) map.get(strArr[0]));
                return wbcVar;
            }
            if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    wbcVar.a((wbc) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return wbcVar;
    }
}
