// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class hif {
    public static aif a;

    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            djd djdVar = (djd) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", djdVar.a);
            bundle.putLong("event_timestamp", djdVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }

    public static synchronized wgf b(kff kffVar) {
        wgf wgfVar;
        synchronized (hif.class) {
            aif aifVar = a;
            if (aifVar == null) {
                aifVar = new aif((byte) 0);
                a = aifVar;
            }
            wgfVar = (wgf) aifVar.c(kffVar);
        }
        return wgfVar;
    }
}
