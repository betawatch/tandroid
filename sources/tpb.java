// default package

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tpb implements ws3 {
    public final /* synthetic */ kqb a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long[] c;
    public final /* synthetic */ bqb d;
    public final /* synthetic */ long[] e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;
    public final /* synthetic */ int h;

    public /* synthetic */ tpb(kqb kqbVar, int i, long[] jArr, bqb bqbVar, long[] jArr2, long j, long j2, int i2) {
        this.a = kqbVar;
        this.b = i;
        this.c = jArr;
        this.d = bqbVar;
        this.e = jArr2;
        this.f = j;
        this.g = j2;
        this.h = i2;
    }

    @Override // ws3
    public final void a(String str, int[] iArr, boolean z) {
        int i;
        int i2;
        int[] iArr2 = iArr;
        kqb kqbVar = this.a;
        HashMap hashMap = kqbVar.u;
        if (kqbVar.i) {
            return;
        }
        if (this.b == kqbVar.h) {
            kqbVar.v();
            long j = this.c[0];
            if (j != Long.MAX_VALUE) {
                kqbVar.v = Math.min(kqbVar.v, Math.max(j, 1L));
            }
            bqb bqbVar = this.d;
            if (str == null) {
                kqbVar.I = null;
                kqbVar.o = null;
                kqbVar.A = false;
                if (kqbVar.B) {
                    bqbVar.c = true;
                    kqbVar.o();
                    return;
                }
                kqbVar.z = false;
                fqb fqbVar = kqbVar.E;
                if (fqbVar != null) {
                    fqbVar.p();
                    return;
                }
                return;
            }
            kqbVar.B = true;
            long[] jArr = this.e;
            long j2 = jArr[0];
            if (j2 >= kqbVar.v) {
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
            bqbVar.a = sb.toString();
            bqbVar.b = Arrays.copyOf(iArr3, i3);
            if (z) {
                long j6 = jArr[0];
                long j7 = kqbVar.v;
                int i9 = this.h;
                if (j6 < j7) {
                    hashMap.put(Integer.valueOf(i9 + 1), Long.valueOf(jArr[0]));
                }
                bqbVar.c = true;
                kqbVar.I = null;
                kqbVar.o = null;
                kqbVar.A = false;
                kqbVar.m = -1;
                if (kqbVar.q != null) {
                    eqb eqbVar = new eqb();
                    eqbVar.a = i9;
                    eqbVar.b = kqbVar.n();
                    Long l = (Long) hashMap.get(Integer.valueOf(i9));
                    Long l2 = (Long) hashMap.get(Integer.valueOf(i9 + 1));
                    eqbVar.c = l != null ? l.longValue() : -1L;
                    eqbVar.d = l2 != null ? l2.longValue() : -1L;
                    long j8 = kqbVar.v;
                    eqbVar.e = j8 != Long.MAX_VALUE ? j8 : -1L;
                    eqbVar.f = bqbVar.a;
                    eqbVar.g = bqbVar.b;
                    dke dkeVar = kqbVar.q;
                    ms7 ms7Var = dkeVar.a;
                    ms7Var.a.b(new jg2(ms7Var, dkeVar.b, dkeVar.c, eqbVar, dkeVar.d));
                }
            }
            kqbVar.q();
            if (z) {
                kqbVar.o();
            }
        }
    }
}
