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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class hn7 implements c03, Continuation, edc, led, jm0, SuccessContinuation, d0b, y40, w43, at6 {
    public final /* synthetic */ byte a;
    public static final hn7 b = new hn7(1);
    public static final hn7 c = new hn7(2);
    public static final hn7 d = new hn7(3);
    public static final /* synthetic */ hn7 e = new hn7(4);
    public static final hn7 f = new hn7(5);
    public static final hn7 h = new hn7(6);
    public static final hn7 n = new hn7(7);
    public static final hn7 r = new hn7(8);
    public static final hn7 s = new hn7(9);
    public static final hn7 w = new hn7(10);
    public static final /* synthetic */ hn7 x = new hn7(11);
    public static final hn7 y = new hn7(12);
    public static final /* synthetic */ hn7 E = new hn7(13);

    public /* synthetic */ hn7(byte b2) {
        this.a = b2;
    }

    public static MediaCodec b(eq eqVar) {
        String str = ((ft6) eqVar.a).a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;
    }

    @Override // jm0
    public final int A0() {
        return 0;
    }

    @Override // jm0
    public final float J0() {
        return -1.0f;
    }

    @Override // jm0
    public final float K0() {
        return -1.0f;
    }

    @Override // jm0
    public final int K1() {
        return 0;
    }

    @Override // jm0
    public final int M() {
        return 0;
    }

    @Override // at6
    public final bt6 a(eq eqVar) {
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = b(eqVar);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) eqVar.d;
            mediaCodec.configure((MediaFormat) eqVar.b, surface, (MediaCrypto) eqVar.e, (surface == null && ((ft6) eqVar.a).h && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            return new vqb(mediaCodec, (zo6) eqVar.f);
        } catch (IOException | RuntimeException e2) {
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e2;
        }
    }

    @Override // edc
    public final Object apply(Object obj) {
        switch (this.a) {
        }
        return (byte[]) obj;
    }

    public boolean c(CharSequence charSequence) {
        return false;
    }

    @Override // jm0
    public final float c1() {
        return 0.0f;
    }

    @Override // jm0
    public final int g1() {
        return 0;
    }

    @Override // y40
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            gi6.j("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override // jm0
    public final int h1() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v23, types: [dab] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v5, types: [al0] */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // led
    public final bl0 i(String str, kg0 kg0Var, EnumMap enumMap) {
        int i;
        int i2;
        int i3;
        int i4;
        al0 al0Var;
        boolean z;
        int i5;
        int i6;
        al0 b2;
        int i7;
        int i8;
        int length;
        wva wvaVar;
        i64 i64Var = i64.b;
        bl0 bl0Var = null;
        Charset forName = enumMap.containsKey(i64Var) ? Charset.forName(enumMap.get(i64Var).toString()) : null;
        i64 i64Var2 = i64.a;
        int parseInt = enumMap.containsKey(i64Var2) ? Integer.parseInt(enumMap.get(i64Var2).toString()) : 33;
        i64 i64Var3 = i64.n;
        byte b3 = 0;
        int parseInt2 = enumMap.containsKey(i64Var3) ? Integer.parseInt(enumMap.get(i64Var3).toString()) : 0;
        if (kg0Var != kg0.a) {
            gi6.i(kg0Var, "Can only encode AZTEC, but got ");
            return null;
        }
        byte[] bytes = str.getBytes(forName != null ? forName : StandardCharsets.ISO_8859_1);
        dab dabVar = dab.f;
        int i9 = 4;
        int i10 = 2;
        byte b4 = 46;
        int i11 = 3;
        if (forName != null) {
            vl1 a = vl1.a(forName);
            if (a == null) {
                gi6.i(forName, "No ECI code for character set ");
                return null;
            }
            int i12 = a.a[0];
            f4c f4cVar = dabVar.e(4, 0).b;
            if (i12 < 0) {
                f4cVar.getClass();
                wvaVar = new wva(f4cVar, 0, 3);
                length = 3;
            } else {
                if (i12 > 999999) {
                    gi6.j("ECI code must be between 0 and 999999");
                    return null;
                }
                byte[] bytes2 = Integer.toString(i12).getBytes(StandardCharsets.ISO_8859_1);
                int length2 = bytes2.length;
                f4cVar.getClass();
                wva wvaVar2 = new wva(f4cVar, length2, 3);
                int length3 = bytes2.length;
                int i13 = 0;
                while (i13 < length3) {
                    wva wvaVar3 = new wva(wvaVar2, bytes2[i13] - 46, 4);
                    i13++;
                    wvaVar2 = wvaVar3;
                }
                length = (bytes2.length << 2) + 3;
                wvaVar = wvaVar2;
            }
            dabVar = new dab(wvaVar, dabVar.a, 0, dabVar.d + length);
        }
        List<dab> singletonList = Collections.singletonList(dabVar);
        int i14 = 0;
        while (true) {
            boolean z2 = true;
            if (i14 >= bytes.length) {
                break;
            }
            int i15 = i14 + 1;
            bl0 bl0Var2 = bl0Var;
            byte b5 = i15 < bytes.length ? bytes[i15] : b3;
            byte b6 = bytes[i14];
            if (b6 == 13) {
                if (b5 == 10) {
                    i8 = i10;
                }
                i8 = 0;
            } else if (b6 == 44) {
                if (b5 == 32) {
                    i8 = i9;
                }
                i8 = 0;
            } else if (b6 != b4) {
                if (b6 == 58 && b5 == 32) {
                    i8 = 5;
                }
                i8 = 0;
            } else {
                if (b5 == 32) {
                    i8 = 3;
                }
                i8 = 0;
            }
            if (i8 > 0) {
                LinkedList linkedList = new LinkedList();
                for (dab dabVar2 : singletonList) {
                    dab b7 = dabVar2.b(i14);
                    linkedList.add(b7.d(i9, i8));
                    if (dabVar2.a != i9) {
                        linkedList.add(b7.e(i9, i8));
                    }
                    if (i8 == 3 || i8 == i9) {
                        linkedList.add(b7.d(i10, 16 - i8).d(i10, 1));
                    }
                    if (dabVar2.c > 0) {
                        linkedList.add(dabVar2.a(i14).a(i15));
                    }
                }
                singletonList = km5.a(linkedList);
                i14 = i15;
            } else {
                LinkedList linkedList2 = new LinkedList();
                for (dab dabVar3 : singletonList) {
                    char c2 = (char) (bytes[i14] & 255);
                    int[][] iArr = km5.c;
                    int i16 = dabVar3.a;
                    boolean z3 = iArr[i16][c2] > 0 ? z2 : false;
                    Object obj = bl0Var2;
                    int i17 = 0;
                    while (i17 <= i9) {
                        boolean z4 = z2;
                        int i18 = iArr[i17][c2];
                        Object obj2 = obj;
                        if (i18 > 0) {
                            if (obj == null) {
                                obj2 = dabVar3.b(i14);
                            }
                            ?? r6 = obj2;
                            if (!z3 || i17 == i16 || i17 == i10) {
                                linkedList2.add(r6.d(i17, i18));
                            }
                            if (!z3 && km5.d[i16][i17] >= 0) {
                                linkedList2.add(r6.e(i17, i18));
                            }
                            obj = r6;
                        }
                        i17++;
                        z2 = z4;
                        i9 = 4;
                        i10 = 2;
                        obj = obj;
                    }
                    boolean z5 = z2;
                    if (dabVar3.c > 0 || iArr[i16][c2] == 0) {
                        linkedList2.add(dabVar3.a(i14));
                    }
                    z2 = z5;
                    i9 = 4;
                    i10 = 2;
                }
                singletonList = km5.a(linkedList2);
            }
            i14++;
            i9 = 4;
            b3 = 0;
            i10 = 2;
            b4 = 46;
            bl0Var = bl0Var2;
        }
        bl0 bl0Var3 = bl0Var;
        dab dabVar4 = (dab) Collections.min(singletonList, new s07((byte) 8));
        dabVar4.getClass();
        ArrayList arrayList = new ArrayList();
        for (f4c f4cVar2 = dabVar4.b(bytes.length).b; f4cVar2 != null; f4cVar2 = f4cVar2.a) {
            arrayList.add(f4cVar2);
        }
        al0 al0Var2 = new al0();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((f4c) arrayList.get(size)).a(al0Var2, bytes);
        }
        int i19 = al0Var2.b;
        int i20 = 11;
        int y2 = d37.y(i19, parseInt, 100, 11);
        int i21 = i19 + y2;
        int[] iArr2 = qod.a;
        if (parseInt2 == 0) {
            ?? r8 = bl0Var3;
            int i22 = 0;
            int i23 = 0;
            while (i22 <= 32) {
                boolean z6 = i22 <= i11;
                if (z6) {
                    i = i22 + 1;
                    i2 = 88;
                } else {
                    i = i22;
                    i2 = rv7.w1;
                }
                int i24 = (i2 + (i << 4)) * i;
                if (i21 > i24) {
                    i3 = i23;
                } else {
                    if (r8 == 0 || i23 != iArr2[i]) {
                        i3 = iArr2[i];
                        r8 = qod.c(al0Var2, i3);
                    } else {
                        i3 = i23;
                        r8 = r8;
                    }
                    int i25 = i24 - (i24 % i3);
                    if ((!z6 || r8.b <= (i3 << 6)) && r8.b + y2 <= i25) {
                        i4 = i3;
                        al0Var = r8;
                        z = z6;
                        i5 = i;
                        i6 = i24;
                    }
                }
                i22++;
                i11 = 3;
                i23 = i3;
                r8 = r8;
            }
            gi6.j("Data too large for an Aztec code");
            return bl0Var3;
        }
        z = parseInt2 < 0;
        i5 = Math.abs(parseInt2);
        if (i5 > (z ? 4 : 32)) {
            gi6.j(io4.n(parseInt2, "Illegal value ", " for layers"));
            return bl0Var3;
        }
        i6 = ((z ? 88 : rv7.w1) + (i5 << 4)) * i5;
        i4 = iArr2[i5];
        int i26 = i6 - (i6 % i4);
        al0Var = qod.c(al0Var2, i4);
        int i27 = al0Var.b;
        if (y2 + i27 > i26) {
            gi6.j("Data to large for user specified layer");
            return bl0Var3;
        }
        if (z && i27 > (i4 << 6)) {
            gi6.j("Data to large for user specified layer");
            return bl0Var3;
        }
        al0 b8 = qod.b(al0Var, i6, i4);
        int i28 = al0Var.b / i4;
        al0 al0Var3 = new al0();
        if (z) {
            al0Var3.b(i5 - 1, 2);
            al0Var3.b(i28 - 1, 6);
            b2 = qod.b(al0Var3, 28, 4);
        } else {
            al0Var3.b(i5 - 1, 5);
            al0Var3.b(i28 - 1, 11);
            b2 = qod.b(al0Var3, 40, 4);
            i20 = 14;
        }
        int i29 = i20 + (i5 << 2);
        int[] iArr3 = new int[i29];
        if (z) {
            for (int i30 = 0; i30 < i29; i30++) {
                iArr3[i30] = i30;
            }
            i7 = i29;
        } else {
            int i31 = i29 / 2;
            i7 = i29 + 1 + (((i31 - 1) / 15) << 1);
            int i32 = i7 / 2;
            for (int i33 = 0; i33 < i31; i33++) {
                iArr3[(i31 - i33) - 1] = (i32 - r10) - 1;
                iArr3[i31 + i33] = (i33 / 15) + i33 + i32 + 1;
            }
        }
        bl0 bl0Var4 = new bl0(i7, i7);
        int i34 = 0;
        for (int i35 = 0; i35 < i5; i35++) {
            int i36 = ((i5 - i35) << 2) + (z ? 9 : 12);
            for (int i37 = 0; i37 < i36; i37++) {
                int i38 = i37 << 1;
                for (int i39 = 0; i39 < 2; i39++) {
                    if (b8.d(i34 + i38 + i39)) {
                        int i40 = i35 << 1;
                        bl0Var4.c(iArr3[i40 + i39], iArr3[i40 + i37]);
                    }
                    if (b8.d((i36 << 1) + i34 + i38 + i39)) {
                        int i41 = i35 << 1;
                        bl0Var4.c(iArr3[i41 + i37], iArr3[((i29 - 1) - i41) - i39]);
                    }
                    if (b8.d((i36 << 2) + i34 + i38 + i39)) {
                        int i42 = (i29 - 1) - (i35 << 1);
                        bl0Var4.c(iArr3[i42 - i39], iArr3[i42 - i37]);
                    }
                    if (b8.d((i36 * 6) + i34 + i38 + i39)) {
                        int i43 = i35 << 1;
                        bl0Var4.c(iArr3[((i29 - 1) - i43) - i37], iArr3[i43 + i39]);
                    }
                }
            }
            i34 += i36 << 3;
        }
        int i44 = i7 / 2;
        int i45 = 0;
        if (z) {
            while (i45 < 7) {
                int i46 = (i44 - 3) + i45;
                if (b2.d(i45)) {
                    bl0Var4.c(i46, i44 - 5);
                }
                if (b2.d(i45 + 7)) {
                    bl0Var4.c(i44 + 5, i46);
                }
                if (b2.d(20 - i45)) {
                    bl0Var4.c(i46, i44 + 5);
                }
                if (b2.d(27 - i45)) {
                    bl0Var4.c(i44 - 5, i46);
                }
                i45++;
            }
        } else {
            while (i45 < 10) {
                int i47 = (i45 / 5) + (i44 - 5) + i45;
                if (b2.d(i45)) {
                    bl0Var4.c(i47, i44 - 7);
                }
                if (b2.d(i45 + 10)) {
                    bl0Var4.c(i44 + 7, i47);
                }
                if (b2.d(29 - i45)) {
                    bl0Var4.c(i47, i44 + 7);
                }
                if (b2.d(39 - i45)) {
                    bl0Var4.c(i44 - 7, i47);
                }
                i45++;
            }
        }
        if (z) {
            qod.a(bl0Var4, i44, 5);
        } else {
            qod.a(bl0Var4, i44, 7);
            int i48 = 0;
            int i49 = 0;
            while (i48 < (i29 / 2) - 1) {
                for (int i50 = i44 & 1; i50 < i7; i50 += 2) {
                    int i51 = i44 - i49;
                    bl0Var4.c(i51, i50);
                    int i52 = i44 + i49;
                    bl0Var4.c(i52, i50);
                    bl0Var4.c(i50, i51);
                    bl0Var4.c(i50, i52);
                }
                i48 += 15;
                i49 += 16;
            }
        }
        int i53 = bl0Var4.a;
        int i54 = bl0Var4.b;
        int max = Math.max(0, i53);
        int max2 = Math.max(0, i54);
        int min = Math.min(max / i53, max2 / i54);
        int i55 = (max - (i53 * min)) / 2;
        int i56 = (max2 - (i54 * min)) / 2;
        bl0 bl0Var5 = new bl0(max, max2);
        int i57 = 0;
        while (i57 < i54) {
            int i58 = i55;
            int i59 = 0;
            while (i59 < i53) {
                if (bl0Var4.b(i59, i57)) {
                    bl0Var5.d(i58, i56, min, min);
                }
                i59++;
                i58 += min;
            }
            i57++;
            i56 += min;
        }
        return bl0Var5;
    }

    @Override // jm0
    public final int j0() {
        return 0;
    }

    @Override // d0b
    public final StackTraceElement[] k(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        return Tasks.forResult(Boolean.TRUE);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ap apVar = pe4.r;
        return null;
    }
}
