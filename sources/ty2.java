// default package

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class ty2 implements ws4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ty2(nh5 nh5Var) {
        this.a = (byte) 2;
    }

    @Override // ws4
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                qy2 qy2Var = (qy2) obj;
                if (qy2Var instanceof vy2) {
                    return (vy2) qy2Var;
                }
                return null;
            case 1:
                fz2 fz2Var = (fz2) obj;
                fz2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", fz2Var);
                return bnf.e;
            default:
                wl7 wl7Var = (wl7) obj;
                Map a = wl7Var.a();
                LinkedHashMap linkedHashMap = wl7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            lm8 lm8Var = (lm8) entry.getKey();
                            Set set = (Set) entry.getValue();
                            String c = nh5.c(System.currentTimeMillis());
                            if (set.contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    wl7Var.c(lm8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    mo6.f(obj2, "duplicate element: ");
                                }
                            } else {
                                lm8Var.getClass();
                                wl7Var.b();
                                linkedHashMap.remove(lm8Var);
                            }
                        }
                    } else {
                        lm8 lm8Var2 = nh5.c;
                        if (j == 0) {
                            lm8Var2.getClass();
                            wl7Var.b();
                            linkedHashMap.remove(lm8Var2);
                        } else {
                            wl7Var.c(lm8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public /* synthetic */ ty2(byte b) {
        this.a = b;
    }
}
