// default package

import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class fbf {
    public static efc a(efc efcVar, String[] strArr, Map map) {
        int i = 0;
        if (efcVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (efc) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                efc efcVar2 = new efc();
                int length = strArr.length;
                while (i < length) {
                    efcVar2.a((efc) map.get(strArr[i]));
                    i++;
                }
                return efcVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                efcVar.a((efc) map.get(strArr[0]));
                return efcVar;
            }
            if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    efcVar.a((efc) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return efcVar;
    }
}
