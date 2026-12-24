// default package

import android.os.Bundle;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class m97 implements q93 {
    public ArrayList a;

    public m97(byte b) {
        switch (b) {
            case 2:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    @Override // q93
    public final long a(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((r93) arrayList.get(0)).b) {
            return ((r93) arrayList.get(0)).b;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((r93) arrayList.get(i)).b;
            if (j < j2) {
                long j3 = ((r93) arrayList.get(i - 1)).d;
                return (j3 == -9223372036854775807L || j3 <= j || j3 >= j2) ? j2 : j3;
            }
        }
        long j4 = ((r93) xef.c(arrayList)).d;
        if (j4 == -9223372036854775807L || j >= j4) {
            return Long.MIN_VALUE;
        }
        return j4;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // q93
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(r93 r93Var, long j) {
        boolean z;
        int size;
        ArrayList arrayList = this.a;
        long j2 = r93Var.b;
        alf.f(j2 != -9223372036854775807L);
        if (j2 <= j) {
            long j3 = r93Var.d;
            if (j3 == -9223372036854775807L || j < j3) {
                z = true;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (j2 >= ((r93) arrayList.get(size)).b) {
                        arrayList.add(size + 1, r93Var);
                        return z;
                    }
                    if (((r93) arrayList.get(size)).b <= j) {
                        z = false;
                    }
                }
                arrayList.add(0, r93Var);
                return z;
            }
        }
        z = false;
        while (size >= 0) {
        }
        arrayList.add(0, r93Var);
        return z;
    }

    @Override // q93
    public final b16 c(long j) {
        int h = h(j);
        if (h == 0) {
            bw4 bw4Var = b16.b;
            return zq9.e;
        }
        r93 r93Var = (r93) this.a.get(h - 1);
        long j2 = r93Var.d;
        if (j2 == -9223372036854775807L || j < j2) {
            return r93Var.a;
        }
        bw4 bw4Var2 = b16.b;
        return zq9.e;
    }

    @Override // q93
    public final void clear() {
        this.a.clear();
    }

    @Override // q93
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty() || j < ((r93) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((r93) arrayList.get(i)).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                r93 r93Var = (r93) arrayList.get(i - 1);
                long j3 = r93Var.d;
                return (j3 == -9223372036854775807L || j3 > j) ? r93Var.b : j3;
            }
        }
        r93 r93Var2 = (r93) xef.c(arrayList);
        long j4 = r93Var2.d;
        return (j4 == -9223372036854775807L || j < j4) ? r93Var2.b : j4;
    }

    @Override // q93
    public final void e(long j) {
        ArrayList arrayList = this.a;
        int h = h(j);
        if (h == 0) {
            return;
        }
        long j2 = ((r93) arrayList.get(h - 1)).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            h--;
        }
        arrayList.subList(0, h).clear();
    }

    public final void f(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            if (str == null) {
                wo6.j("category must not be null");
                return;
            }
            ArrayList arrayList2 = this.a;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.a = arrayList2;
            }
            if (!arrayList2.contains(str)) {
                this.a.add(str);
            }
        }
    }

    public final n97 g() {
        if (this.a == null) {
            return n97.c;
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("controlCategories", this.a);
        return new n97(bundle, this.a);
    }

    public final int h(long j) {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            if (j < ((r93) arrayList.get(i)).b) {
                return i;
            }
        }
        return arrayList.size();
    }

    public final synchronized List i() {
        return DesugarCollections.unmodifiableList(new ArrayList(this.a));
    }

    public m97(ArrayList arrayList) {
        this.a = arrayList;
    }
}
