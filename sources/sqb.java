// default package

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sqb implements xs3 {
    public final /* synthetic */ jrb a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long[] c;
    public final /* synthetic */ arb d;
    public final /* synthetic */ long[] e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;
    public final /* synthetic */ int h;

    public /* synthetic */ sqb(jrb jrbVar, int i, long[] jArr, arb arbVar, long[] jArr2, long j, long j2, int i2) {
        this.a = jrbVar;
        this.b = i;
        this.c = jArr;
        this.d = arbVar;
        this.e = jArr2;
        this.f = j;
        this.g = j2;
        this.h = i2;
    }

    @Override // xs3
    public final void a(String str, int[] iArr, boolean z) {
        int i;
        int i2;
        int[] iArr2 = iArr;
        jrb jrbVar = this.a;
        HashMap hashMap = jrbVar.u;
        if (jrbVar.i) {
            return;
        }
        if (this.b == jrbVar.h) {
            jrbVar.v();
            long j = this.c[0];
            if (j != Long.MAX_VALUE) {
                jrbVar.v = Math.min(jrbVar.v, Math.max(j, 1L));
            }
            arb arbVar = this.d;
            if (str == null) {
                jrbVar.I = null;
                jrbVar.o = null;
                jrbVar.A = false;
                if (jrbVar.B) {
                    arbVar.c = true;
                    jrbVar.o();
                    return;
                }
                jrbVar.z = false;
                erb erbVar = jrbVar.E;
                if (erbVar != null) {
                    erbVar.p();
                    return;
                }
                return;
            }
            jrbVar.B = true;
            long[] jArr = this.e;
            long j2 = jArr[0];
            if (j2 >= jrbVar.v) {
                j2 = Long.MAX_VALUE;
            }
            StringBuilder sb = new StringBuilder();
            int[] iArr3 = new int[iArr2 == null ? 0 : iArr2.length];
            int i3 = 0;
            int i4 = 0;
            int i5 = -1;
            while (iArr2 != null) {
                int i6 = i4 + 3;
                if (i6 >= iArr2.length) {
                    break;
                }
                long j3 = (iArr2[i4 + 2] + iArr2[i6]) / 2;
                long j4 = this.f;
                long j5 = j4 + j3;
                if (j5 >= this.g && j5 < j2 && iArr[i4] >= 0) {
                    int i7 = i4 + 1;
                    if (iArr[i7] <= str.length() && iArr[i4] < iArr[i7]) {
                        if (sb.length() > 0) {
                            sb.append((i5 != i4 + (-4) || (i = iArr[i4 + (-3)]) > (i2 = iArr[i4])) ? " " : str.substring(i, i2));
                        }
                        iArr3[i3] = sb.length();
                        sb.append((CharSequence) str, iArr[i4], iArr[i7]);
                        iArr3[i3 + 1] = sb.length();
                        int i8 = i3 + 3;
                        iArr3[i3 + 2] = (int) (j4 + iArr[r8]);
                        i3 += 4;
                        iArr3[i8] = (int) (j4 + iArr[i6]);
                        i5 = i4;
                    }
                }
                i4 += 4;
                iArr2 = iArr;
            }
            arbVar.a = sb.toString();
            arbVar.b = Arrays.copyOf(iArr3, i3);
            if (z) {
                long j6 = jArr[0];
                long j7 = jrbVar.v;
                int i9 = this.h;
                if (j6 < j7) {
                    hashMap.put(Integer.valueOf(i9 + 1), Long.valueOf(jArr[0]));
                }
                arbVar.c = true;
                jrbVar.I = null;
                jrbVar.o = null;
                jrbVar.A = false;
                jrbVar.m = -1;
                if (jrbVar.q != null) {
                    drb drbVar = new drb();
                    drbVar.a = i9;
                    drbVar.b = jrbVar.n();
                    Long l = (Long) hashMap.get(Integer.valueOf(i9));
                    Long l2 = (Long) hashMap.get(Integer.valueOf(i9 + 1));
                    drbVar.c = l != null ? l.longValue() : -1L;
                    drbVar.d = l2 != null ? l2.longValue() : -1L;
                    long j8 = jrbVar.v;
                    drbVar.e = j8 != Long.MAX_VALUE ? j8 : -1L;
                    drbVar.f = arbVar.a;
                    drbVar.g = arbVar.b;
                    sle sleVar = jrbVar.q;
                    at7 at7Var = sleVar.a;
                    at7Var.a.b(new kg2(at7Var, sleVar.b, sleVar.c, drbVar, sleVar.d));
                }
            }
            jrbVar.q();
            if (z) {
                jrbVar.o();
            }
        }
    }
}
