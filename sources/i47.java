// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class i47 implements x43 {
    public static final tr2 b = new tr2(new e51(new q31((byte) 14), am7.b), new e51(new q31((byte) 15), am7.c));
    public final ArrayList a = new ArrayList();

    @Override // x43
    public final long a(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j3 = ((y43) arrayList.get(i)).b;
            long j4 = ((y43) arrayList.get(i)).d;
            if (j < j3) {
                j2 = j2 == -9223372036854775807L ? j3 : Math.min(j2, j3);
            } else {
                if (j < j4) {
                    j2 = j2 == -9223372036854775807L ? j4 : Math.min(j2, j4);
                }
                i++;
            }
        }
        if (j2 != -9223372036854775807L) {
            return j2;
        }
        return Long.MIN_VALUE;
    }

    @Override // x43
    public final boolean b(y43 y43Var, long j) {
        long j2 = y43Var.b;
        yye.f(j2 != -9223372036854775807L);
        yye.f(y43Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < y43Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((y43) arrayList.get(size)).b) {
                arrayList.add(size + 1, y43Var);
                return z;
            }
        }
        arrayList.add(0, y43Var);
        return z;
    }

    @Override // x43
    public final op5 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((y43) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    y43 y43Var = (y43) arrayList.get(i);
                    if (j >= y43Var.b && j < y43Var.d) {
                        arrayList2.add(y43Var);
                    }
                    if (j < y43Var.b) {
                        break;
                    }
                }
                rb9 w = op5.w(b, arrayList2);
                lp5 p = op5.p();
                for (int i2 = 0; i2 < w.d; i2++) {
                    p.d(((y43) w.get(i2)).a);
                }
                return p.f();
            }
        }
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override // x43
    public final void clear() {
        this.a.clear();
    }

    @Override // x43
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((y43) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long j2 = ((y43) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j3 = ((y43) arrayList.get(i)).b;
            long j4 = ((y43) arrayList.get(i)).d;
            if (j4 > j) {
                if (j3 > j) {
                    break;
                }
                j2 = Math.max(j2, j3);
            } else {
                j2 = Math.max(j2, j4);
            }
        }
        return j2;
    }

    @Override // x43
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((y43) arrayList.get(i)).b;
            if (j > j2 && j > ((y43) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
