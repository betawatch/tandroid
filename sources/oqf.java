// default package

import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class oqf {
    public static xrc a(xrc xrcVar, String[] strArr, Map map) {
        int i = 0;
        if (xrcVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (xrc) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                xrc xrcVar2 = new xrc();
                int length = strArr.length;
                while (i < length) {
                    xrcVar2.a((xrc) map.get(strArr[i]));
                    i++;
                }
                return xrcVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                xrcVar.a((xrc) map.get(strArr[0]));
                return xrcVar;
            }
            if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    xrcVar.a((xrc) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return xrcVar;
    }
}
