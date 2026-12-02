// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
