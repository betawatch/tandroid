// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class mef {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gfd gfdVar = (gfd) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", gfdVar.a);
            bundle.putLong("event_timestamp", gfdVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
