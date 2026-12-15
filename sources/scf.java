// default package

import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class scf {
    public static sgc a(sgc sgcVar, String[] strArr, Map map) {
        int i = 0;
        if (sgcVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (sgc) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                sgc sgcVar2 = new sgc();
                int length = strArr.length;
                while (i < length) {
                    sgcVar2.a((sgc) map.get(strArr[i]));
                    i++;
                }
                return sgcVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                sgcVar.a((sgc) map.get(strArr[0]));
                return sgcVar;
            }
            if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    sgcVar.a((sgc) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return sgcVar;
    }
}
