// default package

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class l23 implements c15 {
    public final /* synthetic */ byte a;

    public /* synthetic */ l23(fs5 fs5Var) {
        this.a = (byte) 2;
    }

    @Override // c15
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                i23 i23Var = (i23) obj;
                if (i23Var instanceof n23) {
                    return (n23) i23Var;
                }
                return null;
            case 1:
                x23 x23Var = (x23) obj;
                x23Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", x23Var);
                return ho2.e;
            default:
                qx7 qx7Var = (qx7) obj;
                Map a = qx7Var.a();
                LinkedHashMap linkedHashMap = qx7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            a19 a19Var = (a19) entry.getKey();
                            Set set = (Set) entry.getValue();
                            String c = fs5.c(System.currentTimeMillis());
                            if (set.contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    qx7Var.c(a19Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    wo6.i(obj2, "duplicate element: ");
                                }
                            } else {
                                a19Var.getClass();
                                qx7Var.b();
                                linkedHashMap.remove(a19Var);
                            }
                        }
                    } else {
                        a19 a19Var2 = fs5.c;
                        if (j == 0) {
                            a19Var2.getClass();
                            qx7Var.b();
                            linkedHashMap.remove(a19Var2);
                        } else {
                            qx7Var.c(a19Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public /* synthetic */ l23(byte b) {
        this.a = b;
    }
}
