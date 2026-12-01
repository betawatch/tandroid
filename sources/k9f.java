// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class k9f {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            jad jadVar = (jad) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", jadVar.a);
            bundle.putLong("event_timestamp", jadVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
