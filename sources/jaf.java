// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
