// default package

import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class m8h {
    public static p9e a(p9e p9eVar, String[] strArr, Map map) {
        int i = 0;
        if (p9eVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (p9e) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                p9e p9eVar2 = new p9e();
                int length = strArr.length;
                while (i < length) {
                    p9eVar2.a((p9e) map.get(strArr[i]));
                    i++;
                }
                return p9eVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                p9eVar.a((p9e) map.get(strArr[0]));
                return p9eVar;
            }
            if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    p9eVar.a((p9e) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return p9eVar;
    }
}
