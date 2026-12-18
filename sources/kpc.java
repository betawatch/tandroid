// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class kpc implements pe4 {
    public final byte a;
    public final int b;
    public final List c;
    public final jd8 d;
    public final SparseIntArray e;
    public final rd f;
    public final wwb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final pd9 k;
    public tr4 l;
    public re4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public npc r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public kpc(int i, int i2, wwb wwbVar, pbc pbcVar, rd rdVar) {
        this.f = rdVar;
        this.a = i;
        this.b = i2;
        this.g = wwbVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(pbcVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(pbcVar);
        }
        this.d = new jd8(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new pd9((byte) 1);
        this.m = re4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (npc) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new bfa(new iga(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // pe4
    public final int b(qe4 qe4Var, w31 w31Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((tf3) qe4Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            pd9 pd9Var = this.k;
            if (j2 != -1 && !z2 && !pd9Var.d) {
                int i = this.t;
                pbc pbcVar = pd9Var.b;
                jd8 jd8Var = pd9Var.c;
                if (i <= 0) {
                    pd9Var.a((tf3) qe4Var);
                    return 0;
                }
                if (pd9Var.f) {
                    if (pd9Var.h == -9223372036854775807L) {
                        pd9Var.a((tf3) qe4Var);
                        return 0;
                    }
                    if (pd9Var.e) {
                        long j4 = pd9Var.g;
                        if (j4 == -9223372036854775807L) {
                            pd9Var.a((tf3) qe4Var);
                            return 0;
                        }
                        pd9Var.i = pbcVar.c(pd9Var.h) - pbcVar.b(j4);
                        pd9Var.a((tf3) qe4Var);
                        return 0;
                    }
                    tf3 tf3Var = (tf3) qe4Var;
                    int min = (int) Math.min(112800L, tf3Var.c);
                    if (tf3Var.d != 0) {
                        w31Var.a = 0L;
                        return 1;
                    }
                    jd8Var.K(min);
                    tf3Var.f = 0;
                    tf3Var.l(jd8Var.a, 0, min, false);
                    int i2 = jd8Var.b;
                    int i3 = jd8Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (jd8Var.a[i2] == 71) {
                            j = ynf.a(jd8Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    pd9Var.g = j;
                    pd9Var.e = true;
                    return 0;
                }
                tf3 tf3Var2 = (tf3) qe4Var;
                long j5 = tf3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (tf3Var2.d != j6) {
                    w31Var.a = j6;
                    return 1;
                }
                jd8Var.K(min2);
                tf3Var2.f = 0;
                tf3Var2.l(jd8Var.a, 0, min2, false);
                int i4 = jd8Var.b;
                int i5 = jd8Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = jd8Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * v18.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = ynf.a(jd8Var, i6, i);
                                if (a != -9223372036854775807L) {
                                    j3 = a;
                                    break;
                                }
                            }
                        }
                        i7++;
                    }
                    i6--;
                }
                pd9Var.h = j3;
                pd9Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = pd9Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    tr4 tr4Var = new tr4(new e4g((byte) 14), new lq(this.t, pd9Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = tr4Var;
                    this.m.S1(tr4Var.a);
                } else {
                    b = 1;
                    z = false;
                    b2 = b5;
                    this.m.S1(new ke0(j7));
                }
            }
            if (this.q) {
                this.q = z;
                d(0L, 0L);
                if (((tf3) qe4Var).d != 0) {
                    w31Var.a = 0L;
                    return b;
                }
            }
            tr4 tr4Var2 = this.l;
            r2 = z;
            if (tr4Var2 != null) {
                r2 = z;
                if (tr4Var2.c != null) {
                    return tr4Var2.a((tf3) qe4Var, w31Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        jd8 jd8Var2 = this.d;
        byte[] bArr2 = jd8Var2.a;
        if (9400 - jd8Var2.b < 188) {
            int a2 = jd8Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, jd8Var2.b, bArr2, r2, a2);
            }
            jd8Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = jd8Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = jd8Var2.b;
                int i11 = jd8Var2.c;
                byte[] bArr3 = jd8Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                jd8Var2.N(i12);
                int i13 = i12 + v18.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw md8.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = jd8Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = jd8Var2.m();
                if ((8388608 & m) != 0) {
                    jd8Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                npc npcVar = (m & 16) != 0 ? (npc) sparseArray.get(i17) : null;
                if (npcVar == null) {
                    jd8Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        jd8Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        npcVar.d();
                    }
                }
                if (z3) {
                    int A = jd8Var2.A();
                    i16 |= (jd8Var2.A() & 64) != 0 ? b4 : r2;
                    jd8Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    jd8Var2.M(i13);
                    npcVar.a(i16, jd8Var2);
                    jd8Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                jd8Var2.N(i13);
                return r2;
            }
            int i20 = jd8Var2.c;
            int read = ((tf3) qe4Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    npc npcVar2 = (npc) sparseArray.valueAt(i21);
                    if (npcVar2 instanceof mm8) {
                        mm8 mm8Var = (mm8) npcVar2;
                        byte b6 = (!z2 || mm8Var.e()) ? b : r2;
                        byte b7 = mm8Var.c;
                        if (((b7 == 3 && mm8Var.j == -1) || b7 == b) && ((!z2 || !(mm8Var.a instanceof dp5)) && b6 != 0)) {
                            mm8Var.a(1, new jd8());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            jd8Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // pe4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(qe4 qe4Var) {
        byte[] bArr = this.d.a;
        tf3 tf3Var = (tf3) qe4Var;
        tf3Var.l(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * v18.R2) + i] != 71) {
                    break;
                }
            }
            tf3Var.h(i, false);
            return true;
        }
        return false;
    }

    @Override // pe4
    public final void d(long j, long j2) {
        tr4 tr4Var;
        nif.q(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            pbc pbcVar = (pbc) list.get(i);
            boolean z = pbcVar.e() == -9223372036854775807L;
            if (!z) {
                long d = pbcVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                pbcVar.g(j2);
            }
        }
        if (j2 != 0 && (tr4Var = this.l) != null) {
            tr4Var.d(j2);
        }
        this.d.K(0);
        this.e.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.h;
            if (i2 >= sparseArray.size()) {
                this.s = 0;
                return;
            } else {
                ((npc) sparseArray.valueAt(i2)).d();
                i2++;
            }
        }
    }

    @Override // pe4
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override // pe4
    public final void f(re4 re4Var) {
        if ((this.b & 1) == 0) {
            re4Var = new pp4(re4Var, this.g);
        }
        this.m = re4Var;
    }

    @Override // pe4
    public final pe4 a() {
        return this;
    }

    @Override // pe4
    public final void release() {
    }
}
