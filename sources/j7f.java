// default package

import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
