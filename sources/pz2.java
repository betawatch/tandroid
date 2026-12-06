// default package

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class pz2 implements av4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ pz2(dk5 dk5Var) {
        this.a = (byte) 2;
    }

    @Override // av4
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                mz2 mz2Var = (mz2) obj;
                if (mz2Var instanceof rz2) {
                    return (rz2) mz2Var;
                }
                return null;
            case 1:
                b03 b03Var = (b03) obj;
                b03Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", b03Var);
                return esf.e;
            default:
                ko7 ko7Var = (ko7) obj;
                Map a = ko7Var.a();
                LinkedHashMap linkedHashMap = ko7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            vq8 vq8Var = (vq8) entry.getKey();
                            Set set = (Set) entry.getValue();
                            String c = dk5.c(System.currentTimeMillis());
                            if (set.contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    ko7Var.c(vq8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    eg6.h(obj2, "duplicate element: ");
                                }
                            } else {
                                vq8Var.getClass();
                                ko7Var.b();
                                linkedHashMap.remove(vq8Var);
                            }
                        }
                    } else {
                        vq8 vq8Var2 = dk5.c;
                        if (j == 0) {
                            vq8Var2.getClass();
                            ko7Var.b();
                            linkedHashMap.remove(vq8Var2);
                        } else {
                            ko7Var.c(vq8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public /* synthetic */ pz2(byte b) {
        this.a = b;
    }
}
