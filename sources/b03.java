// default package

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class b03 implements aw4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ b03(rm5 rm5Var) {
        this.a = (byte) 2;
    }

    @Override // aw4
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                yz2 yz2Var = (yz2) obj;
                if (yz2Var instanceof d03) {
                    return (d03) yz2Var;
                }
                return null;
            case 1:
                n03 n03Var = (n03) obj;
                n03Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", n03Var);
                return eyf.e;
            default:
                ir7 ir7Var = (ir7) obj;
                Map a = ir7Var.a();
                LinkedHashMap linkedHashMap = ir7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            mu8 mu8Var = (mu8) entry.getKey();
                            Set set = (Set) entry.getValue();
                            String c = rm5.c(System.currentTimeMillis());
                            if (set.contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    ir7Var.c(mu8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    vi6.h(obj2, "duplicate element: ");
                                }
                            } else {
                                mu8Var.getClass();
                                ir7Var.b();
                                linkedHashMap.remove(mu8Var);
                            }
                        }
                    } else {
                        mu8 mu8Var2 = rm5.c;
                        if (j == 0) {
                            mu8Var2.getClass();
                            ir7Var.b();
                            linkedHashMap.remove(mu8Var2);
                        } else {
                            ir7Var.c(mu8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public /* synthetic */ b03(byte b) {
        this.a = b;
    }
}
