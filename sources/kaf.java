// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class kaf {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ibd ibdVar = (ibd) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", ibdVar.a);
            bundle.putLong("event_timestamp", ibdVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
