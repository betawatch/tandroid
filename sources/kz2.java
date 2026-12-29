// default package

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class kz2 implements xw4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ kz2(jm5 jm5Var) {
        this.a = (byte) 2;
    }

    @Override // xw4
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
                return ll2.e;
            default:
                nr7 nr7Var = (nr7) obj;
                Map a = nr7Var.a();
                LinkedHashMap linkedHashMap = nr7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            eu8 eu8Var = (eu8) entry.getKey();
                            Set set = (Set) entry.getValue();
                            String c = jm5.c(System.currentTimeMillis());
                            if (set.contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    nr7Var.c(eu8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    ej6.i(obj2, "duplicate element: ");
                                }
                            } else {
                                eu8Var.getClass();
                                nr7Var.b();
                                linkedHashMap.remove(eu8Var);
                            }
                        }
                    } else {
                        eu8 eu8Var2 = jm5.c;
                        if (j == 0) {
                            eu8Var2.getClass();
                            nr7Var.b();
                            linkedHashMap.remove(eu8Var2);
                        } else {
                            nr7Var.c(eu8Var2, Long.valueOf(j));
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
