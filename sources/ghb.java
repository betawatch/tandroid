// default package

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ghb implements ip3 {
    public final /* synthetic */ shb a;
    public final /* synthetic */ int b;
    public final /* synthetic */ jhb c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ int g;

    public /* synthetic */ ghb(shb shbVar, int i, jhb jhbVar, long j, long j2, long j3, int i2) {
        this.a = shbVar;
        this.b = i;
        this.c = jhbVar;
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
        shb shbVar = this.a;
        if (shbVar.h) {
            return;
        }
        if (this.b == shbVar.g) {
            shbVar.p();
            jhb jhbVar = this.c;
            if (str2 == null) {
                shbVar.G = null;
                shbVar.y = false;
                if (shbVar.z) {
                    jhbVar.c = true;
                    shbVar.j();
                    return;
                }
                shbVar.x = false;
                nhb nhbVar = shbVar.C;
                if (nhbVar != null) {
                    nhbVar.f();
                    return;
                }
                return;
            }
            shbVar.z = true;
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
            jhbVar.a = sb2.toString();
            jhbVar.b = Arrays.copyOf(iArr3, i4);
            if (z) {
                jhbVar.c = true;
                shbVar.G = null;
                shbVar.y = false;
                shbVar.l = -1;
                HashMap hashMap = shbVar.s;
                if (shbVar.o != null) {
                    mhb mhbVar = new mhb();
                    int i10 = this.g;
                    mhbVar.a = i10;
                    mhbVar.b = "1/30000/1500/" + shbVar.f;
                    Long l = (Long) hashMap.get(Integer.valueOf(i10));
                    Long l2 = (Long) hashMap.get(Integer.valueOf(i10 + 1));
                    mhbVar.c = l != null ? l.longValue() : -1L;
                    mhbVar.d = l2 != null ? l2.longValue() : -1L;
                    long j4 = shbVar.t;
                    mhbVar.e = j4 != Long.MAX_VALUE ? j4 : -1L;
                    mhbVar.f = jhbVar.a;
                    mhbVar.g = jhbVar.b;
                    upc upcVar = shbVar.o;
                    zl7 zl7Var = upcVar.a;
                    zl7Var.a.b(new me2(zl7Var, upcVar.b, upcVar.c, mhbVar, upcVar.d));
                }
            }
            shbVar.l();
            if (z) {
                shbVar.j();
            }
        }
    }
}
