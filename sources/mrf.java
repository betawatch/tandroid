// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class mrf {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            krd krdVar = (krd) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", krdVar.a);
            bundle.putLong("event_timestamp", krdVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
