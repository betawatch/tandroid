// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sf7 implements g93 {
    public static final aw2 b = new aw2(new z71(new i61((byte) 14), dy7.b), new z71(new i61((byte) 15), dy7.c));
    public final ArrayList a = new ArrayList();

    @Override // g93
    public final long a(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j3 = ((h93) arrayList.get(i)).b;
            long j4 = ((h93) arrayList.get(i)).d;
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

    @Override // g93
    public final boolean b(h93 h93Var, long j) {
        long j2 = h93Var.b;
        v2h.f(j2 != -9223372036854775807L);
        v2h.f(h93Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < h93Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((h93) arrayList.get(size)).b) {
                arrayList.add(size + 1, h93Var);
                return z;
            }
        }
        arrayList.add(0, h93Var);
        return z;
    }

    @Override // g93
    public final r06 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((h93) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    h93 h93Var = (h93) arrayList.get(i);
                    if (j >= h93Var.b && j < h93Var.d) {
                        arrayList2.add(h93Var);
                    }
                    if (j < h93Var.b) {
                        break;
                    }
                }
                up9 x = r06.x(b, arrayList2);
                p06 p = r06.p();
                for (int i2 = 0; i2 < x.d; i2++) {
                    p.d(((h93) x.get(i2)).a);
                }
                return p.g();
            }
        }
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // g93
    public final void clear() {
        this.a.clear();
    }

    @Override // g93
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((h93) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long j2 = ((h93) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j3 = ((h93) arrayList.get(i)).b;
            long j4 = ((h93) arrayList.get(i)).d;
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

    @Override // g93
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((h93) arrayList.get(i)).b;
            if (j > j2 && j > ((h93) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
