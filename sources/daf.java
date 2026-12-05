// default package

import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class daf {
    public static eec a(eec eecVar, String[] strArr, Map map) {
        int i = 0;
        if (eecVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (eec) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                eec eecVar2 = new eec();
                int length = strArr.length;
                while (i < length) {
                    eecVar2.a((eec) map.get(strArr[i]));
                    i++;
                }
                return eecVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                eecVar.a((eec) map.get(strArr[0]));
                return eecVar;
            }
            if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    eecVar.a((eec) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return eecVar;
    }
}
