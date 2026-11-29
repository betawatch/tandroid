// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class rd9 implements v53 {
    public final ArrayList a;

    public rd9(byte b) {
        switch (b) {
            case 1:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    @Override // v53
    public final long a(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((w53) arrayList.get(0)).b) {
            return ((w53) arrayList.get(0)).b;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((w53) arrayList.get(i)).b;
            if (j < j2) {
                long j3 = ((w53) arrayList.get(i - 1)).d;
                return (j3 == -9223372036854775807L || j3 <= j || j3 >= j2) ? j2 : j3;
            }
        }
        long j4 = ((w53) nte.b(arrayList)).d;
        if (j4 == -9223372036854775807L || j >= j4) {
            return Long.MIN_VALUE;
        }
        return j4;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // v53
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(w53 w53Var, long j) {
        boolean z;
        int size;
        long j2 = w53Var.b;
        kze.f(j2 != -9223372036854775807L);
        if (j2 <= j) {
            long j3 = w53Var.d;
            if (j3 == -9223372036854775807L || j < j3) {
                z = true;
                ArrayList arrayList = this.a;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (j2 >= ((w53) arrayList.get(size)).b) {
                        arrayList.add(size + 1, w53Var);
                        return z;
                    }
                    if (((w53) arrayList.get(size)).b <= j) {
                        z = false;
                    }
                }
                arrayList.add(0, w53Var);
                return z;
            }
        }
        z = false;
        ArrayList arrayList2 = this.a;
        while (size >= 0) {
        }
        arrayList2.add(0, w53Var);
        return z;
    }

    @Override // v53
    public final kq5 c(long j) {
        int f = f(j);
        if (f == 0) {
            iq5 iq5Var = kq5.b;
            return bc9.e;
        }
        w53 w53Var = (w53) this.a.get(f - 1);
        long j2 = w53Var.d;
        if (j2 == -9223372036854775807L || j < j2) {
            return w53Var.a;
        }
        iq5 iq5Var2 = kq5.b;
        return bc9.e;
    }

    @Override // v53
    public final void clear() {
        this.a.clear();
    }

    @Override // v53
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty() || j < ((w53) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((w53) arrayList.get(i)).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                w53 w53Var = (w53) arrayList.get(i - 1);
                long j3 = w53Var.d;
                return (j3 == -9223372036854775807L || j3 > j) ? w53Var.b : j3;
            }
        }
        w53 w53Var2 = (w53) nte.b(arrayList);
        long j4 = w53Var2.d;
        return (j4 == -9223372036854775807L || j < j4) ? w53Var2.b : j4;
    }

    @Override // v53
    public final void e(long j) {
        int f = f(j);
        if (f == 0) {
            return;
        }
        ArrayList arrayList = this.a;
        long j2 = ((w53) arrayList.get(f - 1)).d;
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
            if (j < ((w53) arrayList.get(i)).b) {
                return i;
            }
            i++;
        }
    }

    public final synchronized List g() {
        return DesugarCollections.unmodifiableList(new ArrayList(this.a));
    }
}
