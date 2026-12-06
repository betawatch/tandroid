// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class hcf {
    public static acf a;

    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            cdd cddVar = (cdd) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", cddVar.a);
            bundle.putLong("event_timestamp", cddVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }

    public static synchronized waf b(j9f j9fVar) {
        waf wafVar;
        synchronized (hcf.class) {
            acf acfVar = a;
            if (acfVar == null) {
                acfVar = new acf((byte) 0);
                a = acfVar;
            }
            wafVar = (waf) acfVar.c(j9fVar);
        }
        return wafVar;
    }
}
