// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class j9f {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            iad iadVar = (iad) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", iadVar.a);
            bundle.putLong("event_timestamp", iadVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
