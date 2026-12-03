// default package

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class lz2 implements nu4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ lz2(pj5 pj5Var) {
        this.a = (byte) 2;
    }

    @Override // nu4
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                iz2 iz2Var = (iz2) obj;
                if (iz2Var instanceof nz2) {
                    return (nz2) iz2Var;
                }
                return null;
            case 1:
                xz2 xz2Var = (xz2) obj;
                xz2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", xz2Var);
                return jqf.e;
            default:
                tn7 tn7Var = (tn7) obj;
                Map a = tn7Var.a();
                LinkedHashMap linkedHashMap = tn7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            fp8 fp8Var = (fp8) entry.getKey();
                            Set set = (Set) entry.getValue();
                            String c = pj5.c(System.currentTimeMillis());
                            if (set.contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    tn7Var.c(fp8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    pf6.h(obj2, "duplicate element: ");
                                }
                            } else {
                                fp8Var.getClass();
                                tn7Var.b();
                                linkedHashMap.remove(fp8Var);
                            }
                        }
                    } else {
                        fp8 fp8Var2 = pj5.c;
                        if (j == 0) {
                            fp8Var2.getClass();
                            tn7Var.b();
                            linkedHashMap.remove(fp8Var2);
                        } else {
                            tn7Var.c(fp8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public /* synthetic */ lz2(byte b) {
        this.a = b;
    }
}
