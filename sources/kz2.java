// default package

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class kz2 implements lu4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ kz2(nj5 nj5Var) {
        this.a = (byte) 2;
    }

    @Override // lu4
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                hz2 hz2Var = (hz2) obj;
                if (hz2Var instanceof mz2) {
                    return (mz2) hz2Var;
                }
                return null;
            case 1:
                wz2 wz2Var = (wz2) obj;
                wz2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", wz2Var);
                return jqf.e;
            default:
                sn7 sn7Var = (sn7) obj;
                Map a = sn7Var.a();
                LinkedHashMap linkedHashMap = sn7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            ep8 ep8Var = (ep8) entry.getKey();
                            Set set = (Set) entry.getValue();
                            String c = nj5.c(System.currentTimeMillis());
                            if (set.contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    sn7Var.c(ep8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    nf6.h(obj2, "duplicate element: ");
                                }
                            } else {
                                ep8Var.getClass();
                                sn7Var.b();
                                linkedHashMap.remove(ep8Var);
                            }
                        }
                    } else {
                        ep8 ep8Var2 = nj5.c;
                        if (j == 0) {
                            ep8Var2.getClass();
                            sn7Var.b();
                            linkedHashMap.remove(ep8Var2);
                        } else {
                            sn7Var.c(ep8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public /* synthetic */ kz2(byte b) {
        this.a = b;
    }
}
