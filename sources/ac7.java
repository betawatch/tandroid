// default package

import android.graphics.Point;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ac7 {
    public long a;
    public boolean b;
    public boolean c;
    public fc7 h;
    public boolean i;
    public boolean j;
    public final zb7 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final kp6 g = new kp6();
    public int k = -1;
    public int l = 800;

    public ac7() {
        zb7 zb7Var = new zb7();
        zb7Var.n = 1.0f;
        this.m = zb7Var;
    }

    public static int d() {
        int i = bm.q.x;
        return (bm.E || !bm.S1()) ? i : (!bm.R1() || a.b.getResources().getConfiguration().orientation == 2) ? i - bm.o1(i, 0, 0) : i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:379:0x07d8, code lost:
    
        if (r2 > r12[2]) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x07e2, code lost:
    
        if (r12[2] > r12[3]) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00a5, code lost:
    
        if ((fc7.r1(r11.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) == false) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x08ab  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0940 A[EDGE_INSN: B:173:0x0940->B:174:0x0940 BREAK  A[LOOP:2: B:120:0x08a7->B:141:0x093c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x07f3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        int i5;
        float f2;
        int i6;
        int i7;
        int i8;
        ArrayList arrayList;
        boolean z;
        int i9;
        float f3;
        float f4;
        byte b;
        boolean z2;
        fc7 fc7Var;
        boolean z3;
        ArrayList arrayList2;
        TLRPC.Message message;
        float f5;
        float f6;
        Boolean bool;
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        HashMap hashMap = this.f;
        hashMap.clear();
        kp6 kp6Var = this.g;
        kp6Var.b();
        Boolean bool2 = null;
        this.h = null;
        this.l = 800;
        ArrayList arrayList4 = this.d;
        int size = arrayList4.size();
        boolean z4 = false;
        boolean z5 = true;
        if (size == 1) {
            this.h = (fc7) arrayList4.get(0);
            return;
        }
        if (size >= 1) {
            StringBuilder sb = new StringBuilder();
            this.b = false;
            this.c = false;
            this.j = false;
            int i10 = this.n ? size - 1 : 0;
            boolean z6 = false;
            boolean z7 = false;
            boolean z8 = false;
            boolean z9 = true;
            float f7 = 1.0f;
            while (true) {
                if (this.n) {
                    if (i10 < 0) {
                        break;
                    }
                    fc7Var = (fc7) arrayList4.get(i10);
                    z3 = z4;
                    if (i10 != (!this.n ? size - 1 : z3 ? 1 : 0)) {
                        fc7Var.d3 = bool2;
                        z8 = fc7Var.Y3();
                        if (!z8) {
                            TLRPC.Message message2 = fc7Var.k;
                            TLRPC.MessageFwdHeader messageFwdHeader = message2.fwd_from;
                            if (messageFwdHeader != null && messageFwdHeader.saved_from_peer != null) {
                                arrayList2 = arrayList4;
                            } else if (message2.from_id instanceof TLRPC.TL_peerUser) {
                                TLRPC.Peer peer = message2.peer_id;
                                arrayList2 = arrayList4;
                                if (peer.channel_id == 0) {
                                    if (peer.chat_id == 0) {
                                        if (!(fc7.r1(message2) instanceof TLRPC.TL_messageMediaGame)) {
                                        }
                                    }
                                }
                            }
                            z6 = z5;
                            if (!fc7Var.S3() || fc7Var.e3()) {
                                this.i = z5;
                            }
                        }
                        arrayList2 = arrayList4;
                        z6 = z3 ? 1 : 0;
                        if (!fc7Var.S3()) {
                        }
                        this.i = z5;
                    } else {
                        arrayList2 = arrayList4;
                    }
                    message = fc7Var.k;
                    if (message != null && message.invert_media) {
                        this.j = z5;
                    }
                    TLRPC.PhotoSize y = uf4.y(fc7Var.p0, bm.b1(z3), z3, null, z3);
                    xb7 xb7Var = new xb7();
                    xb7Var.h = this.n ? i10 == size + (-1) : i10 == 0;
                    f5 = y != null ? 1.0f : y.w / y.h;
                    xb7Var.g = f5;
                    if (f5 <= 1.2f) {
                        sb.append("w");
                    } else if (f5 < 0.8f) {
                        sb.append("n");
                    } else {
                        sb.append("q");
                    }
                    f6 = xb7Var.g;
                    f7 += f6;
                    if (f6 > 2.0f) {
                        z7 = true;
                    }
                    hashMap.put(fc7Var, xb7Var);
                    kp6Var.k(fc7Var.i1(), xb7Var);
                    arrayList3.add(xb7Var);
                    if (fc7Var.z == null) {
                        if (z9 && this.h == null) {
                            this.h = fc7Var;
                            bool = null;
                            z9 = false;
                        } else {
                            bool = null;
                            if (!this.i) {
                                this.h = null;
                            }
                        }
                        this.c = true;
                    } else {
                        bool = null;
                    }
                    i10 = !this.n ? i10 - 1 : i10 + 1;
                    bool2 = bool;
                    arrayList4 = arrayList2;
                    z4 = false;
                    z5 = true;
                } else {
                    if (i10 >= size) {
                        break;
                    }
                    fc7Var = (fc7) arrayList4.get(i10);
                    z3 = z4;
                    if (i10 != (!this.n ? size - 1 : z3 ? 1 : 0)) {
                    }
                    message = fc7Var.k;
                    if (message != null) {
                        this.j = z5;
                    }
                    TLRPC.PhotoSize y2 = uf4.y(fc7Var.p0, bm.b1(z3), z3, null, z3);
                    xb7 xb7Var2 = new xb7();
                    xb7Var2.h = this.n ? i10 == size + (-1) : i10 == 0;
                    if (y2 != null) {
                    }
                    xb7Var2.g = f5;
                    if (f5 <= 1.2f) {
                    }
                    f6 = xb7Var2.g;
                    f7 += f6;
                    if (f6 > 2.0f) {
                    }
                    hashMap.put(fc7Var, xb7Var2);
                    kp6Var.k(fc7Var.i1(), xb7Var2);
                    arrayList3.add(xb7Var2);
                    if (fc7Var.z == null) {
                    }
                    if (!this.n) {
                    }
                    bool2 = bool;
                    arrayList4 = arrayList2;
                    z4 = false;
                    z5 = true;
                }
            }
            ArrayList arrayList5 = arrayList4;
            if (this.i) {
                for (int i11 = 0; i11 < size; i11++) {
                    xb7 xb7Var3 = (xb7) arrayList3.get(i11);
                    xb7Var3.l = 3;
                    if (i11 == 0) {
                        xb7Var3.l = 7;
                        b = 0;
                        xb7Var3.h = false;
                        z2 = true;
                    } else {
                        b = 0;
                        if (i11 == size - 1) {
                            xb7Var3.l = 11;
                            z2 = true;
                            xb7Var3.h = true;
                        } else {
                            z2 = true;
                            xb7Var3.h = false;
                        }
                    }
                    xb7Var3.k = z2;
                    xb7Var3.g = 1.0f;
                    xb7Var3.a = b;
                    xb7Var3.b = b;
                    byte b2 = (byte) i11;
                    xb7Var3.c = b2;
                    xb7Var3.d = b2;
                    xb7Var3.i = 1000;
                    xb7Var3.e = this.l;
                    xb7Var3.f = 100.0f;
                }
                return;
            }
            if (z6) {
                this.l -= 50;
                i = xw7.Y3;
            } else {
                i = xw7.d3;
            }
            int M = bm.M(120.0f);
            float M2 = bm.M(120.0f);
            Point point = bm.q;
            int min = (int) (M2 / (Math.min(point.x, point.y) / this.l));
            float M3 = bm.M(40.0f);
            float min2 = Math.min(point.x, point.y);
            float f8 = this.l;
            int i12 = (int) (M3 / (min2 / f8));
            float f9 = f8 / 814.0f;
            float f10 = f7 / size;
            float M4 = bm.M(100.0f) / 814.0f;
            if (size == 1) {
                xb7 xb7Var4 = (xb7) arrayList3.get(0);
                float f11 = this.l / xb7Var4.g;
                xb7Var4.a(Math.round(Math.min(f11, Math.min(f11, 407.0f))) / 814.0f, 0, 0, 0, 0, this.l, 15);
                i2 = i;
                i3 = 0;
            } else {
                int i13 = 4;
                if (z7 || !(size == 2 || size == 3 || size == 4)) {
                    int size2 = arrayList3.size();
                    float[] fArr = new float[size2];
                    for (int i14 = 0; i14 < size; i14++) {
                        if (f10 > 1.1f) {
                            fArr[i14] = Math.max(1.0f, ((xb7) arrayList3.get(i14)).g);
                        } else {
                            fArr[i14] = Math.min(1.0f, ((xb7) arrayList3.get(i14)).g);
                        }
                        fArr[i14] = Math.max(0.66667f, Math.min(1.7f, fArr[i14]));
                    }
                    ArrayList arrayList6 = new ArrayList();
                    for (int i15 = 1; i15 < size2; i15++) {
                        int i16 = size2 - i15;
                        if (i15 <= 3 && i16 <= 3) {
                            float f12 = f(0, i15, fArr);
                            float f13 = f(i15, size2, fArr);
                            yb7 yb7Var = new yb7();
                            yb7Var.a = new int[]{i15, i16};
                            yb7Var.b = new float[]{f12, f13};
                            arrayList6.add(yb7Var);
                        }
                    }
                    int i17 = 1;
                    while (i17 < size2 - 1) {
                        int i18 = 1;
                        while (true) {
                            int i19 = size2 - i17;
                            if (i18 < i19) {
                                int i20 = i19 - i18;
                                if (i17 <= 3) {
                                    if (f10 >= 0.85f) {
                                        i13 = 3;
                                    }
                                    if (i18 <= i13 && i20 <= 3) {
                                        float f14 = f(0, i17, fArr);
                                        int i21 = i17 + i18;
                                        float f15 = f(i17, i21, fArr);
                                        float f16 = f(i21, size2, fArr);
                                        yb7 yb7Var2 = new yb7();
                                        yb7Var2.a = new int[]{i17, i18, i20};
                                        i8 = i;
                                        yb7Var2.b = new float[]{f14, f15, f16};
                                        arrayList6.add(yb7Var2);
                                        i18++;
                                        i = i8;
                                        i13 = 4;
                                    }
                                }
                                i8 = i;
                                i18++;
                                i = i8;
                                i13 = 4;
                            }
                        }
                        i17++;
                        i13 = 4;
                    }
                    i2 = i;
                    int i22 = 1;
                    while (i22 < size2 - 2) {
                        int i23 = 1;
                        while (true) {
                            int i24 = size2 - i22;
                            if (i23 < i24) {
                                int i25 = 1;
                                while (true) {
                                    int i26 = i24 - i23;
                                    if (i25 < i26) {
                                        int i27 = i26 - i25;
                                        if (i22 > 3 || i23 > 3 || i25 > 3 || i27 > 3) {
                                            i6 = i22;
                                            i7 = i24;
                                        } else {
                                            float f17 = f(0, i22, fArr);
                                            int i28 = i22 + i23;
                                            float f18 = f(i22, i28, fArr);
                                            i7 = i24;
                                            int i29 = i28 + i25;
                                            float f19 = f(i28, i29, fArr);
                                            float f20 = f(i29, size2, fArr);
                                            yb7 yb7Var3 = new yb7();
                                            yb7Var3.a = new int[]{i22, i23, i25, i27};
                                            i6 = i22;
                                            yb7Var3.b = new float[]{f17, f18, f19, f20};
                                            arrayList6.add(yb7Var3);
                                        }
                                        i25++;
                                        i22 = i6;
                                        i24 = i7;
                                    }
                                }
                                i23++;
                            }
                        }
                        i22++;
                    }
                    float f21 = (this.l / 3) << 2;
                    float f22 = 0.0f;
                    yb7 yb7Var4 = null;
                    int i30 = 0;
                    while (i30 < arrayList6.size()) {
                        yb7 yb7Var5 = (yb7) arrayList6.get(i30);
                        float f23 = Float.MAX_VALUE;
                        float f24 = 0.0f;
                        int i31 = 0;
                        while (true) {
                            float[] fArr2 = yb7Var5.b;
                            f = f21;
                            if (i31 >= fArr2.length) {
                                break;
                            }
                            float f25 = fArr2[i31];
                            f24 += f25;
                            if (f25 < f23) {
                                f23 = f25;
                            }
                            i31++;
                            f21 = f;
                        }
                        float abs = Math.abs(f24 - f);
                        int[] iArr = yb7Var5.a;
                        if (iArr.length > 1) {
                            int i32 = iArr[0];
                            int i33 = iArr[1];
                            if (i32 <= i33) {
                                i5 = i30;
                                if (iArr.length > 2) {
                                }
                                if (iArr.length > 3) {
                                }
                            } else {
                                i5 = i30;
                            }
                            f2 = abs * 1.2f;
                            if (f23 < min) {
                                f2 *= 1.5f;
                            }
                            if (yb7Var4 != null || f2 < f22) {
                                f22 = f2;
                                yb7Var4 = yb7Var5;
                            }
                            i30 = i5 + 1;
                            f21 = f;
                        } else {
                            i5 = i30;
                        }
                        f2 = abs;
                        if (f23 < min) {
                        }
                        if (yb7Var4 != null) {
                        }
                        f22 = f2;
                        yb7Var4 = yb7Var5;
                        i30 = i5 + 1;
                        f21 = f;
                    }
                    if (yb7Var4 == null) {
                        return;
                    }
                    int[] iArr2 = yb7Var4.a;
                    int i34 = 0;
                    int i35 = 0;
                    int i36 = 0;
                    while (i34 < iArr2.length) {
                        int i37 = iArr2[i34];
                        float f26 = yb7Var4.b[i34];
                        int i38 = this.l;
                        int i39 = i37 - 1;
                        i35 = Math.max(i35, i39);
                        yb7 yb7Var6 = yb7Var4;
                        int i40 = i38;
                        int i41 = 0;
                        int i42 = i36;
                        xb7 xb7Var5 = null;
                        while (i41 < i37) {
                            int i43 = i35;
                            int i44 = (int) (fArr[i42] * f26);
                            i40 -= i44;
                            xb7 xb7Var6 = (xb7) arrayList3.get(i42);
                            int i45 = i34 == 0 ? 4 : 0;
                            if (i34 == iArr2.length - 1) {
                                i45 |= 8;
                            }
                            if (i41 == 0) {
                                i45 |= 1;
                                if (z8) {
                                    xb7Var5 = xb7Var6;
                                }
                            }
                            if (i41 == i39) {
                                i45 |= 2;
                                if (!z8) {
                                    i4 = i45;
                                    xb7Var5 = xb7Var6;
                                    int i46 = i41;
                                    xb7Var6.a(Math.max(M4, f26 / 814.0f), i46, i41, i34, i34, i44, i4);
                                    i42++;
                                    i41 = i46 + 1;
                                    i35 = i43;
                                }
                            }
                            i4 = i45;
                            int i462 = i41;
                            xb7Var6.a(Math.max(M4, f26 / 814.0f), i462, i41, i34, i34, i44, i4);
                            i42++;
                            i41 = i462 + 1;
                            i35 = i43;
                        }
                        xb7Var5.e += i40;
                        xb7Var5.i += i40;
                        i34++;
                        i36 = i42;
                        yb7Var4 = yb7Var6;
                    }
                    i3 = i35;
                } else if (size == 2) {
                    xb7 xb7Var7 = (xb7) arrayList3.get(0);
                    xb7 xb7Var8 = (xb7) arrayList3.get(1);
                    String sb2 = sb.toString();
                    if (sb2.equals("ww") && f10 > f9 * 1.4d) {
                        float f27 = xb7Var7.g;
                        float f28 = xb7Var8.g;
                        if (f27 - f28 < 0.2d) {
                            float f29 = this.l;
                            float round = Math.round(Math.min(f29 / f27, Math.min(f29 / f28, 407.0f))) / 814.0f;
                            xb7Var7.a(round, 0, 0, 0, 0, this.l, 7);
                            xb7Var8.a(round, 0, 0, 1, 1, this.l, 11);
                            i3 = 0;
                            i2 = i;
                        }
                    }
                    if (sb2.equals("ww") || sb2.equals("qq")) {
                        int i47 = this.l / 2;
                        float f30 = i47;
                        float round2 = Math.round(Math.min(f30 / xb7Var7.g, Math.min(f30 / xb7Var8.g, 814.0f))) / 814.0f;
                        xb7Var7.a(round2, 0, 0, 0, 0, i47, 13);
                        xb7Var8.a(round2, 1, 1, 0, 0, i47, 14);
                    } else {
                        float f31 = this.l;
                        float f32 = xb7Var7.g;
                        int max = (int) Math.max(0.4f * f31, Math.round((f31 / f32) / ((1.0f / xb7Var8.g) + (1.0f / f32))));
                        int i48 = this.l - max;
                        if (i48 < min) {
                            max -= min - i48;
                        } else {
                            min = i48;
                        }
                        float min3 = Math.min(814.0f, Math.round(Math.min(min / xb7Var7.g, max / xb7Var8.g))) / 814.0f;
                        xb7Var7.a(min3, 0, 0, 0, 0, min, 13);
                        xb7Var8.a(min3, 1, 1, 0, 0, max, 14);
                    }
                    i3 = 1;
                    i2 = i;
                } else if (size == 3) {
                    xb7 xb7Var9 = (xb7) arrayList3.get(0);
                    xb7 xb7Var10 = (xb7) arrayList3.get(1);
                    xb7 xb7Var11 = (xb7) arrayList3.get(2);
                    if (sb.charAt(0) == 'n') {
                        float f33 = xb7Var10.g;
                        float min4 = Math.min(407.0f, Math.round((this.l * f33) / (xb7Var11.g + f33)));
                        int max2 = (int) Math.max(min, Math.min(this.l * 0.5f, Math.round(Math.min(xb7Var11.g * min4, xb7Var10.g * r11))));
                        int round3 = Math.round(Math.min((xb7Var9.g * 814.0f) + i12, this.l - max2));
                        xb7Var9.a(1.0f, 0, 0, 0, 1, round3, 13);
                        float f34 = (814.0f - min4) / 814.0f;
                        xb7Var10.a(f34, 1, 1, 0, 0, max2, 6);
                        float f35 = min4 / 814.0f;
                        xb7Var11.a(f35, 0, 1, 1, 1, max2, 10);
                        int i49 = this.l;
                        xb7Var11.i = i49;
                        xb7Var9.m = new float[]{f35, f34};
                        if (z8) {
                            xb7Var9.i = i49 - max2;
                        } else {
                            xb7Var10.i = i49 - round3;
                            xb7Var11.j = round3;
                        }
                        this.b = true;
                    } else {
                        float round4 = Math.round(Math.min(this.l / xb7Var9.g, 537.24005f)) / 814.0f;
                        xb7Var9.a(round4, 0, 1, 0, 0, this.l, 7);
                        int i50 = this.l / 2;
                        float f36 = i50;
                        float min5 = Math.min(814.0f - round4, Math.round(Math.min(f36 / xb7Var10.g, f36 / xb7Var11.g))) / 814.0f;
                        float f37 = min5 < M4 ? M4 : min5;
                        xb7Var10.a(f37, 0, 0, 1, 1, i50, 9);
                        xb7Var11.a(f37, 1, 1, 1, 1, i50, 10);
                    }
                    i2 = i;
                    i3 = 1;
                } else {
                    xb7 xb7Var12 = (xb7) arrayList3.get(0);
                    xb7 xb7Var13 = (xb7) arrayList3.get(1);
                    xb7 xb7Var14 = (xb7) arrayList3.get(2);
                    xb7 xb7Var15 = (xb7) arrayList3.get(3);
                    if (sb.charAt(0) == 'w') {
                        float round5 = Math.round(Math.min(this.l / xb7Var12.g, 537.24005f)) / 814.0f;
                        xb7Var12.a(round5, 0, 2, 0, 0, this.l, 7);
                        float round6 = Math.round(this.l / ((xb7Var13.g + xb7Var14.g) + xb7Var15.g));
                        float f38 = min;
                        int max3 = (int) Math.max(f38, Math.min(this.l * 0.4f, xb7Var13.g * round6));
                        int max4 = (int) Math.max(Math.max(f38, this.l * 0.33f), xb7Var15.g * round6);
                        int i51 = (this.l - max3) - max4;
                        if (i51 < bm.M(58.0f)) {
                            int M5 = bm.M(58.0f) - i51;
                            i51 = bm.M(58.0f);
                            int i52 = M5 / 2;
                            max3 -= i52;
                            max4 -= M5 - i52;
                        }
                        int i53 = max4;
                        int i54 = max3;
                        float min6 = Math.min(814.0f - round5, round6) / 814.0f;
                        float f39 = min6 < M4 ? M4 : min6;
                        xb7Var13.a(f39, 0, 0, 1, 1, i54, 9);
                        xb7Var14.a(f39, 1, 1, 1, 1, i51, 8);
                        xb7Var15.a(f39, 2, 2, 1, 1, i53, 10);
                        i3 = 2;
                        i2 = i;
                    } else {
                        int max5 = Math.max(min, Math.round(814.0f / ((1.0f / xb7Var15.g) + ((1.0f / xb7Var14.g) + (1.0f / xb7Var13.g)))));
                        float f40 = M;
                        float f41 = max5;
                        float min7 = Math.min(0.33f, Math.max(f40, f41 / xb7Var13.g) / 814.0f);
                        float min8 = Math.min(0.33f, Math.max(f40, f41 / xb7Var14.g) / 814.0f);
                        float f42 = (1.0f - min7) - min8;
                        int round7 = Math.round(Math.min((xb7Var12.g * 814.0f) + i12, this.l - max5));
                        xb7Var12.a(min7 + min8 + f42, 0, 0, 0, 2, round7, 13);
                        xb7Var13.a(min7, 1, 1, 0, 0, max5, 6);
                        xb7Var14.a(min8, 0, 1, 1, 1, max5, 2);
                        xb7Var14.i = this.l;
                        xb7Var15.a(f42, 0, 1, 2, 2, max5, 10);
                        int i55 = this.l;
                        xb7Var15.i = i55;
                        if (z8) {
                            xb7Var12.i = i55 - max5;
                        } else {
                            xb7Var13.i = i55 - round7;
                            xb7Var14.j = round7;
                            xb7Var15.j = round7;
                        }
                        xb7Var12.m = new float[]{min7, min8, f42};
                        this.b = true;
                        i3 = 1;
                        i2 = i;
                    }
                }
            }
            if (z8 || arrayList5.isEmpty()) {
                arrayList = arrayList5;
            } else {
                arrayList = arrayList5;
                if (((fc7) arrayList.get(0)).Y2()) {
                    z = true;
                    i9 = 0;
                    while (true) {
                        f3 = 1000.0f;
                        if (i9 < size) {
                            break;
                        }
                        xb7 xb7Var16 = (xb7) arrayList3.get(i9);
                        if (z8) {
                            if (xb7Var16.a == 0) {
                                xb7Var16.i += i2;
                            }
                            if ((xb7Var16.l & 2) != 0) {
                                xb7Var16.k = true;
                            }
                        } else {
                            if (xb7Var16.b == i3 || (xb7Var16.l & 2) != 0) {
                                xb7Var16.i += i2;
                            }
                            if ((xb7Var16.l & 1) != 0) {
                                xb7Var16.k = true;
                            }
                        }
                        fc7 fc7Var2 = (fc7) arrayList.get(i9);
                        int round8 = z ? this.b ? Math.round((fc7Var2.A0() * 1000.0f) / d()) : 0 : xw7.s1;
                        if (!z8 && round8 > 0 && (z || fc7Var2.x5())) {
                            if (xb7Var16.k) {
                                int i56 = xb7Var16.i;
                                if (i56 != 1000) {
                                    xb7Var16.i = i56 + round8;
                                }
                                xb7Var16.e += round8;
                            } else if ((xb7Var16.l & 2) != 0) {
                                int i57 = xb7Var16.i;
                                if (i57 != 1000) {
                                    xb7Var16.i = i57 - round8;
                                } else {
                                    int i58 = xb7Var16.j;
                                    if (i58 != 0) {
                                        xb7Var16.j = i58 + round8;
                                    }
                                }
                            }
                        }
                        i9++;
                    }
                    if (z || this.b) {
                    }
                    int d = d();
                    float B0 = ((fc7) arrayList.get(0)).B0() + ((fc7) arrayList.get(0)).A0() + (bm.M(16.0f) - Math.round(bm.O(0.75f)));
                    float M6 = bm.M(3.0f);
                    float f43 = d;
                    int i59 = 0;
                    float M7 = (((f43 - B0) - bm.M(16.0f)) - ((fc7) arrayList.get(0)).B0()) - (((fc7) arrayList.get(0)).X2 ? bm.M(71.0f) : 0);
                    int i60 = 0;
                    while (i60 < size) {
                        xb7 xb7Var17 = (xb7) arrayList3.get(i60);
                        if ((xb7Var17.l & 1) == 0) {
                            f4 = f3;
                        } else {
                            int i61 = i59;
                            int i62 = i61;
                            while (i61 < size) {
                                xb7 xb7Var18 = (xb7) arrayList3.get(i61);
                                float f44 = f3;
                                if (xb7Var18.c == xb7Var17.c) {
                                    i62 += xb7Var18.e;
                                }
                                i61++;
                                f3 = f44;
                            }
                            f4 = f3;
                            if (i62 > 0) {
                                float f45 = M7 / i62;
                                ArrayList arrayList7 = new ArrayList();
                                for (int i63 = i59; i63 < size; i63++) {
                                    xb7 xb7Var19 = (xb7) arrayList3.get(i63);
                                    if (xb7Var19.c == xb7Var17.c) {
                                        arrayList7.add(xb7Var19);
                                    }
                                }
                                Collections.sort(arrayList7, new ig6((byte) 14));
                                int i64 = i59;
                                int i65 = i64;
                                int i66 = i65;
                                while (i64 < arrayList7.size()) {
                                    xb7 xb7Var20 = (xb7) arrayList7.get(i64);
                                    int i67 = i64 == arrayList7.size() + (-1) ? 1 : i59;
                                    xb7Var20.s = f45;
                                    xb7Var20.p = (i65 * f45) + B0;
                                    int i68 = xb7Var20.e;
                                    i65 += i68;
                                    xb7Var20.q = (i68 * f45) - (i67 != 0 ? 0.0f : M6);
                                    int round9 = i67 != 0 ? 1000 : Math.round(((((i65 * f45) + B0) - (M6 / 2.0f)) * f4) / f43);
                                    xb7Var20.i = round9 - i66;
                                    xb7Var20.r = (i66 * d) / f4;
                                    i64++;
                                    i66 = round9;
                                    i59 = 0;
                                }
                            }
                        }
                        i60++;
                        f3 = f4;
                        i59 = 0;
                    }
                    return;
                }
            }
            z = false;
            i9 = 0;
            while (true) {
                f3 = 1000.0f;
                if (i9 < size) {
                }
                i9++;
            }
            if (z) {
            }
        }
    }

    public final fc7 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            fc7 fc7Var = (fc7) arrayList.get(i2);
            xb7 xb7Var = (xb7) hashMap.get(fc7Var);
            if (xb7Var != null && (xb7Var.l & i) == i) {
                return fc7Var;
            }
        }
        return null;
    }

    public final fc7 c() {
        return b(this.n ? 10 : 5);
    }

    public final xb7 e(fc7 fc7Var) {
        if (fc7Var == null) {
            return null;
        }
        xb7 xb7Var = (xb7) this.f.get(fc7Var);
        if (xb7Var != null) {
            return xb7Var;
        }
        return (xb7) this.g.f(fc7Var.i1());
    }

    public final float f(int i, int i2, float[] fArr) {
        float f = 0.0f;
        while (i < i2) {
            f += fArr[i];
            i++;
        }
        return this.l / f;
    }
}
