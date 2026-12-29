// default package

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class bhb implements xp3 {
    public final /* synthetic */ uhb a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long[] c;
    public final /* synthetic */ khb d;
    public final /* synthetic */ long[] e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;
    public final /* synthetic */ int h;

    public /* synthetic */ bhb(uhb uhbVar, int i, long[] jArr, khb khbVar, long[] jArr2, long j, long j2, int i2) {
        this.a = uhbVar;
        this.b = i;
        this.c = jArr;
        this.d = khbVar;
        this.e = jArr2;
        this.f = j;
        this.g = j2;
        this.h = i2;
    }

    @Override // xp3
    public final void a(String str, int[] iArr, boolean z) {
        String str2;
        int i;
        int i2;
        int[] iArr2 = iArr;
        uhb uhbVar = this.a;
        HashMap hashMap = uhbVar.u;
        if (uhbVar.i) {
            return;
        }
        if (this.b == uhbVar.h) {
            uhbVar.B();
            long j = this.c[0];
            if (j != Long.MAX_VALUE) {
                uhbVar.v = Math.min(uhbVar.v, Math.max(j, 1L));
            }
            khb khbVar = this.d;
            if (str == null) {
                uhbVar.I = null;
                uhbVar.o = null;
                uhbVar.A = false;
                if (uhbVar.B) {
                    khbVar.c = true;
                    uhbVar.q();
                    return;
                }
                uhbVar.z = false;
                ohb ohbVar = uhbVar.E;
                if (ohbVar != null) {
                    ohbVar.t();
                    return;
                }
                return;
            }
            uhbVar.B = true;
            long[] jArr = this.e;
            long j2 = jArr[0];
            if (j2 >= uhbVar.v) {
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
            khbVar.a = sb.toString();
            khbVar.b = Arrays.copyOf(iArr3, i3);
            int i9 = this.h;
            if (z) {
                if (jArr[0] < uhbVar.v) {
                    hashMap.put(Integer.valueOf(i9 + 1), Long.valueOf(jArr[0]));
                }
                khbVar.c = true;
                uhbVar.I = null;
                uhbVar.o = null;
                uhbVar.A = false;
                uhbVar.m = -1;
                if (uhbVar.q != null) {
                    nhb nhbVar = new nhb();
                    nhbVar.a = i9;
                    nhbVar.b = uhbVar.p();
                    Long l = (Long) hashMap.get(Integer.valueOf(i9));
                    Long l2 = (Long) hashMap.get(Integer.valueOf(i9 + 1));
                    nhbVar.c = l != null ? l.longValue() : -1L;
                    nhbVar.d = l2 != null ? l2.longValue() : -1L;
                    long j6 = uhbVar.v;
                    nhbVar.e = j6 != Long.MAX_VALUE ? j6 : -1L;
                    nhbVar.f = khbVar.a;
                    nhbVar.g = khbVar.b;
                    nhbVar.h = true;
                    nhbVar.i = uhbVar.f.o();
                    agf agfVar = uhbVar.q;
                    cn7 cn7Var = agfVar.a;
                    cn7Var.a.b(new de2(cn7Var, agfVar.b, agfVar.c, nhbVar, agfVar.d));
                }
            }
            if (z && (str2 = uhbVar.L) != null) {
                thb thbVar = (thb) uhbVar.D(str2).get(Integer.valueOf(i9));
                khb khbVar2 = (khb) uhbVar.t.get(Integer.valueOf(i9));
                if (thbVar != null && khbVar2 != null) {
                    uhbVar.b(i9, khbVar2, thbVar);
                }
                uhbVar.r();
            }
            uhbVar.t();
            if (z) {
                uhbVar.q();
            }
        }
    }
}
