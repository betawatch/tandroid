// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class sah {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            kaf kafVar = (kaf) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", kafVar.a);
            bundle.putLong("event_timestamp", kafVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
