// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class s6i {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            d6g d6gVar = (d6g) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", d6gVar.a);
            bundle.putLong("event_timestamp", d6gVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
