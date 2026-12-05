// default package

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class kz2 implements vu4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ kz2(xj5 xj5Var) {
        this.a = (byte) 2;
    }

    @Override // vu4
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
                return yrf.e;
            default:
                eo7 eo7Var = (eo7) obj;
                Map a = eo7Var.a();
                LinkedHashMap linkedHashMap = eo7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            oq8 oq8Var = (oq8) entry.getKey();
                            Set set = (Set) entry.getValue();
                            String c = xj5.c(System.currentTimeMillis());
                            if (set.contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    eo7Var.c(oq8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    zf6.h(obj2, "duplicate element: ");
                                }
                            } else {
                                oq8Var.getClass();
                                eo7Var.b();
                                linkedHashMap.remove(oq8Var);
                            }
                        }
                    } else {
                        oq8 oq8Var2 = xj5.c;
                        if (j == 0) {
                            oq8Var2.getClass();
                            eo7Var.b();
                            linkedHashMap.remove(oq8Var2);
                        } else {
                            eo7Var.c(oq8Var2, Long.valueOf(j));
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
