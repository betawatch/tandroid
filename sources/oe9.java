// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class oe9 implements z43 {
    public final ArrayList a;

    public oe9(byte b) {
        switch (b) {
            case 1:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    @Override // z43
    public final long a(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((a53) arrayList.get(0)).b) {
            return ((a53) arrayList.get(0)).b;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((a53) arrayList.get(i)).b;
            if (j < j2) {
                long j3 = ((a53) arrayList.get(i - 1)).d;
                return (j3 == -9223372036854775807L || j3 <= j || j3 >= j2) ? j2 : j3;
            }
        }
        long j4 = ((a53) wue.b(arrayList)).d;
        if (j4 == -9223372036854775807L || j >= j4) {
            return Long.MIN_VALUE;
        }
        return j4;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // z43
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(a53 a53Var, long j) {
        boolean z;
        int size;
        long j2 = a53Var.b;
        u0f.f(j2 != -9223372036854775807L);
        if (j2 <= j) {
            long j3 = a53Var.d;
            if (j3 == -9223372036854775807L || j < j3) {
                z = true;
                ArrayList arrayList = this.a;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (j2 >= ((a53) arrayList.get(size)).b) {
                        arrayList.add(size + 1, a53Var);
                        return z;
                    }
                    if (((a53) arrayList.get(size)).b <= j) {
                        z = false;
                    }
                }
                arrayList.add(0, a53Var);
                return z;
            }
        }
        z = false;
        ArrayList arrayList2 = this.a;
        while (size >= 0) {
        }
        arrayList2.add(0, a53Var);
        return z;
    }

    @Override // z43
    public final sq5 c(long j) {
        int f = f(j);
        if (f == 0) {
            qq5 qq5Var = sq5.b;
            return yc9.e;
        }
        a53 a53Var = (a53) this.a.get(f - 1);
        long j2 = a53Var.d;
        if (j2 == -9223372036854775807L || j < j2) {
            return a53Var.a;
        }
        qq5 qq5Var2 = sq5.b;
        return yc9.e;
    }

    @Override // z43
    public final void clear() {
        this.a.clear();
    }

    @Override // z43
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty() || j < ((a53) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((a53) arrayList.get(i)).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                a53 a53Var = (a53) arrayList.get(i - 1);
                long j3 = a53Var.d;
                return (j3 == -9223372036854775807L || j3 > j) ? a53Var.b : j3;
            }
        }
        a53 a53Var2 = (a53) wue.b(arrayList);
        long j4 = a53Var2.d;
        return (j4 == -9223372036854775807L || j < j4) ? a53Var2.b : j4;
    }

    @Override // z43
    public final void e(long j) {
        int f = f(j);
        if (f == 0) {
            return;
        }
        ArrayList arrayList = this.a;
        long j2 = ((a53) arrayList.get(f - 1)).d;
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
            if (j < ((a53) arrayList.get(i)).b) {
                return i;
            }
            i++;
        }
    }

    public final synchronized List g() {
        return DesugarCollections.unmodifiableList(new ArrayList(this.a));
    }
}
