// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kdf implements w94 {
    public final byte a;
    public final int b;
    public final List c;
    public final h48 d;
    public final SparseIntArray e;
    public final pe f;
    public final shb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final o29 k;
    public jm4 l;
    public y94 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public ndf r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public kdf(int i, int i2, shb shbVar, yze yzeVar, pe peVar) {
        this.f = peVar;
        this.a = i;
        this.b = i2;
        this.g = shbVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(yzeVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(yzeVar);
        }
        this.d = new h48(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new o29((byte) 1);
        this.m = y94.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (ndf) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new k2a(new xc9(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // w94
    public final int b(x94 x94Var, d31 d31Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((ec3) x94Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            o29 o29Var = this.k;
            if (j2 != -1 && !z2 && !o29Var.d) {
                int i = this.t;
                yze yzeVar = o29Var.b;
                h48 h48Var = o29Var.c;
                if (i <= 0) {
                    o29Var.a((ec3) x94Var);
                    return 0;
                }
                if (o29Var.f) {
                    if (o29Var.h == -9223372036854775807L) {
                        o29Var.a((ec3) x94Var);
                        return 0;
                    }
                    if (o29Var.e) {
                        long j4 = o29Var.g;
                        if (j4 == -9223372036854775807L) {
                            o29Var.a((ec3) x94Var);
                            return 0;
                        }
                        o29Var.i = yzeVar.c(o29Var.h) - yzeVar.b(j4);
                        o29Var.a((ec3) x94Var);
                        return 0;
                    }
                    ec3 ec3Var = (ec3) x94Var;
                    int min = (int) Math.min(112800L, ec3Var.c);
                    if (ec3Var.d != 0) {
                        d31Var.a = 0L;
                        return 1;
                    }
                    h48Var.K(min);
                    ec3Var.f = 0;
                    ec3Var.f(h48Var.a, 0, min, false);
                    int i2 = h48Var.b;
                    int i3 = h48Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (h48Var.a[i2] == 71) {
                            j = tdi.a(h48Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    o29Var.g = j;
                    o29Var.e = true;
                    return 0;
                }
                ec3 ec3Var2 = (ec3) x94Var;
                long j5 = ec3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (ec3Var2.d != j6) {
                    d31Var.a = j6;
                    return 1;
                }
                h48Var.K(min2);
                ec3Var2.f = 0;
                ec3Var2.f(h48Var.a, 0, min2, false);
                int i4 = h48Var.b;
                int i5 = h48Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = h48Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * ws7.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = tdi.a(h48Var, i6, i);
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
                o29Var.h = j3;
                o29Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = o29Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    jm4 jm4Var = new jm4(new jri((byte) 14), new yq(this.t, o29Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = jm4Var;
                    this.m.S1(jm4Var.a);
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
                if (((ec3) x94Var).d != 0) {
                    d31Var.a = 0L;
                    return b;
                }
            }
            jm4 jm4Var2 = this.l;
            r2 = z;
            if (jm4Var2 != null) {
                r2 = z;
                if (jm4Var2.c != null) {
                    return jm4Var2.a((ec3) x94Var, d31Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        h48 h48Var2 = this.d;
        byte[] bArr2 = h48Var2.a;
        if (9400 - h48Var2.b < 188) {
            int a2 = h48Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, h48Var2.b, bArr2, r2, a2);
            }
            h48Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = h48Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = h48Var2.b;
                int i11 = h48Var2.c;
                byte[] bArr3 = h48Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                h48Var2.N(i12);
                int i13 = i12 + ws7.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw k48.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = h48Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = h48Var2.m();
                if ((8388608 & m) != 0) {
                    h48Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                ndf ndfVar = (m & 16) != 0 ? (ndf) sparseArray.get(i17) : null;
                if (ndfVar == null) {
                    h48Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        h48Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        ndfVar.d();
                    }
                }
                if (z3) {
                    int A = h48Var2.A();
                    i16 |= (h48Var2.A() & 64) != 0 ? b4 : r2;
                    h48Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    h48Var2.M(i13);
                    ndfVar.a(i16, h48Var2);
                    h48Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                h48Var2.N(i13);
                return r2;
            }
            int i20 = h48Var2.c;
            int read = ((ec3) x94Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    ndf ndfVar2 = (ndf) sparseArray.valueAt(i21);
                    if (ndfVar2 instanceof mc8) {
                        mc8 mc8Var = (mc8) ndfVar2;
                        byte b6 = (!z2 || mc8Var.c()) ? b : r2;
                        byte b7 = mc8Var.c;
                        if (((b7 == 3 && mc8Var.j == -1) || b7 == b) && ((!z2 || !(mc8Var.a instanceof nh5)) && b6 != 0)) {
                            mc8Var.a(1, new h48());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            h48Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // w94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(x94 x94Var) {
        byte[] bArr = this.d.a;
        ec3 ec3Var = (ec3) x94Var;
        ec3Var.f(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * ws7.R2) + i] != 71) {
                    break;
                }
            }
            ec3Var.j(i, false);
            return true;
        }
        return false;
    }

    @Override // w94
    public final void d(long j, long j2) {
        jm4 jm4Var;
        a7i.q(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            yze yzeVar = (yze) list.get(i);
            boolean z = yzeVar.e() == -9223372036854775807L;
            if (!z) {
                long d = yzeVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                yzeVar.g(j2);
            }
        }
        if (j2 != 0 && (jm4Var = this.l) != null) {
            jm4Var.d(j2);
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
                ((ndf) sparseArray.valueAt(i2)).d();
                i2++;
            }
        }
    }

    @Override // w94
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override // w94
    public final void f(y94 y94Var) {
        if ((this.b & 1) == 0) {
            y94Var = new gk4(y94Var, this.g);
        }
        this.m = y94Var;
    }

    @Override // w94
    public final w94 a() {
        return this;
    }

    @Override // w94
    public final void release() {
    }
}
