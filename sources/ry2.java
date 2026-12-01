// default package

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ry2 implements tt4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ry2(ui5 ui5Var) {
        this.a = (byte) 2;
    }

    @Override // tt4
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                oy2 oy2Var = (oy2) obj;
                if (oy2Var instanceof ty2) {
                    return (ty2) oy2Var;
                }
                return null;
            case 1:
                dz2 dz2Var = (dz2) obj;
                dz2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", dz2Var);
                return jpf.e;
            default:
                dn7 dn7Var = (dn7) obj;
                Map a = dn7Var.a();
                LinkedHashMap linkedHashMap = dn7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            po8 po8Var = (po8) entry.getKey();
                            Set set = (Set) entry.getValue();
                            String c = ui5.c(System.currentTimeMillis());
                            if (set.contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    dn7Var.c(po8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    ue6.h(obj2, "duplicate element: ");
                                }
                            } else {
                                po8Var.getClass();
                                dn7Var.b();
                                linkedHashMap.remove(po8Var);
                            }
                        }
                    } else {
                        po8 po8Var2 = ui5.c;
                        if (j == 0) {
                            po8Var2.getClass();
                            dn7Var.b();
                            linkedHashMap.remove(po8Var2);
                        } else {
                            dn7Var.c(po8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public /* synthetic */ ry2(byte b) {
        this.a = b;
    }
}
