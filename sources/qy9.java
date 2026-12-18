// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class qy9 {
    public String a;
    public boolean b;
    public String c;
    public HashMap d;
    public final ArrayList e = new ArrayList();

    public final String a(String str) {
        HashMap hashMap = this.d;
        if (hashMap == null) {
            return null;
        }
        return (String) hashMap.get(str);
    }

    public final boolean b(String str) {
        HashMap hashMap = this.d;
        return hashMap != null && hashMap.containsKey(str);
    }
}
