// default package

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class an {
    public HashMap a;
    public HashMap b;
    public HashSet c;
    public b1 d;
    public final int e;

    public an(int i) {
        this.e = i;
    }

    public static boolean a() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            return true;
        }
        boolean z = i21.a;
        xc4.e("EmojiDocumentFetcher", new IllegalStateException("Wrong thread"));
        return false;
    }

    public final void b(long j, bn bnVar) {
        dsb dsbVar;
        if (j != 0) {
            synchronized (this) {
                HashMap hashMap = this.a;
                if (hashMap != null && (dsbVar = (dsb) hashMap.get(Long.valueOf(j))) != null) {
                    if (bnVar != null) {
                        bnVar.a(dsbVar);
                    }
                    return;
                }
                if (a()) {
                    HashMap hashMap2 = this.b;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        this.b = hashMap2;
                    }
                    ArrayList arrayList = (ArrayList) hashMap2.get(Long.valueOf(j));
                    if (arrayList != null) {
                        arrayList.add(bnVar);
                        return;
                    }
                    ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(bnVar);
                    this.b.put(Long.valueOf(j), arrayList2);
                    HashSet hashSet = this.c;
                    if (hashSet == null) {
                        hashSet = new HashSet();
                        this.c = hashSet;
                    }
                    hashSet.add(Long.valueOf(j));
                    if (this.d != null) {
                        return;
                    }
                    b1 b1Var = new b1(this, (byte) 18);
                    this.d = b1Var;
                    pm.h3(b1Var);
                }
            }
        }
    }

    public final a5c c(long j) {
        synchronized (this) {
            HashMap hashMap = this.a;
            if (hashMap == null) {
                return null;
            }
            dsb dsbVar = (dsb) hashMap.get(Long.valueOf(j));
            if (dsbVar == null) {
                return null;
            }
            return n57.n1(dsbVar);
        }
    }

    public final void d(ArrayList arrayList) {
        ArrayList arrayList2;
        if (a()) {
            en.v();
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) instanceof dsb) {
                    dsb dsbVar = (dsb) arrayList.get(i);
                    e(dsbVar);
                    HashMap hashMap = this.b;
                    if (hashMap != null && (arrayList2 = (ArrayList) hashMap.remove(Long.valueOf(dsbVar.id))) != null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            bn bnVar = (bn) arrayList2.get(i2);
                            if (bnVar != null) {
                                bnVar.a(dsbVar);
                            }
                        }
                        arrayList2.clear();
                    }
                }
            }
        }
    }

    public final void e(dsb dsbVar) {
        if (dsbVar == null) {
            return;
        }
        synchronized (this) {
            HashMap hashMap = this.a;
            if (hashMap == null) {
                hashMap = new HashMap();
                this.a = hashMap;
            }
            hashMap.put(Long.valueOf(dsbVar.id), dsbVar);
        }
    }

    public final void f(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        synchronized (this) {
            if (this.a == null) {
                this.a = new HashMap();
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                dsb dsbVar = (dsb) obj;
                this.a.put(Long.valueOf(dsbVar.id), dsbVar);
            }
        }
    }
}
