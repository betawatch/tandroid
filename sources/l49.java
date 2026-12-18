// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class l49 implements m83 {
    public final ArrayList a;

    public l49(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new k49(optJSONObject));
                }
            }
        }
        this.a = arrayList;
    }

    @Override // m83
    public final long a(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((n83) arrayList.get(0)).b) {
            return ((n83) arrayList.get(0)).b;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((n83) arrayList.get(i)).b;
            if (j < j2) {
                long j3 = ((n83) arrayList.get(i - 1)).d;
                return (j3 == -9223372036854775807L || j3 <= j || j3 >= j2) ? j2 : j3;
            }
        }
        long j4 = ((n83) kcf.c(arrayList)).d;
        if (j4 == -9223372036854775807L || j >= j4) {
            return Long.MIN_VALUE;
        }
        return j4;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // m83
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(n83 n83Var, long j) {
        boolean z;
        int size;
        long j2 = n83Var.b;
        nif.f(j2 != -9223372036854775807L);
        if (j2 <= j) {
            long j3 = n83Var.d;
            if (j3 == -9223372036854775807L || j < j3) {
                z = true;
                ArrayList arrayList = this.a;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (j2 >= ((n83) arrayList.get(size)).b) {
                        arrayList.add(size + 1, n83Var);
                        return z;
                    }
                    if (((n83) arrayList.get(size)).b <= j) {
                        z = false;
                    }
                }
                arrayList.add(0, n83Var);
                return z;
            }
        }
        z = false;
        ArrayList arrayList2 = this.a;
        while (size >= 0) {
        }
        arrayList2.add(0, n83Var);
        return z;
    }

    @Override // m83
    public final uz5 c(long j) {
        int f = f(j);
        if (f == 0) {
            xu4 xu4Var = uz5.b;
            return hp9.e;
        }
        n83 n83Var = (n83) this.a.get(f - 1);
        long j2 = n83Var.d;
        if (j2 == -9223372036854775807L || j < j2) {
            return n83Var.a;
        }
        xu4 xu4Var2 = uz5.b;
        return hp9.e;
    }

    @Override // m83
    public final void clear() {
        this.a.clear();
    }

    @Override // m83
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty() || j < ((n83) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((n83) arrayList.get(i)).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                n83 n83Var = (n83) arrayList.get(i - 1);
                long j3 = n83Var.d;
                return (j3 == -9223372036854775807L || j3 > j) ? n83Var.b : j3;
            }
        }
        n83 n83Var2 = (n83) kcf.c(arrayList);
        long j4 = n83Var2.d;
        return (j4 == -9223372036854775807L || j < j4) ? n83Var2.b : j4;
    }

    @Override // m83
    public final void e(long j) {
        int f = f(j);
        if (f == 0) {
            return;
        }
        ArrayList arrayList = this.a;
        long j2 = ((n83) arrayList.get(f - 1)).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            f--;
        }
        arrayList.subList(0, f).clear();
    }

    public final int f(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return arrayList.size();
            }
            if (j < ((n83) arrayList.get(i)).b) {
                return i;
            }
            i++;
        }
    }

    public final synchronized List g() {
        return DesugarCollections.unmodifiableList(new ArrayList(this.a));
    }

    public l49(byte b) {
        switch (b) {
            case 2:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    public l49(ArrayList arrayList) {
        this.a = arrayList;
    }
}
