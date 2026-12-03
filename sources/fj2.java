// default package

import j$.util.DesugarCollections;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class fj2 implements n63 {
    public final /* synthetic */ byte a;
    public final ArrayList b;

    public fj2(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                File file = new File(System.getProperty("java.io.tmpdir"));
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.b = new ArrayList();
                break;
            case 3:
                this.b = new ArrayList();
                break;
            case 4:
                this.b = new ArrayList();
                break;
            default:
                this.b = new ArrayList();
                break;
        }
    }

    @Override // n63
    public final long a(long j) {
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((o63) arrayList.get(0)).b) {
            return ((o63) arrayList.get(0)).b;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((o63) arrayList.get(i)).b;
            if (j < j2) {
                long j3 = ((o63) arrayList.get(i - 1)).d;
                return (j3 == -9223372036854775807L || j3 <= j || j3 >= j2) ? j2 : j3;
            }
        }
        long j4 = ((o63) xwe.b(arrayList)).d;
        if (j4 == -9223372036854775807L || j >= j4) {
            return Long.MIN_VALUE;
        }
        return j4;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // n63
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(o63 o63Var, long j) {
        boolean z;
        int size;
        long j2 = o63Var.b;
        v2f.f(j2 != -9223372036854775807L);
        if (j2 <= j) {
            long j3 = o63Var.d;
            if (j3 == -9223372036854775807L || j < j3) {
                z = true;
                ArrayList arrayList = this.b;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (j2 >= ((o63) arrayList.get(size)).b) {
                        arrayList.add(size + 1, o63Var);
                        return z;
                    }
                    if (((o63) arrayList.get(size)).b <= j) {
                        z = false;
                    }
                }
                arrayList.add(0, o63Var);
                return z;
            }
        }
        z = false;
        ArrayList arrayList2 = this.b;
        while (size >= 0) {
        }
        arrayList2.add(0, o63Var);
        return z;
    }

    @Override // n63
    public final is5 c(long j) {
        int f = f(j);
        if (f == 0) {
            gs5 gs5Var = is5.b;
            return se9.e;
        }
        o63 o63Var = (o63) this.b.get(f - 1);
        long j2 = o63Var.d;
        if (j2 == -9223372036854775807L || j < j2) {
            return o63Var.a;
        }
        gs5 gs5Var2 = is5.b;
        return se9.e;
    }

    @Override // n63
    public final void clear() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        switch (b) {
            case 2:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (obj != null) {
                        qkc.c();
                        return;
                    }
                    try {
                        throw null;
                        break;
                    } catch (Exception e) {
                        po7.d.log(Level.WARNING, "could not delete file ", (Throwable) e);
                    }
                }
                arrayList.clear();
                return;
            default:
                arrayList.clear();
                return;
        }
    }

    @Override // n63
    public final long d(long j) {
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty() || j < ((o63) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((o63) arrayList.get(i)).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                o63 o63Var = (o63) arrayList.get(i - 1);
                long j3 = o63Var.d;
                return (j3 == -9223372036854775807L || j3 > j) ? o63Var.b : j3;
            }
        }
        o63 o63Var2 = (o63) xwe.b(arrayList);
        long j4 = o63Var2.d;
        return (j4 == -9223372036854775807L || j < j4) ? o63Var2.b : j4;
    }

    @Override // n63
    public final void e(long j) {
        int f = f(j);
        if (f == 0) {
            return;
        }
        ArrayList arrayList = this.b;
        long j2 = ((o63) arrayList.get(f - 1)).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            f--;
        }
        arrayList.subList(0, f).clear();
    }

    public final int f(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return arrayList.size();
            }
            if (j < ((o63) arrayList.get(i)).b) {
                return i;
            }
            i++;
        }
    }

    public final synchronized List g() {
        return DesugarCollections.unmodifiableList(new ArrayList(this.b));
    }

    public final ej2 h(int i) {
        return (ej2) this.b.get(i);
    }

    public final ArrayList i(int i, int i2, int i3, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.b;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        int size = arrayList3.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList3.get(i4);
            i4++;
            int[] iArr = (int[]) obj;
            if (!z || iArr[2] != 0) {
                if (i3 != 0) {
                    if (iArr[2] <= i3) {
                        arrayList.add(iArr);
                        arrayList2.remove(iArr);
                    }
                } else if (iArr[0] == i) {
                    if (i2 != 0 && iArr[1] != i2) {
                    }
                    arrayList.add(iArr);
                    arrayList2.remove(iArr);
                }
            }
        }
        return arrayList;
    }

    public fj2(ej2 ej2Var) {
        this.a = (byte) 0;
        ArrayList arrayList = new ArrayList(1);
        this.b = arrayList;
        arrayList.add(ej2Var);
    }

    public fj2(ArrayList arrayList) {
        this.a = (byte) 0;
        this.b = arrayList;
    }
}
