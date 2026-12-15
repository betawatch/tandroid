// default package

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class e03 implements tv4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ e03(em5 em5Var) {
        this.a = (byte) 2;
    }

    @Override // tv4
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                b03 b03Var = (b03) obj;
                if (b03Var instanceof g03) {
                    return (g03) b03Var;
                }
                return null;
            case 1:
                q03 q03Var = (q03) obj;
                q03Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", q03Var);
                return uuf.e;
            default:
                eq7 eq7Var = (eq7) obj;
                Map a = eq7Var.a();
                LinkedHashMap linkedHashMap = eq7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            us8 us8Var = (us8) entry.getKey();
                            Set set = (Set) entry.getValue();
                            String c = em5.c(System.currentTimeMillis());
                            if (set.contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    eq7Var.c(us8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    hi6.i(obj2, "duplicate element: ");
                                }
                            } else {
                                us8Var.getClass();
                                eq7Var.b();
                                linkedHashMap.remove(us8Var);
                            }
                        }
                    } else {
                        us8 us8Var2 = em5.c;
                        if (j == 0) {
                            us8Var2.getClass();
                            eq7Var.b();
                            linkedHashMap.remove(us8Var2);
                        } else {
                            eq7Var.c(us8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public /* synthetic */ e03(byte b) {
        this.a = b;
    }
}
