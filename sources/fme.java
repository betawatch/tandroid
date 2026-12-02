// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class fme {
    public static void a(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ir2 ir2Var = (ir2) obj;
            x63 x63Var = new x63(ir2Var);
            for (c59 c59Var : ir2Var.b) {
                boolean z = ir2Var.e;
                y63 y63Var = new y63(c59Var, z);
                if (!hashMap.containsKey(y63Var)) {
                    hashMap.put(y63Var, new HashSet());
                }
                Set set = (Set) hashMap.get(y63Var);
                if (!set.isEmpty() && !z) {
                    throw new IllegalArgumentException("Multiple components provide " + c59Var + ".");
                }
                set.add(x63Var);
            }
        }
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            for (x63 x63Var2 : (Set) it.next()) {
                for (wf3 wf3Var : x63Var2.a.c) {
                    if (wf3Var.c == 0) {
                        Set<x63> set2 = (Set) hashMap.get(new y63(wf3Var.a, wf3Var.b == 2));
                        if (set2 != null) {
                            for (x63 x63Var3 : set2) {
                                x63Var2.b.add(x63Var3);
                                x63Var3.c.add(x63Var2);
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = hashMap.values().iterator();
        while (it2.hasNext()) {
            hashSet.addAll((Set) it2.next());
        }
        HashSet hashSet2 = new HashSet();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            x63 x63Var4 = (x63) it3.next();
            if (x63Var4.c.isEmpty()) {
                hashSet2.add(x63Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            x63 x63Var5 = (x63) hashSet2.iterator().next();
            hashSet2.remove(x63Var5);
            i++;
            Iterator it4 = x63Var5.b.iterator();
            while (it4.hasNext()) {
                x63 x63Var6 = (x63) it4.next();
                x63Var6.c.remove(x63Var5);
                if (x63Var6.c.isEmpty()) {
                    hashSet2.add(x63Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            x63 x63Var7 = (x63) it5.next();
            if (!x63Var7.c.isEmpty() && !x63Var7.b.isEmpty()) {
                arrayList2.add(x63Var7.a);
            }
        }
        throw new xf3("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
