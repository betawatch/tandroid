// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class agh {
    public static void a(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            bs2 bs2Var = (bs2) obj;
            r73 r73Var = new r73(bs2Var);
            for (z89 z89Var : bs2Var.b) {
                boolean z = bs2Var.e;
                s73 s73Var = new s73(z89Var, z);
                if (!hashMap.containsKey(s73Var)) {
                    hashMap.put(s73Var, new HashSet());
                }
                Set set = (Set) hashMap.get(s73Var);
                if (!set.isEmpty() && !z) {
                    throw new IllegalArgumentException("Multiple components provide " + z89Var + ".");
                }
                set.add(r73Var);
            }
        }
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            for (r73 r73Var2 : (Set) it.next()) {
                for (bi3 bi3Var : r73Var2.a.c) {
                    if (bi3Var.c == 0) {
                        Set<r73> set2 = (Set) hashMap.get(new s73(bi3Var.a, bi3Var.b == 2));
                        if (set2 != null) {
                            for (r73 r73Var3 : set2) {
                                r73Var2.b.add(r73Var3);
                                r73Var3.c.add(r73Var2);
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
            r73 r73Var4 = (r73) it3.next();
            if (r73Var4.c.isEmpty()) {
                hashSet2.add(r73Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            r73 r73Var5 = (r73) hashSet2.iterator().next();
            hashSet2.remove(r73Var5);
            i++;
            Iterator it4 = r73Var5.b.iterator();
            while (it4.hasNext()) {
                r73 r73Var6 = (r73) it4.next();
                r73Var6.c.remove(r73Var5);
                if (r73Var6.c.isEmpty()) {
                    hashSet2.add(r73Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            r73 r73Var7 = (r73) it5.next();
            if (!r73Var7.c.isEmpty() && !r73Var7.b.isEmpty()) {
                arrayList2.add(r73Var7.a);
            }
        }
        throw new ci3("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
