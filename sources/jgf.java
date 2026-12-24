// default package

import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class jgf {
    public static rjc a(rjc rjcVar, String[] strArr, Map map) {
        int i = 0;
        if (rjcVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (rjc) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                rjc rjcVar2 = new rjc();
                int length = strArr.length;
                while (i < length) {
                    rjcVar2.a((rjc) map.get(strArr[i]));
                    i++;
                }
                return rjcVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                rjcVar.a((rjc) map.get(strArr[0]));
                return rjcVar;
            }
            if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    rjcVar.a((rjc) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return rjcVar;
    }
}
