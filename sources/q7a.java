// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class q7a extends s7a {
    public static List a(i7a i7aVar) {
        i7aVar.getClass();
        Iterator it = i7aVar.iterator();
        if (!it.hasNext()) {
            return m24.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return el2.a(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
