// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class upa extends wpa {
    public static List a(mpa mpaVar) {
        mpaVar.getClass();
        Iterator it = mpaVar.iterator();
        if (!it.hasNext()) {
            return r94.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return bq2.a(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
