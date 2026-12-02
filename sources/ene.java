// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class ene {
    public static void a(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            vr2 vr2Var = (vr2) obj;
            q73 q73Var = new q73(vr2Var);
            for (t59 t59Var : vr2Var.b) {
                boolean z = vr2Var.e;
                r73 r73Var = new r73(t59Var, z);
                if (!hashMap.containsKey(r73Var)) {
                    hashMap.put(r73Var, new HashSet());
                }
                Set set = (Set) hashMap.get(r73Var);
                if (!set.isEmpty() && !z) {
                    throw new IllegalArgumentException("Multiple components provide " + t59Var + ".");
                }
                set.add(q73Var);
            }
        }
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            for (q73 q73Var2 : (Set) it.next()) {
                for (pg3 pg3Var : q73Var2.a.c) {
                    if (pg3Var.c == 0) {
                        Set<q73> set2 = (Set) hashMap.get(new r73(pg3Var.a, pg3Var.b == 2));
                        if (set2 != null) {
                            for (q73 q73Var3 : set2) {
                                q73Var2.b.add(q73Var3);
                                q73Var3.c.add(q73Var2);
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
            q73 q73Var4 = (q73) it3.next();
            if (q73Var4.c.isEmpty()) {
                hashSet2.add(q73Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            q73 q73Var5 = (q73) hashSet2.iterator().next();
            hashSet2.remove(q73Var5);
            i++;
            Iterator it4 = q73Var5.b.iterator();
            while (it4.hasNext()) {
                q73 q73Var6 = (q73) it4.next();
                q73Var6.c.remove(q73Var5);
                if (q73Var6.c.isEmpty()) {
                    hashSet2.add(q73Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            q73 q73Var7 = (q73) it5.next();
            if (!q73Var7.c.isEmpty() && !q73Var7.b.isEmpty()) {
                arrayList2.add(q73Var7.a);
            }
        }
        throw new qg3("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
