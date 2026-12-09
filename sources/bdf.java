// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class bdf {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vdd vddVar = (vdd) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", vddVar.a);
            bundle.putLong("event_timestamp", vddVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
