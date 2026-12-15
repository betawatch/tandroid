// default package

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hhb implements ip3 {
    public final /* synthetic */ vhb a;
    public final /* synthetic */ int b;
    public final /* synthetic */ mhb c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ int g;

    public /* synthetic */ hhb(vhb vhbVar, int i, mhb mhbVar, long j, long j2, long j3, int i2) {
        this.a = vhbVar;
        this.b = i;
        this.c = mhbVar;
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
        vhb vhbVar = this.a;
        if (vhbVar.h) {
            return;
        }
        if (this.b == vhbVar.g) {
            vhbVar.s();
            mhb mhbVar = this.c;
            if (str2 == null) {
                vhbVar.H = null;
                vhbVar.z = false;
                if (vhbVar.A) {
                    mhbVar.c = true;
                    vhbVar.m();
                    return;
                }
                vhbVar.y = false;
                qhb qhbVar = vhbVar.D;
                if (qhbVar != null) {
                    qhbVar.f();
                    return;
                }
                return;
            }
            vhbVar.A = true;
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
            mhbVar.a = sb2.toString();
            mhbVar.b = Arrays.copyOf(iArr3, i4);
            if (z) {
                mhbVar.c = true;
                vhbVar.H = null;
                vhbVar.z = false;
                vhbVar.l = -1;
                HashMap hashMap = vhbVar.t;
                if (vhbVar.p != null) {
                    phb phbVar = new phb();
                    int i10 = this.g;
                    phbVar.a = i10;
                    phbVar.b = vhbVar.l();
                    Long l = (Long) hashMap.get(Integer.valueOf(i10));
                    Long l2 = (Long) hashMap.get(Integer.valueOf(i10 + 1));
                    phbVar.c = l != null ? l.longValue() : -1L;
                    phbVar.d = l2 != null ? l2.longValue() : -1L;
                    long j4 = vhbVar.u;
                    phbVar.e = j4 != Long.MAX_VALUE ? j4 : -1L;
                    phbVar.f = mhbVar.a;
                    phbVar.g = mhbVar.b;
                    wpc wpcVar = vhbVar.p;
                    am7 am7Var = wpcVar.a;
                    am7Var.a.b(new me2(am7Var, wpcVar.b, wpcVar.c, phbVar, wpcVar.d));
                }
            }
            vhbVar.o();
            if (z) {
                vhbVar.m();
            }
        }
    }
}
