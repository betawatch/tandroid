// default package

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class e03 implements sv4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ e03(dm5 dm5Var) {
        this.a = (byte) 2;
    }

    @Override // sv4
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
                return suf.e;
            default:
                dq7 dq7Var = (dq7) obj;
                Map a = dq7Var.a();
                LinkedHashMap linkedHashMap = dq7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            ts8 ts8Var = (ts8) entry.getKey();
                            Set set = (Set) entry.getValue();
                            String c = dm5.c(System.currentTimeMillis());
                            if (set.contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    dq7Var.c(ts8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    gi6.i(obj2, "duplicate element: ");
                                }
                            } else {
                                ts8Var.getClass();
                                dq7Var.b();
                                linkedHashMap.remove(ts8Var);
                            }
                        }
                    } else {
                        ts8 ts8Var2 = dm5.c;
                        if (j == 0) {
                            ts8Var2.getClass();
                            dq7Var.b();
                            linkedHashMap.remove(ts8Var2);
                        } else {
                            dq7Var.c(ts8Var2, Long.valueOf(j));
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
