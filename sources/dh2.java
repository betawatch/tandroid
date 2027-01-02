// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dh2 implements u33 {
    public final ArrayList a;

    public dh2(byte b) {
        switch (b) {
            case 2:
                this.a = new ArrayList();
                break;
            case 3:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    @Override // u33
    public final long a(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((v33) arrayList.get(0)).b) {
            return ((v33) arrayList.get(0)).b;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((v33) arrayList.get(i)).b;
            if (j < j2) {
                long j3 = ((v33) arrayList.get(i - 1)).d;
                return (j3 == -9223372036854775807L || j3 <= j || j3 >= j2) ? j2 : j3;
            }
        }
        long j4 = ((v33) p1i.c(arrayList)).d;
        if (j4 == -9223372036854775807L || j >= j4) {
            return Long.MIN_VALUE;
        }
        return j4;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // u33
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(v33 v33Var, long j) {
        boolean z;
        int size;
        long j2 = v33Var.b;
        d7i.f(j2 != -9223372036854775807L);
        if (j2 <= j) {
            long j3 = v33Var.d;
            if (j3 == -9223372036854775807L || j < j3) {
                z = true;
                ArrayList arrayList = this.a;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (j2 >= ((v33) arrayList.get(size)).b) {
                        arrayList.add(size + 1, v33Var);
                        return z;
                    }
                    if (((v33) arrayList.get(size)).b <= j) {
                        z = false;
                    }
                }
                arrayList.add(0, v33Var);
                return z;
            }
        }
        z = false;
        ArrayList arrayList2 = this.a;
        while (size >= 0) {
        }
        arrayList2.add(0, v33Var);
        return z;
    }

    @Override // u33
    public final xp5 c(long j) {
        int h = h(j);
        if (h == 0) {
            sn4 sn4Var = xp5.b;
            return da9.e;
        }
        v33 v33Var = (v33) this.a.get(h - 1);
        long j2 = v33Var.d;
        if (j2 == -9223372036854775807L || j < j2) {
            return v33Var.a;
        }
        sn4 sn4Var2 = xp5.b;
        return da9.e;
    }

    @Override // u33
    public final void clear() {
        this.a.clear();
    }

    @Override // u33
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty() || j < ((v33) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((v33) arrayList.get(i)).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                v33 v33Var = (v33) arrayList.get(i - 1);
                long j3 = v33Var.d;
                return (j3 == -9223372036854775807L || j3 > j) ? v33Var.b : j3;
            }
        }
        v33 v33Var2 = (v33) p1i.c(arrayList);
        long j4 = v33Var2.d;
        return (j4 == -9223372036854775807L || j < j4) ? v33Var2.b : j4;
    }

    @Override // u33
    public final void e(long j) {
        int h = h(j);
        if (h == 0) {
            return;
        }
        ArrayList arrayList = this.a;
        long j2 = ((v33) arrayList.get(h - 1)).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            h--;
        }
        arrayList.subList(0, h).clear();
    }

    public final void f(StringBuilder sb) {
        sb.append(((Boolean) vd4.o(1, this.a)).booleanValue() ? "</ol>" : "</ul>");
    }

    public final void g(StringBuilder sb) {
        while (!this.a.isEmpty()) {
            f(sb);
        }
    }

    public final int h(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return arrayList.size();
            }
            if (j < ((v33) arrayList.get(i)).b) {
                return i;
            }
            i++;
        }
    }

    public final ch2 i(int i) {
        return (ch2) this.a.get(i);
    }

    public dh2(ArrayList arrayList) {
        this.a = arrayList;
    }

    public dh2(ch2 ch2Var) {
        ArrayList arrayList = new ArrayList(1);
        this.a = arrayList;
        arrayList.add(ch2Var);
    }
}
