// default package

import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class i7f {
    public static tbc a(tbc tbcVar, String[] strArr, Map map) {
        int i = 0;
        if (tbcVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (tbc) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                tbc tbcVar2 = new tbc();
                int length = strArr.length;
                while (i < length) {
                    tbcVar2.a((tbc) map.get(strArr[i]));
                    i++;
                }
                return tbcVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                tbcVar.a((tbc) map.get(strArr[0]));
                return tbcVar;
            }
            if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    tbcVar.a((tbc) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return tbcVar;
    }
}
