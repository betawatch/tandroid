// default package

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class iz2 implements ww4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ iz2(hm5 hm5Var) {
        this.a = (byte) 2;
    }

    @Override // ww4
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                fz2 fz2Var = (fz2) obj;
                if (fz2Var instanceof kz2) {
                    return (kz2) fz2Var;
                }
                return null;
            case 1:
                uz2 uz2Var = (uz2) obj;
                uz2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", uz2Var);
                return kl2.e;
            default:
                iq7 iq7Var = (iq7) obj;
                Map a = iq7Var.a();
                LinkedHashMap linkedHashMap = iq7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            ms8 ms8Var = (ms8) entry.getKey();
                            Set set = (Set) entry.getValue();
                            String c = hm5.c(System.currentTimeMillis());
                            if (set.contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    iq7Var.c(ms8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    ji6.j(obj2, "duplicate element: ");
                                }
                            } else {
                                ms8Var.getClass();
                                iq7Var.b();
                                linkedHashMap.remove(ms8Var);
                            }
                        }
                    } else {
                        ms8 ms8Var2 = hm5.c;
                        if (j == 0) {
                            ms8Var2.getClass();
                            iq7Var.b();
                            linkedHashMap.remove(ms8Var2);
                        } else {
                            iq7Var.c(ms8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public /* synthetic */ iz2(byte b) {
        this.a = b;
    }
}
