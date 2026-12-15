// default package

import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class gdf {
    public static dhc a(dhc dhcVar, String[] strArr, Map map) {
        int i = 0;
        if (dhcVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (dhc) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                dhc dhcVar2 = new dhc();
                int length = strArr.length;
                while (i < length) {
                    dhcVar2.a((dhc) map.get(strArr[i]));
                    i++;
                }
                return dhcVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                dhcVar.a((dhc) map.get(strArr[0]));
                return dhcVar;
            }
            if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    dhcVar.a((dhc) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return dhcVar;
    }
}
