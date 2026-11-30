// default package

import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class j4f {
    public static h9c a(h9c h9cVar, String[] strArr, Map map) {
        int i = 0;
        if (h9cVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (h9c) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                h9c h9cVar2 = new h9c();
                int length = strArr.length;
                while (i < length) {
                    h9cVar2.a((h9c) map.get(strArr[i]));
                    i++;
                }
                return h9cVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                h9cVar.a((h9c) map.get(strArr[0]));
                return h9cVar;
            }
            if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    h9cVar.a((h9c) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return h9cVar;
    }
}
