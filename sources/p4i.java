// default package

import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class p4i {
    public static m5f a(m5f m5fVar, String[] strArr, Map map) {
        int i = 0;
        if (m5fVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (m5f) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                m5f m5fVar2 = new m5f();
                int length = strArr.length;
                while (i < length) {
                    m5fVar2.a((m5f) map.get(strArr[i]));
                    i++;
                }
                return m5fVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                m5fVar.a((m5f) map.get(strArr[0]));
                return m5fVar;
            }
            if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    m5fVar.a((m5f) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return m5fVar;
    }
}
