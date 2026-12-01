// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class hm4 implements u53 {
    public final ArrayList a;

    public hm4(byte b) {
        switch (b) {
            case 1:
                this.a = new ArrayList();
                break;
            case 2:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    @Override // u53
    public final long a(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((v53) arrayList.get(0)).b) {
            return ((v53) arrayList.get(0)).b;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((v53) arrayList.get(i)).b;
            if (j < j2) {
                long j3 = ((v53) arrayList.get(i - 1)).d;
                return (j3 == -9223372036854775807L || j3 <= j || j3 >= j2) ? j2 : j3;
            }
        }
        long j4 = ((v53) awe.b(arrayList)).d;
        if (j4 == -9223372036854775807L || j >= j4) {
            return Long.MIN_VALUE;
        }
        return j4;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // u53
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(v53 v53Var, long j) {
        boolean z;
        int size;
        long j2 = v53Var.b;
        y1f.f(j2 != -9223372036854775807L);
        if (j2 <= j) {
            long j3 = v53Var.d;
            if (j3 == -9223372036854775807L || j < j3) {
                z = true;
                ArrayList arrayList = this.a;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (j2 >= ((v53) arrayList.get(size)).b) {
                        arrayList.add(size + 1, v53Var);
                        return z;
                    }
                    if (((v53) arrayList.get(size)).b <= j) {
                        z = false;
                    }
                }
                arrayList.add(0, v53Var);
                return z;
            }
        }
        z = false;
        ArrayList arrayList2 = this.a;
        while (size >= 0) {
        }
        arrayList2.add(0, v53Var);
        return z;
    }

    @Override // u53
    public final or5 c(long j) {
        int f = f(j);
        if (f == 0) {
            mr5 mr5Var = or5.b;
            return de9.e;
        }
        v53 v53Var = (v53) this.a.get(f - 1);
        long j2 = v53Var.d;
        if (j2 == -9223372036854775807L || j < j2) {
            return v53Var.a;
        }
        mr5 mr5Var2 = or5.b;
        return de9.e;
    }

    @Override // u53
    public final void clear() {
        this.a.clear();
    }

    @Override // u53
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty() || j < ((v53) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((v53) arrayList.get(i)).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                v53 v53Var = (v53) arrayList.get(i - 1);
                long j3 = v53Var.d;
                return (j3 == -9223372036854775807L || j3 > j) ? v53Var.b : j3;
            }
        }
        v53 v53Var2 = (v53) awe.b(arrayList);
        long j4 = v53Var2.d;
        return (j4 == -9223372036854775807L || j < j4) ? v53Var2.b : j4;
    }

    @Override // u53
    public final void e(long j) {
        int f = f(j);
        if (f == 0) {
            return;
        }
        ArrayList arrayList = this.a;
        long j2 = ((v53) arrayList.get(f - 1)).d;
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
            if (j < ((v53) arrayList.get(i)).b) {
                return i;
            }
            i++;
        }
    }

    public final synchronized List g() {
        return DesugarCollections.unmodifiableList(new ArrayList(this.a));
    }
}
