// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
