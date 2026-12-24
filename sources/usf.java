// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class usf {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            tsd tsdVar = (tsd) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", tsdVar.a);
            bundle.putLong("event_timestamp", tsdVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
