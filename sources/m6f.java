// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class m6f {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            n7d n7dVar = (n7d) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", n7dVar.a);
            bundle.putLong("event_timestamp", n7dVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
