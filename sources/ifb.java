// default package

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ifb implements wp3 {
    public final /* synthetic */ zfb a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long[] c;
    public final /* synthetic */ qfb d;
    public final /* synthetic */ long[] e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;
    public final /* synthetic */ int h;

    public /* synthetic */ ifb(zfb zfbVar, int i, long[] jArr, qfb qfbVar, long[] jArr2, long j, long j2, int i2) {
        this.a = zfbVar;
        this.b = i;
        this.c = jArr;
        this.d = qfbVar;
        this.e = jArr2;
        this.f = j;
        this.g = j2;
        this.h = i2;
    }

    @Override // wp3
    public final void a(String str, int[] iArr, boolean z) {
        int i;
        int i2;
        int[] iArr2 = iArr;
        zfb zfbVar = this.a;
        HashMap hashMap = zfbVar.u;
        if (zfbVar.i) {
            return;
        }
        if (this.b == zfbVar.h) {
            zfbVar.v();
            long j = this.c[0];
            if (j != Long.MAX_VALUE) {
                zfbVar.v = Math.min(zfbVar.v, Math.max(j, 1L));
            }
            qfb qfbVar = this.d;
            if (str == null) {
                zfbVar.I = null;
                zfbVar.o = null;
                zfbVar.A = false;
                if (zfbVar.B) {
                    qfbVar.c = true;
                    zfbVar.o();
                    return;
                }
                zfbVar.z = false;
                ufb ufbVar = zfbVar.E;
                if (ufbVar != null) {
                    ufbVar.r();
                    return;
                }
                return;
            }
            zfbVar.B = true;
            long[] jArr = this.e;
            long j2 = jArr[0];
            if (j2 >= zfbVar.v) {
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
            qfbVar.a = sb.toString();
            qfbVar.b = Arrays.copyOf(iArr3, i3);
            if (z) {
                long j6 = jArr[0];
                long j7 = zfbVar.v;
                int i9 = this.h;
                if (j6 < j7) {
                    hashMap.put(Integer.valueOf(i9 + 1), Long.valueOf(jArr[0]));
                }
                qfbVar.c = true;
                zfbVar.I = null;
                zfbVar.o = null;
                zfbVar.A = false;
                zfbVar.m = -1;
                if (zfbVar.q != null) {
                    tfb tfbVar = new tfb();
                    tfbVar.a = i9;
                    tfbVar.b = zfbVar.n();
                    Long l = (Long) hashMap.get(Integer.valueOf(i9));
                    Long l2 = (Long) hashMap.get(Integer.valueOf(i9 + 1));
                    tfbVar.c = l != null ? l.longValue() : -1L;
                    tfbVar.d = l2 != null ? l2.longValue() : -1L;
                    long j8 = zfbVar.v;
                    tfbVar.e = j8 != Long.MAX_VALUE ? j8 : -1L;
                    tfbVar.f = qfbVar.a;
                    tfbVar.g = qfbVar.b;
                    dcf dcfVar = zfbVar.q;
                    xl7 xl7Var = dcfVar.a;
                    xl7Var.a.b(new ce2(xl7Var, dcfVar.b, dcfVar.c, tfbVar, dcfVar.d));
                }
            }
            zfbVar.q();
            if (z) {
                zfbVar.o();
            }
        }
    }
}
