// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
