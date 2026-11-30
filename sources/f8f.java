// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class f8f {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            f9d f9dVar = (f9d) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", f9dVar.a);
            bundle.putLong("event_timestamp", f9dVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
