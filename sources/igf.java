// default package

import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class igf {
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
