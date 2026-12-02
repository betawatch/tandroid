// default package

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class kz2 implements mu4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ kz2(oj5 oj5Var) {
        this.a = (byte) 2;
    }

    @Override // mu4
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
                return kqf.e;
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
                            String c = oj5.c(System.currentTimeMillis());
                            if (set.contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    tn7Var.c(fp8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    of6.h(obj2, "duplicate element: ");
                                }
                            } else {
                                fp8Var.getClass();
                                tn7Var.b();
                                linkedHashMap.remove(fp8Var);
                            }
                        }
                    } else {
                        fp8 fp8Var2 = oj5.c;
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

    public /* synthetic */ kz2(byte b) {
        this.a = b;
    }
}
