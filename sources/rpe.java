// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class rpe {
    public static void a(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            fs2 fs2Var = (fs2) obj;
            a83 a83Var = new a83(fs2Var);
            for (r89 r89Var : fs2Var.b) {
                boolean z = fs2Var.e;
                b83 b83Var = new b83(r89Var, z);
                if (!hashMap.containsKey(b83Var)) {
                    hashMap.put(b83Var, new HashSet());
                }
                Set set = (Set) hashMap.get(b83Var);
                if (!set.isEmpty() && !z) {
                    throw new IllegalArgumentException("Multiple components provide " + r89Var + ".");
                }
                set.add(a83Var);
            }
        }
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            for (a83 a83Var2 : (Set) it.next()) {
                for (ah3 ah3Var : a83Var2.a.c) {
                    if (ah3Var.c == 0) {
                        Set<a83> set2 = (Set) hashMap.get(new b83(ah3Var.a, ah3Var.b == 2));
                        if (set2 != null) {
                            for (a83 a83Var3 : set2) {
                                a83Var2.b.add(a83Var3);
                                a83Var3.c.add(a83Var2);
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
            a83 a83Var4 = (a83) it3.next();
            if (a83Var4.c.isEmpty()) {
                hashSet2.add(a83Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            a83 a83Var5 = (a83) hashSet2.iterator().next();
            hashSet2.remove(a83Var5);
            i++;
            Iterator it4 = a83Var5.b.iterator();
            while (it4.hasNext()) {
                a83 a83Var6 = (a83) it4.next();
                a83Var6.c.remove(a83Var5);
                if (a83Var6.c.isEmpty()) {
                    hashSet2.add(a83Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            a83 a83Var7 = (a83) it5.next();
            if (!a83Var7.c.isEmpty() && !a83Var7.b.isEmpty()) {
                arrayList2.add(a83Var7.a);
            }
        }
        throw new bh3("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
