// default package

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ShortBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class d5i implements iz2, Continuation, g1f, z4g, g71, v88, co5, j0b, r50, z33, ku6 {
    public static d5i b;
    public final /* synthetic */ byte a;
    public static final d5i c = new d5i(1);
    public static final d5i d = new d5i(2);
    public static final d5i e = new d5i(3);
    public static final /* synthetic */ d5i f = new d5i(4);
    public static final d5i h = new d5i(5);
    public static final d5i n = new d5i(6);
    public static final d5i r = new d5i(7);
    public static final d5i s = new d5i(8);
    public static final d5i w = new d5i(9);
    public static final d5i x = new d5i(10);
    public static final /* synthetic */ d5i y = new d5i(11);
    public static final d5i H = new d5i(12);
    public static final /* synthetic */ d5i I = new d5i(13);

    public /* synthetic */ d5i(byte b2) {
        this.a = b2;
    }

    public static MediaCodec g(qq qqVar) {
        String str = ((pu6) qqVar.a).a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;
    }

    public static synchronized void l() {
        synchronized (d5i.class) {
            if (b == null) {
                b = new d5i((byte) 0);
            }
        }
    }

    @Override // j0b
    public final StackTraceElement[] D(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v24, types: [fab] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v5, types: [nl0] */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // z4g
    public final ol0 L0(String str, ah0 ah0Var, EnumMap enumMap) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        nl0 nl0Var;
        boolean z;
        int i6;
        nl0 b2;
        int i7;
        int i8;
        int length;
        cwa cwaVar;
        o64 o64Var = o64.b;
        ol0 ol0Var = null;
        Charset forName = enumMap.containsKey(o64Var) ? Charset.forName(enumMap.get(o64Var).toString()) : null;
        o64 o64Var2 = o64.a;
        int parseInt = enumMap.containsKey(o64Var2) ? Integer.parseInt(enumMap.get(o64Var2).toString()) : 33;
        o64 o64Var3 = o64.n;
        byte b3 = 0;
        int parseInt2 = enumMap.containsKey(o64Var3) ? Integer.parseInt(enumMap.get(o64Var3).toString()) : 0;
        if (ah0Var != ah0.a) {
            ej6.i(ah0Var, "Can only encode AZTEC, but got ");
            return null;
        }
        byte[] bytes = str.getBytes(forName != null ? forName : StandardCharsets.ISO_8859_1);
        fab fabVar = fab.f;
        int i9 = 4;
        int i10 = 2;
        byte b4 = 46;
        int i11 = 3;
        if (forName != null) {
            zl1 a = zl1.a(forName);
            if (a == null) {
                ej6.i(forName, "No ECI code for character set ");
                return null;
            }
            int i12 = a.a[0];
            cse cseVar = fabVar.e(4, 0).b;
            if (i12 < 0) {
                cseVar.getClass();
                cwaVar = new cwa(cseVar, 0, 3);
                length = 3;
            } else {
                if (i12 > 999999) {
                    ej6.j("ECI code must be between 0 and 999999");
                    return null;
                }
                byte[] bytes2 = Integer.toString(i12).getBytes(StandardCharsets.ISO_8859_1);
                int length2 = bytes2.length;
                cseVar.getClass();
                cwa cwaVar2 = new cwa(cseVar, length2, 3);
                int length3 = bytes2.length;
                int i13 = 0;
                while (i13 < length3) {
                    cwa cwaVar3 = new cwa(cwaVar2, bytes2[i13] - 46, 4);
                    i13++;
                    cwaVar2 = cwaVar3;
                }
                length = (bytes2.length << 2) + 3;
                cwaVar = cwaVar2;
            }
            fabVar = new fab(cwaVar, fabVar.a, 0, fabVar.d + length);
        }
        List<fab> singletonList = Collections.singletonList(fabVar);
        int i14 = 0;
        while (true) {
            boolean z2 = true;
            if (i14 >= bytes.length) {
                break;
            }
            int i15 = i14 + 1;
            ol0 ol0Var2 = ol0Var;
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
                for (fab fabVar2 : singletonList) {
                    fab b7 = fabVar2.b(i14);
                    linkedList.add(b7.d(i9, i8));
                    if (fabVar2.a != i9) {
                        linkedList.add(b7.e(i9, i8));
                    }
                    if (i8 == 3 || i8 == i9) {
                        linkedList.add(b7.d(i10, 16 - i8).d(i10, 1));
                    }
                    if (fabVar2.c > 0) {
                        linkedList.add(fabVar2.a(i14).a(i15));
                    }
                }
                singletonList = qm5.a(linkedList);
                i14 = i15;
            } else {
                LinkedList linkedList2 = new LinkedList();
                for (fab fabVar3 : singletonList) {
                    char c2 = (char) (bytes[i14] & 255);
                    int[][] iArr = qm5.c;
                    int i16 = fabVar3.a;
                    boolean z3 = iArr[i16][c2] > 0 ? z2 : false;
                    Object obj = ol0Var2;
                    int i17 = 0;
                    while (i17 <= i9) {
                        boolean z4 = z2;
                        int i18 = iArr[i17][c2];
                        Object obj2 = obj;
                        if (i18 > 0) {
                            if (obj == null) {
                                obj2 = fabVar3.b(i14);
                            }
                            ?? r6 = obj2;
                            if (!z3 || i17 == i16 || i17 == i10) {
                                linkedList2.add(r6.d(i17, i18));
                            }
                            if (!z3 && qm5.d[i16][i17] >= 0) {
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
                    if (fabVar3.c > 0 || iArr[i16][c2] == 0) {
                        linkedList2.add(fabVar3.a(i14));
                    }
                    z2 = z5;
                    i9 = 4;
                    i10 = 2;
                }
                singletonList = qm5.a(linkedList2);
            }
            i14++;
            i9 = 4;
            b3 = 0;
            i10 = 2;
            b4 = 46;
            ol0Var = ol0Var2;
        }
        ol0 ol0Var3 = ol0Var;
        fab fabVar4 = (fab) Collections.min(singletonList, new b27((byte) 9));
        fabVar4.getClass();
        ArrayList arrayList = new ArrayList();
        for (cse cseVar2 = fabVar4.b(bytes.length).b; cseVar2 != null; cseVar2 = cseVar2.a) {
            arrayList.add(cseVar2);
        }
        nl0 nl0Var2 = new nl0();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((cse) arrayList.get(size)).a(nl0Var2, bytes);
        }
        int i19 = nl0Var2.b;
        int i20 = 11;
        int g = y69.g(i19, parseInt, 100, 11);
        int i21 = i19 + g;
        int[] iArr2 = zeg.a;
        if (parseInt2 == 0) {
            ?? r9 = ol0Var3;
            int i22 = 0;
            int i23 = 0;
            while (i22 <= 32) {
                boolean z6 = i22 <= i11;
                if (z6) {
                    i = i22 + 1;
                    i2 = 88;
                } else {
                    i = i22;
                    i2 = ex7.w1;
                }
                i3 = (i2 + (i << 4)) * i;
                if (i21 > i3) {
                    i4 = i23;
                } else {
                    if (r9 == 0 || i23 != iArr2[i]) {
                        i4 = iArr2[i];
                        r9 = zeg.c(nl0Var2, i4);
                    } else {
                        i4 = i23;
                        r9 = r9;
                    }
                    int i24 = i3 - (i3 % i4);
                    if ((!z6 || r9.b <= (i4 << 6)) && r9.b + g <= i24) {
                        i5 = i4;
                        nl0Var = r9;
                        z = z6;
                        i6 = i;
                    }
                }
                i22++;
                i23 = i4;
                i11 = 3;
                r9 = r9;
            }
            ej6.j("Data too large for an Aztec code");
            return ol0Var3;
        }
        z = parseInt2 < 0;
        i6 = Math.abs(parseInt2);
        if (i6 > (z ? 4 : 32)) {
            ej6.j(sh4.p(parseInt2, "Illegal value ", " for layers"));
            return ol0Var3;
        }
        i3 = ((z ? 88 : ex7.w1) + (i6 << 4)) * i6;
        i5 = iArr2[i6];
        int i25 = i3 - (i3 % i5);
        nl0Var = zeg.c(nl0Var2, i5);
        int i26 = nl0Var.b;
        if (g + i26 > i25) {
            ej6.j("Data to large for user specified layer");
            return ol0Var3;
        }
        if (z && i26 > (i5 << 6)) {
            ej6.j("Data to large for user specified layer");
            return ol0Var3;
        }
        nl0 b8 = zeg.b(nl0Var, i3, i5);
        int i27 = nl0Var.b / i5;
        nl0 nl0Var3 = new nl0();
        if (z) {
            nl0Var3.b(i6 - 1, 2);
            nl0Var3.b(i27 - 1, 6);
            b2 = zeg.b(nl0Var3, 28, 4);
        } else {
            nl0Var3.b(i6 - 1, 5);
            nl0Var3.b(i27 - 1, 11);
            b2 = zeg.b(nl0Var3, 40, 4);
            i20 = 14;
        }
        int i28 = i20 + (i6 << 2);
        int[] iArr3 = new int[i28];
        if (z) {
            for (int i29 = 0; i29 < i28; i29++) {
                iArr3[i29] = i29;
            }
            i7 = i28;
        } else {
            int i30 = i28 / 2;
            i7 = i28 + 1 + (((i30 - 1) / 15) << 1);
            int i31 = i7 / 2;
            for (int i32 = 0; i32 < i30; i32++) {
                iArr3[(i30 - i32) - 1] = (i31 - r10) - 1;
                iArr3[i30 + i32] = (i32 / 15) + i32 + i31 + 1;
            }
        }
        ol0 ol0Var4 = new ol0(i7, i7);
        int i33 = 0;
        for (int i34 = 0; i34 < i6; i34++) {
            int i35 = 2;
            int i36 = ((i6 - i34) << 2) + (z ? 9 : 12);
            int i37 = 0;
            while (i37 < i36) {
                int i38 = i37 << 1;
                int i39 = 0;
                while (i39 < i35) {
                    if (b8.d(i33 + i38 + i39)) {
                        int i40 = i34 << 1;
                        ol0Var4.d(iArr3[i40 + i39], iArr3[i40 + i37]);
                    }
                    if (b8.d((i36 << 1) + i33 + i38 + i39)) {
                        int i41 = i34 << 1;
                        ol0Var4.d(iArr3[i41 + i37], iArr3[((i28 - 1) - i41) - i39]);
                    }
                    if (b8.d((i36 << 2) + i33 + i38 + i39)) {
                        int i42 = (i28 - 1) - (i34 << 1);
                        ol0Var4.d(iArr3[i42 - i39], iArr3[i42 - i37]);
                    }
                    if (b8.d((i36 * 6) + i33 + i38 + i39)) {
                        int i43 = i34 << 1;
                        ol0Var4.d(iArr3[((i28 - 1) - i43) - i37], iArr3[i43 + i39]);
                    }
                    i39++;
                    i35 = 2;
                }
                i37++;
                i35 = 2;
            }
            i33 += i36 << 3;
        }
        int i44 = i7 / 2;
        int i45 = 0;
        if (z) {
            while (i45 < 7) {
                int i46 = (i44 - 3) + i45;
                if (b2.d(i45)) {
                    ol0Var4.d(i46, i44 - 5);
                }
                if (b2.d(i45 + 7)) {
                    ol0Var4.d(i44 + 5, i46);
                }
                if (b2.d(20 - i45)) {
                    ol0Var4.d(i46, i44 + 5);
                }
                if (b2.d(27 - i45)) {
                    ol0Var4.d(i44 - 5, i46);
                }
                i45++;
            }
        } else {
            while (i45 < 10) {
                int i47 = (i45 / 5) + (i44 - 5) + i45;
                if (b2.d(i45)) {
                    ol0Var4.d(i47, i44 - 7);
                }
                if (b2.d(i45 + 10)) {
                    ol0Var4.d(i44 + 7, i47);
                }
                if (b2.d(29 - i45)) {
                    ol0Var4.d(i47, i44 + 7);
                }
                if (b2.d(39 - i45)) {
                    ol0Var4.d(i44 - 7, i47);
                }
                i45++;
            }
        }
        if (z) {
            zeg.a(ol0Var4, i44, 5);
        } else {
            zeg.a(ol0Var4, i44, 7);
            int i48 = 0;
            int i49 = 0;
            while (i48 < i28 / 2) {
                for (int i50 = i44 & 1; i50 < i7; i50 += 2) {
                    int i51 = i44 - i49;
                    ol0Var4.d(i51, i50);
                    int i52 = i44 + i49;
                    ol0Var4.d(i52, i50);
                    ol0Var4.d(i50, i51);
                    ol0Var4.d(i50, i52);
                }
                i48 += 15;
                i49 += 16;
            }
        }
        int i53 = ol0Var4.a;
        int i54 = ol0Var4.b;
        int max = Math.max(0, i53);
        int max2 = Math.max(0, i54);
        int min = Math.min(max / i53, max2 / i54);
        int i55 = (max - (i53 * min)) / 2;
        int i56 = (max2 - (i54 * min)) / 2;
        ol0 ol0Var5 = new ol0(max, max2);
        int i57 = 0;
        while (i57 < i54) {
            int i58 = i55;
            int i59 = 0;
            while (i59 < i53) {
                if (ol0Var4.b(i59, i57)) {
                    ol0Var5.e(i58, i56, min, min);
                }
                i59++;
                i58 += min;
            }
            i57++;
            i56 += min;
        }
        return ol0Var5;
    }

    @Override // co5
    public final v88 a(yn5 yn5Var, un5 un5Var) {
        return new bo5(yn5Var, un5Var);
    }

    @Override // g1f
    public final Object apply(Object obj) {
        switch (this.a) {
        }
        return (byte[]) obj;
    }

    @Override // ku6
    public final lu6 b(qq qqVar) {
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = g(qqVar);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) qqVar.d;
            mediaCodec.configure((MediaFormat) qqVar.b, surface, (MediaCrypto) qqVar.e, (surface == null && ((pu6) qqVar.a).h && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            return new hrb(mediaCodec, (yp6) qqVar.f);
        } catch (IOException | RuntimeException e2) {
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e2;
        }
    }

    @Override // co5
    public final v88 c() {
        return new bo5(yn5.o, null);
    }

    @Override // g71
    public final byte[] d(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // r50
    public final void e(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            ej6.j("Illegal use of PassThroughAudioResampler");
        }
    }

    public final boolean f(int i) {
        return 4 <= i || Log.isLoggable("FirebaseCrashlytics", i);
    }

    public final void h(String str) {
        if (f(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public boolean i(CharSequence charSequence) {
        return false;
    }

    public final void j(String str) {
        if (f(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    public final void k(String str, Exception exc) {
        if (f(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    @Override // v88
    public final Object q(Uri uri, m93 m93Var) {
        return Long.valueOf(lbf.a0(new BufferedReader(new InputStreamReader(m93Var)).readLine()));
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        mp mpVar = if4.r;
        return null;
    }
}
