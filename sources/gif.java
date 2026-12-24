// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class gif {
    public static zhf a;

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

    public static synchronized vgf b(jff jffVar) {
        vgf vgfVar;
        synchronized (gif.class) {
            zhf zhfVar = a;
            if (zhfVar == null) {
                zhfVar = new zhf((byte) 0);
                a = zhfVar;
            }
            vgfVar = (vgf) zhfVar.c(jffVar);
        }
        return vgfVar;
    }
}
