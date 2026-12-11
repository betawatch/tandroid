// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class tcf {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            odd oddVar = (odd) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", oddVar.a);
            bundle.putLong("event_timestamp", oddVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
