// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class jaf {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hbd hbdVar = (hbd) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", hbdVar.a);
            bundle.putLong("event_timestamp", hbdVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
