// default package

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class c23 implements v05 {
    public final /* synthetic */ byte a;

    public /* synthetic */ c23(ur5 ur5Var) {
        this.a = (byte) 2;
    }

    @Override // v05
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                z13 z13Var = (z13) obj;
                if (z13Var instanceof e23) {
                    return (e23) z13Var;
                }
                return null;
            case 1:
                o23 o23Var = (o23) obj;
                o23Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", o23Var);
                return yn2.e;
            default:
                yw7 yw7Var = (yw7) obj;
                Map a = yw7Var.a();
                LinkedHashMap linkedHashMap = yw7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            xz8 xz8Var = (xz8) entry.getKey();
                            Set set = (Set) entry.getValue();
                            String c = ur5.c(System.currentTimeMillis());
                            if (set.contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    yw7Var.c(xz8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    no6.i(obj2, "duplicate element: ");
                                }
                            } else {
                                xz8Var.getClass();
                                yw7Var.b();
                                linkedHashMap.remove(xz8Var);
                            }
                        }
                    } else {
                        xz8 xz8Var2 = ur5.c;
                        if (j == 0) {
                            xz8Var2.getClass();
                            yw7Var.b();
                            linkedHashMap.remove(xz8Var2);
                        } else {
                            yw7Var.c(xz8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public /* synthetic */ c23(byte b) {
        this.a = b;
    }
}
