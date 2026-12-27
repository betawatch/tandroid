// default package

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class d23 implements w05 {
    public final /* synthetic */ byte a;

    public /* synthetic */ d23(wr5 wr5Var) {
        this.a = (byte) 2;
    }

    @Override // w05
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                a23 a23Var = (a23) obj;
                if (a23Var instanceof f23) {
                    return (f23) a23Var;
                }
                return null;
            case 1:
                p23 p23Var = (p23) obj;
                p23Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", p23Var);
                return zn2.e;
            default:
                mx7 mx7Var = (mx7) obj;
                Map a = mx7Var.a();
                LinkedHashMap linkedHashMap = mx7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            x09 x09Var = (x09) entry.getKey();
                            Set set = (Set) entry.getValue();
                            String c = wr5.c(System.currentTimeMillis());
                            if (set.contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    mx7Var.c(x09Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    po6.i(obj2, "duplicate element: ");
                                }
                            } else {
                                x09Var.getClass();
                                mx7Var.b();
                                linkedHashMap.remove(x09Var);
                            }
                        }
                    } else {
                        x09 x09Var2 = wr5.c;
                        if (j == 0) {
                            x09Var2.getClass();
                            mx7Var.b();
                            linkedHashMap.remove(x09Var2);
                        } else {
                            mx7Var.c(x09Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public /* synthetic */ d23(byte b) {
        this.a = b;
    }
}
