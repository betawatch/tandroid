// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class c44 extends qg2 {
    public final void Q(int i, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, int i2) {
        xj6 xj6Var = (xj6) this.d;
        xj6 xj6Var2 = (xj6) this.c;
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            lgc b = d44.b((xub) obj);
            n57 n57Var = new n57(i, (a9c) b, (AbstractMap) concurrentHashMap, (AbstractMap) concurrentHashMap2, true, true);
            long E0 = n57.E0(b);
            if (i2 != 0) {
                b.edit_date = i2;
                b.flags |= 32768;
            }
            wnd wndVar = (wnd) xj6Var2.f(E0);
            if (wndVar == null) {
                wndVar = new wnd();
                xj6Var2.k(E0, wndVar);
            }
            wndVar.messages.add(b);
            ArrayList arrayList2 = (ArrayList) xj6Var.f(E0);
            if (arrayList2 == null) {
                arrayList2 = tm6.t(xj6Var, E0);
            }
            arrayList2.add(n57Var);
        }
    }
}
