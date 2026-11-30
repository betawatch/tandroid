// default package

import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class e6f {
    public static oac a(oac oacVar, String[] strArr, Map map) {
        int i = 0;
        if (oacVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (oac) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                oac oacVar2 = new oac();
                int length = strArr.length;
                while (i < length) {
                    oacVar2.a((oac) map.get(strArr[i]));
                    i++;
                }
                return oacVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                oacVar.a((oac) map.get(strArr[0]));
                return oacVar;
            }
            if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    oacVar.a((oac) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return oacVar;
    }
}
