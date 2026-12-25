// default package

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class aqb implements ct3 {
    public final /* synthetic */ rqb a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long[] c;
    public final /* synthetic */ iqb d;
    public final /* synthetic */ long[] e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;
    public final /* synthetic */ int h;

    public /* synthetic */ aqb(rqb rqbVar, int i, long[] jArr, iqb iqbVar, long[] jArr2, long j, long j2, int i2) {
        this.a = rqbVar;
        this.b = i;
        this.c = jArr;
        this.d = iqbVar;
        this.e = jArr2;
        this.f = j;
        this.g = j2;
        this.h = i2;
    }

    @Override // ct3
    public final void a(String str, int[] iArr, boolean z) {
        int i;
        int i2;
        int[] iArr2 = iArr;
        rqb rqbVar = this.a;
        HashMap hashMap = rqbVar.u;
        if (rqbVar.i) {
            return;
        }
        if (this.b == rqbVar.h) {
            rqbVar.v();
            long j = this.c[0];
            if (j != Long.MAX_VALUE) {
                rqbVar.v = Math.min(rqbVar.v, Math.max(j, 1L));
            }
            iqb iqbVar = this.d;
            if (str == null) {
                rqbVar.I = null;
                rqbVar.o = null;
                rqbVar.A = false;
                if (rqbVar.B) {
                    iqbVar.c = true;
                    rqbVar.o();
                    return;
                }
                rqbVar.z = false;
                mqb mqbVar = rqbVar.E;
                if (mqbVar != null) {
                    mqbVar.B();
                    return;
                }
                return;
            }
            rqbVar.B = true;
            long[] jArr = this.e;
            long j2 = jArr[0];
            if (j2 >= rqbVar.v) {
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
            iqbVar.a = sb.toString();
            iqbVar.b = Arrays.copyOf(iArr3, i3);
            if (z) {
                long j6 = jArr[0];
                long j7 = rqbVar.v;
                int i9 = this.h;
                if (j6 < j7) {
                    hashMap.put(Integer.valueOf(i9 + 1), Long.valueOf(jArr[0]));
                }
                iqbVar.c = true;
                rqbVar.I = null;
                rqbVar.o = null;
                rqbVar.A = false;
                rqbVar.m = -1;
                if (rqbVar.q != null) {
                    lqb lqbVar = new lqb();
                    lqbVar.a = i9;
                    lqbVar.b = rqbVar.n();
                    Long l = (Long) hashMap.get(Integer.valueOf(i9));
                    Long l2 = (Long) hashMap.get(Integer.valueOf(i9 + 1));
                    lqbVar.c = l != null ? l.longValue() : -1L;
                    lqbVar.d = l2 != null ? l2.longValue() : -1L;
                    long j8 = rqbVar.v;
                    lqbVar.e = j8 != Long.MAX_VALUE ? j8 : -1L;
                    lqbVar.f = iqbVar.a;
                    lqbVar.g = iqbVar.b;
                    b1d b1dVar = rqbVar.q;
                    qs7 qs7Var = b1dVar.a;
                    qs7Var.a.b(new rg2(qs7Var, b1dVar.b, b1dVar.c, lqbVar, b1dVar.d));
                }
            }
            rqbVar.q();
            if (z) {
                rqbVar.o();
            }
        }
    }
}
