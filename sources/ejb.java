// default package

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ejb implements mp3 {
    public final /* synthetic */ wjb a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long[] c;
    public final /* synthetic */ njb d;
    public final /* synthetic */ long[] e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;
    public final /* synthetic */ int h;

    public /* synthetic */ ejb(wjb wjbVar, int i, long[] jArr, njb njbVar, long[] jArr2, long j, long j2, int i2) {
        this.a = wjbVar;
        this.b = i;
        this.c = jArr;
        this.d = njbVar;
        this.e = jArr2;
        this.f = j;
        this.g = j2;
        this.h = i2;
    }

    @Override // mp3
    public final void a(String str, int[] iArr, boolean z) {
        int i;
        int i2;
        int[] iArr2 = iArr;
        wjb wjbVar = this.a;
        HashMap hashMap = wjbVar.u;
        if (wjbVar.i) {
            return;
        }
        if (this.b == wjbVar.h) {
            wjbVar.v();
            long j = this.c[0];
            if (j != Long.MAX_VALUE) {
                wjbVar.v = Math.min(wjbVar.v, Math.max(j, 1L));
            }
            njb njbVar = this.d;
            if (str == null) {
                wjbVar.I = null;
                wjbVar.o = null;
                wjbVar.A = false;
                if (wjbVar.B) {
                    njbVar.c = true;
                    wjbVar.o();
                    return;
                }
                wjbVar.z = false;
                rjb rjbVar = wjbVar.E;
                if (rjbVar != null) {
                    rjbVar.t();
                    return;
                }
                return;
            }
            wjbVar.B = true;
            long[] jArr = this.e;
            long j2 = jArr[0];
            if (j2 >= wjbVar.v) {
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
            njbVar.a = sb.toString();
            njbVar.b = Arrays.copyOf(iArr3, i3);
            if (z) {
                long j6 = jArr[0];
                long j7 = wjbVar.v;
                int i9 = this.h;
                if (j6 < j7) {
                    hashMap.put(Integer.valueOf(i9 + 1), Long.valueOf(jArr[0]));
                }
                njbVar.c = true;
                wjbVar.I = null;
                wjbVar.o = null;
                wjbVar.A = false;
                wjbVar.m = -1;
                if (wjbVar.q != null) {
                    qjb qjbVar = new qjb();
                    qjbVar.a = i9;
                    qjbVar.b = wjbVar.n();
                    Long l = (Long) hashMap.get(Integer.valueOf(i9));
                    Long l2 = (Long) hashMap.get(Integer.valueOf(i9 + 1));
                    qjbVar.c = l != null ? l.longValue() : -1L;
                    qjbVar.d = l2 != null ? l2.longValue() : -1L;
                    long j8 = wjbVar.v;
                    qjbVar.e = j8 != Long.MAX_VALUE ? j8 : -1L;
                    qjbVar.f = njbVar.a;
                    qjbVar.g = njbVar.b;
                    etc etcVar = wjbVar.q;
                    en7 en7Var = etcVar.a;
                    en7Var.a.b(new me2(en7Var, etcVar.b, etcVar.c, qjbVar, etcVar.d));
                }
            }
            wjbVar.q();
            if (z) {
                wjbVar.o();
            }
        }
    }
}
