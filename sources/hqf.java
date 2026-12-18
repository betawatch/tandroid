// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class hqf {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fqd fqdVar = (fqd) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", fqdVar.a);
            bundle.putLong("event_timestamp", fqdVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
