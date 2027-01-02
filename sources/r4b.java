// default package

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class r4b implements xm3 {
    public final /* synthetic */ j5b a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long[] c;
    public final /* synthetic */ z4b d;
    public final /* synthetic */ long[] e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;
    public final /* synthetic */ int h;

    public /* synthetic */ r4b(j5b j5bVar, int i, long[] jArr, z4b z4bVar, long[] jArr2, long j, long j2, int i2) {
        this.a = j5bVar;
        this.b = i;
        this.c = jArr;
        this.d = z4bVar;
        this.e = jArr2;
        this.f = j;
        this.g = j2;
        this.h = i2;
    }

    @Override // xm3
    public final void a(String str, int[] iArr, boolean z) {
        String str2;
        int i;
        int i2;
        int[] iArr2 = iArr;
        j5b j5bVar = this.a;
        HashMap hashMap = j5bVar.u;
        if (j5bVar.i) {
            return;
        }
        if (this.b == j5bVar.h) {
            j5bVar.A();
            long j = this.c[0];
            if (j != Long.MAX_VALUE) {
                j5bVar.v = Math.min(j5bVar.v, Math.max(j, 1L));
            }
            z4b z4bVar = this.d;
            if (str == null) {
                j5bVar.I = null;
                j5bVar.o = null;
                j5bVar.A = false;
                if (j5bVar.B) {
                    z4bVar.c = true;
                    j5bVar.p();
                    return;
                }
                j5bVar.z = false;
                d5b d5bVar = j5bVar.E;
                if (d5bVar != null) {
                    d5bVar.m();
                    return;
                }
                return;
            }
            j5bVar.B = true;
            long[] jArr = this.e;
            long j2 = jArr[0];
            if (j2 >= j5bVar.v) {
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
            z4bVar.a = sb.toString();
            z4bVar.b = Arrays.copyOf(iArr3, i3);
            int i9 = this.h;
            if (z) {
                if (jArr[0] < j5bVar.v) {
                    hashMap.put(Integer.valueOf(i9 + 1), Long.valueOf(jArr[0]));
                }
                z4bVar.c = true;
                j5bVar.I = null;
                j5bVar.o = null;
                j5bVar.A = false;
                j5bVar.m = -1;
                if (j5bVar.q != null) {
                    c5b c5bVar = new c5b();
                    c5bVar.a = i9;
                    c5bVar.b = "1/30000/1500/".concat(j5bVar.f.G());
                    Long l = (Long) hashMap.get(Integer.valueOf(i9));
                    Long l2 = (Long) hashMap.get(Integer.valueOf(i9 + 1));
                    c5bVar.c = l != null ? l.longValue() : -1L;
                    c5bVar.d = l2 != null ? l2.longValue() : -1L;
                    long j6 = j5bVar.v;
                    c5bVar.e = j6 != Long.MAX_VALUE ? j6 : -1L;
                    c5bVar.f = z4bVar.a;
                    c5bVar.g = z4bVar.b;
                    c5bVar.h = true;
                    c5bVar.i = (String) j5bVar.f.c;
                    bof bofVar = j5bVar.q;
                    hg7 hg7Var = bofVar.a;
                    hg7Var.a.b(new y80(hg7Var, bofVar.b, bofVar.c, c5bVar, bofVar.d));
                }
            }
            if (z && (str2 = j5bVar.L) != null) {
                i5b i5bVar = (i5b) j5bVar.C(str2).get(Integer.valueOf(i9));
                z4b z4bVar2 = (z4b) j5bVar.t.get(Integer.valueOf(i9));
                if (i5bVar != null && z4bVar2 != null) {
                    j5bVar.b(i9, z4bVar2, i5bVar);
                }
                j5bVar.q();
            }
            j5bVar.s();
            if (z) {
                j5bVar.p();
            }
        }
    }
}
