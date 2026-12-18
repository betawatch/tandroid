// default package

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j13 implements xz4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ j13(yq5 yq5Var) {
        this.a = (byte) 2;
    }

    @Override // xz4
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                g13 g13Var = (g13) obj;
                if (g13Var instanceof l13) {
                    return (l13) g13Var;
                }
                return null;
            case 1:
                v13 v13Var = (v13) obj;
                v13Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", v13Var);
                return en2.e;
            default:
                fw7 fw7Var = (fw7) obj;
                Map a = fw7Var.a();
                LinkedHashMap linkedHashMap = fw7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            nz8 nz8Var = (nz8) entry.getKey();
                            Set set = (Set) entry.getValue();
                            String c = yq5.c(System.currentTimeMillis());
                            if (set.contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    fw7Var.c(nz8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    nn6.j(obj2, "duplicate element: ");
                                }
                            } else {
                                nz8Var.getClass();
                                fw7Var.b();
                                linkedHashMap.remove(nz8Var);
                            }
                        }
                    } else {
                        nz8 nz8Var2 = yq5.c;
                        if (j == 0) {
                            nz8Var2.getClass();
                            fw7Var.b();
                            linkedHashMap.remove(nz8Var2);
                        } else {
                            fw7Var.c(nz8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public /* synthetic */ j13(byte b) {
        this.a = b;
    }
}
