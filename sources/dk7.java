// default package

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Trace;
import android.view.Surface;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.nio.ShortBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class dk7 implements py2, Continuation, d8c, f9d, ml0, SuccessContinuation, lva, z30, h33, np6 {
    public final /* synthetic */ byte a;
    public static final dk7 b = new dk7(1);
    public static final dk7 c = new dk7(2);
    public static final dk7 d = new dk7(3);
    public static final /* synthetic */ dk7 e = new dk7(4);
    public static final dk7 f = new dk7(5);
    public static final dk7 h = new dk7(6);
    public static final dk7 n = new dk7(7);
    public static final dk7 r = new dk7(8);
    public static final dk7 s = new dk7(9);
    public static final dk7 w = new dk7(10);
    public static final /* synthetic */ dk7 x = new dk7(11);
    public static final dk7 y = new dk7(12);
    public static final /* synthetic */ dk7 E = new dk7(13);

    public /* synthetic */ dk7(byte b2) {
        this.a = b2;
    }

    public static MediaCodec b(dp dpVar) {
        String str = ((sp6) dpVar.a).a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;
    }

    @Override // ml0
    public final int K1() {
        return 0;
    }

    @Override // ml0
    public final int V() {
        return 0;
    }

    @Override // np6
    public final op6 a(dp dpVar) {
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = b(dpVar);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) dpVar.d;
            mediaCodec.configure((MediaFormat) dpVar.b, surface, (MediaCrypto) dpVar.e, (surface == null && ((sp6) dpVar.a).h && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            return new xlb(mediaCodec, (ll6) dpVar.f);
        } catch (IOException | RuntimeException e2) {
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e2;
        }
    }

    @Override // d8c
    public final Object apply(Object obj) {
        switch (this.a) {
        }
        return (byte[]) obj;
    }

    public boolean c(CharSequence charSequence) {
        return false;
    }

    @Override // ml0
    public final int g0() {
        return 0;
    }

    @Override // ml0
    public final float g1() {
        return 0.0f;
    }

    @Override // ml0
    public final int h1() {
        return 0;
    }

    @Override // lva
    public final StackTraceElement[] n(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v23, types: [g5b] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v5, types: [bk0] */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // f9d
    public final ck0 p(String str, lf0 lf0Var, EnumMap enumMap) {
        int i;
        int i2;
        int i3;
        int i4;
        bk0 bk0Var;
        int i5;
        int i6;
        int i7;
        int i8;
        bk0 b2;
        int i9;
        int i10;
        int i11;
        int length;
        fra fraVar;
        q44 q44Var = q44.b;
        ck0 ck0Var = null;
        Charset forName = enumMap.containsKey(q44Var) ? Charset.forName(enumMap.get(q44Var).toString()) : null;
        q44 q44Var2 = q44.a;
        int parseInt = enumMap.containsKey(q44Var2) ? Integer.parseInt(enumMap.get(q44Var2).toString()) : 33;
        q44 q44Var3 = q44.n;
        byte b3 = 0;
        int parseInt2 = enumMap.containsKey(q44Var3) ? Integer.parseInt(enumMap.get(q44Var3).toString()) : 0;
        if (lf0Var != lf0.a) {
            te6.h(lf0Var, "Can only encode AZTEC, but got ");
            return null;
        }
        byte[] bytes = str.getBytes(forName != null ? forName : StandardCharsets.ISO_8859_1);
        g5b g5bVar = g5b.f;
        int i12 = 4;
        int i13 = 2;
        byte b4 = 46;
        int i14 = 3;
        if (forName != null) {
            xk1 a = xk1.a(forName);
            if (a == null) {
                te6.h(forName, "No ECI code for character set ");
                return null;
            }
            int i15 = a.a[0];
            dzb dzbVar = g5bVar.e(4, 0).b;
            if (i15 < 0) {
                dzbVar.getClass();
                fraVar = new fra(dzbVar, 0, 3);
                length = 3;
            } else {
                if (i15 > 999999) {
                    te6.i("ECI code must be between 0 and 999999");
                    return null;
                }
                byte[] bytes2 = Integer.toString(i15).getBytes(StandardCharsets.ISO_8859_1);
                int length2 = bytes2.length;
                dzbVar.getClass();
                fra fraVar2 = new fra(dzbVar, length2, 3);
                int length3 = bytes2.length;
                int i16 = 0;
                while (i16 < length3) {
                    fra fraVar3 = new fra(fraVar2, bytes2[i16] - 46, 4);
                    i16++;
                    fraVar2 = fraVar3;
                }
                length = (bytes2.length << 2) + 3;
                fraVar = fraVar2;
            }
            g5bVar = new g5b(fraVar, g5bVar.a, 0, g5bVar.d + length);
        }
        List<g5b> singletonList = Collections.singletonList(g5bVar);
        int i17 = 0;
        while (true) {
            boolean z = true;
            if (i17 >= bytes.length) {
                break;
            }
            int i18 = i17 + 1;
            ck0 ck0Var2 = ck0Var;
            byte b5 = i18 < bytes.length ? bytes[i18] : b3;
            byte b6 = bytes[i17];
            if (b6 == 13) {
                if (b5 == 10) {
                    i11 = i13;
                }
                i11 = 0;
            } else if (b6 == 44) {
                if (b5 == 32) {
                    i11 = i12;
                }
                i11 = 0;
            } else if (b6 != b4) {
                if (b6 == 58 && b5 == 32) {
                    i11 = 5;
                }
                i11 = 0;
            } else {
                if (b5 == 32) {
                    i11 = 3;
                }
                i11 = 0;
            }
            if (i11 > 0) {
                LinkedList linkedList = new LinkedList();
                for (g5b g5bVar2 : singletonList) {
                    g5b b7 = g5bVar2.b(i17);
                    linkedList.add(b7.d(i12, i11));
                    if (g5bVar2.a != i12) {
                        linkedList.add(b7.e(i12, i11));
                    }
                    if (i11 == 3 || i11 == i12) {
                        linkedList.add(b7.d(i13, 16 - i11).d(i13, 1));
                    }
                    if (g5bVar2.c > 0) {
                        linkedList.add(g5bVar2.a(i17).a(i18));
                    }
                }
                singletonList = aj5.a(linkedList);
                i17 = i18;
            } else {
                LinkedList linkedList2 = new LinkedList();
                for (g5b g5bVar3 : singletonList) {
                    char c2 = (char) (bytes[i17] & 255);
                    int[][] iArr = aj5.c;
                    int i19 = g5bVar3.a;
                    boolean z2 = iArr[i19][c2] > 0 ? z : false;
                    Object obj = ck0Var2;
                    int i20 = 0;
                    while (i20 <= i12) {
                        boolean z3 = z;
                        int i21 = iArr[i20][c2];
                        Object obj2 = obj;
                        if (i21 > 0) {
                            if (obj == null) {
                                obj2 = g5bVar3.b(i17);
                            }
                            ?? r6 = obj2;
                            if (!z2 || i20 == i19 || i20 == i13) {
                                linkedList2.add(r6.d(i20, i21));
                            }
                            if (!z2 && aj5.d[i19][i20] >= 0) {
                                linkedList2.add(r6.e(i20, i21));
                            }
                            obj = r6;
                        }
                        i20++;
                        z = z3;
                        i12 = 4;
                        i13 = 2;
                        obj = obj;
                    }
                    boolean z4 = z;
                    if (g5bVar3.c > 0 || iArr[i19][c2] == 0) {
                        linkedList2.add(g5bVar3.a(i17));
                    }
                    z = z4;
                    i12 = 4;
                    i13 = 2;
                }
                singletonList = aj5.a(linkedList2);
            }
            i17++;
            i12 = 4;
            b3 = 0;
            i13 = 2;
            b4 = 46;
            ck0Var = ck0Var2;
        }
        ck0 ck0Var3 = ck0Var;
        int i22 = 1;
        g5b g5bVar4 = (g5b) Collections.min(singletonList, new rx6((byte) 8));
        g5bVar4.getClass();
        ArrayList arrayList = new ArrayList();
        for (dzb dzbVar2 = g5bVar4.b(bytes.length).b; dzbVar2 != null; dzbVar2 = dzbVar2.a) {
            arrayList.add(dzbVar2);
        }
        bk0 bk0Var2 = new bk0();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((dzb) arrayList.get(size)).a(bk0Var2, bytes);
        }
        int i23 = bk0Var2.b;
        int i24 = 11;
        int z5 = rw6.z(i23, parseInt, 100, 11);
        int i25 = i23 + z5;
        int[] iArr2 = ijd.a;
        if (parseInt2 == 0) {
            ?? r8 = ck0Var3;
            int i26 = 0;
            int i27 = 0;
            while (i26 <= 32) {
                int i28 = i26 <= i14 ? i22 : 0;
                if (i28 != 0) {
                    i = i26 + 1;
                    i2 = 88;
                } else {
                    i = i26;
                    i2 = or7.w1;
                }
                int i29 = (i2 + (i << 4)) * i;
                if (i25 > i29) {
                    i8 = i22;
                    i3 = i27;
                } else {
                    if (r8 == 0 || i27 != iArr2[i]) {
                        i3 = iArr2[i];
                        r8 = ijd.c(bk0Var2, i3);
                    } else {
                        i3 = i27;
                        r8 = r8;
                    }
                    int i30 = i29 - (i29 % i3);
                    if ((i28 == 0 || r8.b <= (i3 << 6)) && r8.b + z5 <= i30) {
                        i4 = i3;
                        bk0Var = r8;
                        i5 = i28;
                        i6 = i;
                        i7 = i29;
                    } else {
                        i8 = i22;
                    }
                }
                i26++;
                i22 = i8;
                i14 = 3;
                i27 = i3;
                r8 = r8;
            }
            te6.i("Data too large for an Aztec code");
            return ck0Var3;
        }
        i5 = parseInt2 < 0 ? 1 : 0;
        i6 = Math.abs(parseInt2);
        if (i6 > (i5 != 0 ? 4 : 32)) {
            te6.i(nf4.o(parseInt2, "Illegal value ", " for layers"));
            return ck0Var3;
        }
        i7 = ((i5 != 0 ? 88 : or7.w1) + (i6 << 4)) * i6;
        i4 = iArr2[i6];
        int i31 = i7 - (i7 % i4);
        bk0Var = ijd.c(bk0Var2, i4);
        int i32 = bk0Var.b;
        if (z5 + i32 > i31) {
            te6.i("Data to large for user specified layer");
            return ck0Var3;
        }
        if (i5 != 0 && i32 > (i4 << 6)) {
            te6.i("Data to large for user specified layer");
            return ck0Var3;
        }
        bk0 b8 = ijd.b(bk0Var, i7, i4);
        int i33 = bk0Var.b / i4;
        bk0 bk0Var3 = new bk0();
        if (i5 != 0) {
            bk0Var3.b(i6 - 1, 2);
            bk0Var3.b(i33 - 1, 6);
            b2 = ijd.b(bk0Var3, 28, 4);
        } else {
            bk0Var3.b(i6 - 1, 5);
            bk0Var3.b(i33 - 1, 11);
            b2 = ijd.b(bk0Var3, 40, 4);
            i24 = 14;
        }
        int i34 = i24 + (i6 << 2);
        int[] iArr3 = new int[i34];
        if (i5 != 0) {
            for (int i35 = 0; i35 < i34; i35++) {
                iArr3[i35] = i35;
            }
            i9 = i34;
        } else {
            int i36 = i34 / 2;
            i9 = i34 + 1 + (((i36 - 1) / 15) << 1);
            int i37 = i9 / 2;
            for (int i38 = 0; i38 < i36; i38++) {
                iArr3[(i36 - i38) - 1] = (i37 - r10) - 1;
                iArr3[i36 + i38] = (i38 / 15) + i38 + i37 + 1;
            }
        }
        ck0 ck0Var4 = new ck0(i9, i9);
        int i39 = 0;
        int i40 = 0;
        while (i39 < i6) {
            int i41 = ((i6 - i39) << 2) + (i5 != 0 ? 9 : 12);
            int i42 = 0;
            while (i42 < i41) {
                int i43 = i42 << 1;
                int i44 = 0;
                while (i44 < 2) {
                    if (b8.d(i40 + i43 + i44)) {
                        int i45 = i39 << 1;
                        ck0Var4.c(iArr3[i45 + i44], iArr3[i45 + i42]);
                    }
                    if (b8.d((i41 << 1) + i40 + i43 + i44)) {
                        int i46 = i39 << 1;
                        i10 = i5;
                        ck0Var4.c(iArr3[i46 + i42], iArr3[nf4.f(i34, i22, i46, i44)]);
                    } else {
                        i10 = i5;
                    }
                    if (b8.d((i41 << 2) + i40 + i43 + i44)) {
                        int i47 = (i34 - 1) - (i39 << 1);
                        ck0Var4.c(iArr3[i47 - i44], iArr3[i47 - i42]);
                    }
                    if (b8.d((i41 * 6) + i40 + i43 + i44)) {
                        int i48 = i39 << 1;
                        ck0Var4.c(iArr3[((i34 - 1) - i48) - i42], iArr3[i48 + i44]);
                    }
                    i44++;
                    i5 = i10;
                    i22 = 1;
                }
                i42++;
                i22 = 1;
            }
            i40 += i41 << 3;
            i39++;
            i22 = 1;
        }
        int i49 = i5;
        int i50 = i9 / 2;
        int i51 = 0;
        if (i49 != 0) {
            while (i51 < 7) {
                int i52 = (i50 - 3) + i51;
                if (b2.d(i51)) {
                    ck0Var4.c(i52, i50 - 5);
                }
                if (b2.d(i51 + 7)) {
                    ck0Var4.c(i50 + 5, i52);
                }
                if (b2.d(20 - i51)) {
                    ck0Var4.c(i52, i50 + 5);
                }
                if (b2.d(27 - i51)) {
                    ck0Var4.c(i50 - 5, i52);
                }
                i51++;
            }
        } else {
            while (i51 < 10) {
                int i53 = (i51 / 5) + (i50 - 5) + i51;
                if (b2.d(i51)) {
                    ck0Var4.c(i53, i50 - 7);
                }
                if (b2.d(i51 + 10)) {
                    ck0Var4.c(i50 + 7, i53);
                }
                if (b2.d(29 - i51)) {
                    ck0Var4.c(i53, i50 + 7);
                }
                if (b2.d(39 - i51)) {
                    ck0Var4.c(i50 - 7, i53);
                }
                i51++;
            }
        }
        if (i49 != 0) {
            ijd.a(ck0Var4, i50, 5);
        } else {
            ijd.a(ck0Var4, i50, 7);
            int i54 = 0;
            int i55 = 0;
            while (i54 < (i34 / 2) - 1) {
                for (int i56 = i50 & 1; i56 < i9; i56 += 2) {
                    int i57 = i50 - i55;
                    ck0Var4.c(i57, i56);
                    int i58 = i50 + i55;
                    ck0Var4.c(i58, i56);
                    ck0Var4.c(i56, i57);
                    ck0Var4.c(i56, i58);
                }
                i54 += 15;
                i55 += 16;
            }
        }
        int i59 = ck0Var4.a;
        int i60 = ck0Var4.b;
        int max = Math.max(0, i59);
        int max2 = Math.max(0, i60);
        int min = Math.min(max / i59, max2 / i60);
        int i61 = (max - (i59 * min)) / 2;
        int i62 = (max2 - (i60 * min)) / 2;
        ck0 ck0Var5 = new ck0(max, max2);
        int i63 = 0;
        while (i63 < i60) {
            int i64 = i61;
            int i65 = 0;
            while (i65 < i59) {
                if (ck0Var4.b(i65, i63)) {
                    ck0Var5.d(i64, i62, min, min);
                }
                i65++;
                i64 += min;
            }
            i63++;
            i62 += min;
        }
        return ck0Var5;
    }

    @Override // ml0
    public final int r1() {
        return 0;
    }

    @Override // z30
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            te6.i("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        return Tasks.forResult(Boolean.TRUE);
    }

    @Override // ml0
    public final int u0() {
        return 0;
    }

    @Override // ml0
    public final float w0() {
        return -1.0f;
    }

    @Override // ml0
    public final float y0() {
        return -1.0f;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        yn ynVar = nc4.r;
        return null;
    }
}
