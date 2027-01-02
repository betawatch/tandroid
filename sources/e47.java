// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class e47 implements u33 {
    public static final br2 b = new br2(new f61(new p41((byte) 14), wl7.b), new f61(new p41((byte) 15), wl7.c));
    public final ArrayList a = new ArrayList();

    @Override // u33
    public final long a(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j3 = ((v33) arrayList.get(i)).b;
            long j4 = ((v33) arrayList.get(i)).d;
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

    @Override // u33
    public final boolean b(v33 v33Var, long j) {
        long j2 = v33Var.b;
        d7i.f(j2 != -9223372036854775807L);
        d7i.f(v33Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < v33Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((v33) arrayList.get(size)).b) {
                arrayList.add(size + 1, v33Var);
                return z;
            }
        }
        arrayList.add(0, v33Var);
        return z;
    }

    @Override // u33
    public final xp5 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((v33) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    v33 v33Var = (v33) arrayList.get(i);
                    if (j >= v33Var.b && j < v33Var.d) {
                        arrayList2.add(v33Var);
                    }
                    if (j < v33Var.b) {
                        break;
                    }
                }
                da9 x = xp5.x(b, arrayList2);
                vp5 p = xp5.p();
                for (int i2 = 0; i2 < x.d; i2++) {
                    p.d(((v33) x.get(i2)).a);
                }
                return p.g();
            }
        }
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // u33
    public final void clear() {
        this.a.clear();
    }

    @Override // u33
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((v33) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long j2 = ((v33) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j3 = ((v33) arrayList.get(i)).b;
            long j4 = ((v33) arrayList.get(i)).d;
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

    @Override // u33
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((v33) arrayList.get(i)).b;
            if (j > j2 && j > ((v33) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
