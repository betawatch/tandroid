// default package

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jhb implements ip3 {
    public final /* synthetic */ xhb a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ohb c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ int g;

    public /* synthetic */ jhb(xhb xhbVar, int i, ohb ohbVar, long j, long j2, long j3, int i2) {
        this.a = xhbVar;
        this.b = i;
        this.c = ohbVar;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = i2;
    }

    @Override // ip3
    public final void a(String str, int[] iArr, boolean z) {
        StringBuilder sb;
        int i;
        int i2;
        String str2 = str;
        int[] iArr2 = iArr;
        xhb xhbVar = this.a;
        if (xhbVar.h) {
            return;
        }
        if (this.b == xhbVar.g) {
            xhbVar.s();
            ohb ohbVar = this.c;
            if (str2 == null) {
                xhbVar.H = null;
                xhbVar.z = false;
                if (xhbVar.A) {
                    ohbVar.c = true;
                    xhbVar.m();
                    return;
                }
                xhbVar.y = false;
                shb shbVar = xhbVar.D;
                if (shbVar != null) {
                    shbVar.f();
                    return;
                }
                return;
            }
            xhbVar.A = true;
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
            ohbVar.a = sb2.toString();
            ohbVar.b = Arrays.copyOf(iArr3, i4);
            if (z) {
                ohbVar.c = true;
                xhbVar.H = null;
                xhbVar.z = false;
                xhbVar.l = -1;
                HashMap hashMap = xhbVar.t;
                if (xhbVar.p != null) {
                    rhb rhbVar = new rhb();
                    int i10 = this.g;
                    rhbVar.a = i10;
                    rhbVar.b = xhbVar.l();
                    Long l = (Long) hashMap.get(Integer.valueOf(i10));
                    Long l2 = (Long) hashMap.get(Integer.valueOf(i10 + 1));
                    rhbVar.c = l != null ? l.longValue() : -1L;
                    rhbVar.d = l2 != null ? l2.longValue() : -1L;
                    long j4 = xhbVar.u;
                    rhbVar.e = j4 != Long.MAX_VALUE ? j4 : -1L;
                    rhbVar.f = ohbVar.a;
                    rhbVar.g = ohbVar.b;
                    ypc ypcVar = xhbVar.p;
                    cm7 cm7Var = ypcVar.a;
                    cm7Var.a.b(new me2(cm7Var, ypcVar.b, ypcVar.c, rhbVar, ypcVar.d));
                }
            }
            xhbVar.o();
            if (z) {
                xhbVar.m();
            }
        }
    }
}
