// default package

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bpb implements xr3 {
    public final /* synthetic */ ppb a;
    public final /* synthetic */ int b;
    public final /* synthetic */ gpb c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ int g;

    public /* synthetic */ bpb(ppb ppbVar, int i, gpb gpbVar, long j, long j2, long j3, int i2) {
        this.a = ppbVar;
        this.b = i;
        this.c = gpbVar;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = i2;
    }

    @Override // xr3
    public final void a(String str, int[] iArr, boolean z) {
        StringBuilder sb;
        int i;
        int i2;
        String str2 = str;
        int[] iArr2 = iArr;
        ppb ppbVar = this.a;
        if (ppbVar.h) {
            return;
        }
        if (this.b == ppbVar.g) {
            ppbVar.s();
            gpb gpbVar = this.c;
            if (str2 == null) {
                ppbVar.H = null;
                ppbVar.z = false;
                if (ppbVar.A) {
                    gpbVar.c = true;
                    ppbVar.m();
                    return;
                }
                ppbVar.y = false;
                kpb kpbVar = ppbVar.D;
                if (kpbVar != null) {
                    kpbVar.r();
                    return;
                }
                return;
            }
            ppbVar.A = true;
            StringBuilder sb2 = new StringBuilder();
            int[] iArr3 = new int[iArr2 == null ? 0 : iArr2.length];
            int i3 = 0;
            int i4 = 0;
            int i5 = -1;
            while (iArr2 != null) {
                int i6 = i3 + 3;
                if (i6 >= iArr2.length) {
                    break;
                }
                long j = (iArr2[i3 + 2] + iArr2[i6]) / 2;
                StringBuilder sb3 = sb2;
                long j2 = this.d;
                long j3 = j + j2;
                int i7 = i3;
                if (j3 >= this.e && j3 < this.f && iArr2[i7] >= 0) {
                    int i8 = i7 + 1;
                    if (iArr2[i8] <= str2.length() && iArr2[i7] < iArr2[i8]) {
                        if (sb3.length() > 0) {
                            String substring = (i5 != i7 + (-4) || (i = iArr2[i7 + (-3)]) > (i2 = iArr2[i7])) ? " " : str2.substring(i, i2);
                            sb = sb3;
                            sb.append(substring);
                        } else {
                            sb = sb3;
                        }
                        iArr3[i4] = sb.length();
                        sb.append((CharSequence) str2, iArr2[i7], iArr2[i8]);
                        iArr3[i4 + 1] = sb.length();
                        int i9 = i4 + 3;
                        iArr3[i4 + 2] = (int) (iArr2[r15] + j2);
                        i4 += 4;
                        iArr3[i9] = (int) (j2 + iArr[i6]);
                        i5 = i7;
                        i3 = i7 + 4;
                        str2 = str;
                        iArr2 = iArr;
                        sb2 = sb;
                    }
                }
                sb = sb3;
                i3 = i7 + 4;
                str2 = str;
                iArr2 = iArr;
                sb2 = sb;
            }
            gpbVar.a = sb2.toString();
            gpbVar.b = Arrays.copyOf(iArr3, i4);
            if (z) {
                gpbVar.c = true;
                ppbVar.H = null;
                ppbVar.z = false;
                ppbVar.l = -1;
                HashMap hashMap = ppbVar.t;
                if (ppbVar.p != null) {
                    jpb jpbVar = new jpb();
                    int i10 = this.g;
                    jpbVar.a = i10;
                    jpbVar.b = ppbVar.l();
                    Long l = (Long) hashMap.get(Integer.valueOf(i10));
                    Long l2 = (Long) hashMap.get(Integer.valueOf(i10 + 1));
                    jpbVar.c = l != null ? l.longValue() : -1L;
                    jpbVar.d = l2 != null ? l2.longValue() : -1L;
                    long j4 = ppbVar.u;
                    jpbVar.e = j4 != Long.MAX_VALUE ? j4 : -1L;
                    jpbVar.f = gpbVar.a;
                    jpbVar.g = gpbVar.b;
                    c0d c0dVar = ppbVar.p;
                    sr7 sr7Var = c0dVar.a;
                    sr7Var.a.b(new pf2(sr7Var, c0dVar.b, c0dVar.c, jpbVar, c0dVar.d));
                }
            }
            ppbVar.o();
            if (z) {
                ppbVar.m();
            }
        }
    }
}
