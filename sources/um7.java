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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class um7 implements sz2, Continuation, kbc, rcd, im0, SuccessContinuation, wya, x40, l43, es6 {
    public final /* synthetic */ byte a;
    public static final um7 b = new um7(1);
    public static final um7 c = new um7(2);
    public static final um7 d = new um7(3);
    public static final /* synthetic */ um7 e = new um7(4);
    public static final um7 f = new um7(5);
    public static final um7 h = new um7(6);
    public static final um7 n = new um7(7);
    public static final um7 r = new um7(8);
    public static final um7 s = new um7(9);
    public static final um7 w = new um7(10);
    public static final /* synthetic */ um7 x = new um7(11);
    public static final um7 y = new um7(12);
    public static final /* synthetic */ um7 E = new um7(13);

    public /* synthetic */ um7(byte b2) {
        this.a = b2;
    }

    public static MediaCodec a(dq dqVar) {
        String str = ((js6) dqVar.a).a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;
    }

    @Override // im0
    public final int C0() {
        return 0;
    }

    @Override // im0
    public final int E1() {
        return 0;
    }

    @Override // im0
    public final float G0() {
        return -1.0f;
    }

    @Override // im0
    public final float I0() {
        return -1.0f;
    }

    @Override // im0
    public final int U() {
        return 0;
    }

    @Override // im0
    public final int Z1() {
        return 0;
    }

    @Override // kbc
    public final Object apply(Object obj) {
        switch (this.a) {
        }
        return (byte[]) obj;
    }

    @Override // es6
    public final fs6 b(dq dqVar) {
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = a(dqVar);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) dqVar.d;
            mediaCodec.configure((MediaFormat) dqVar.b, surface, (MediaCrypto) dqVar.e, (surface == null && ((js6) dqVar.a).h && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            return new hpb(mediaCodec, (co6) dqVar.f);
        } catch (IOException | RuntimeException e2) {
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e2;
        }
    }

    public boolean c(CharSequence charSequence) {
        return false;
    }

    @Override // wya
    public final StackTraceElement[] o(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    @Override // im0
    public final int p0() {
        return 0;
    }

    @Override // im0
    public final float q1() {
        return 0.0f;
    }

    @Override // x40
    public final void r(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            jh6.j("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override // im0
    public final int r1() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v23, types: [s8b] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v5, types: [zk0] */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // rcd
    public final al0 s(String str, jg0 jg0Var, EnumMap enumMap) {
        int i;
        int i2;
        int i3;
        int i4;
        zk0 zk0Var;
        int i5;
        int i6;
        int i7;
        int i8;
        zk0 b2;
        int i9;
        int i10;
        int i11;
        int length;
        rua ruaVar;
        u54 u54Var = u54.b;
        al0 al0Var = null;
        Charset forName = enumMap.containsKey(u54Var) ? Charset.forName(enumMap.get(u54Var).toString()) : null;
        u54 u54Var2 = u54.a;
        int parseInt = enumMap.containsKey(u54Var2) ? Integer.parseInt(enumMap.get(u54Var2).toString()) : 33;
        u54 u54Var3 = u54.n;
        byte b3 = 0;
        int parseInt2 = enumMap.containsKey(u54Var3) ? Integer.parseInt(enumMap.get(u54Var3).toString()) : 0;
        if (jg0Var != jg0.a) {
            jh6.i(jg0Var, "Can only encode AZTEC, but got ");
            return null;
        }
        byte[] bytes = str.getBytes(forName != null ? forName : StandardCharsets.ISO_8859_1);
        s8b s8bVar = s8b.f;
        int i12 = 4;
        int i13 = 2;
        byte b4 = 46;
        int i14 = 3;
        if (forName != null) {
            vl1 a = vl1.a(forName);
            if (a == null) {
                jh6.i(forName, "No ECI code for character set ");
                return null;
            }
            int i15 = a.a[0];
            m2c m2cVar = s8bVar.e(4, 0).b;
            if (i15 < 0) {
                m2cVar.getClass();
                ruaVar = new rua(m2cVar, 0, 3);
                length = 3;
            } else {
                if (i15 > 999999) {
                    jh6.j("ECI code must be between 0 and 999999");
                    return null;
                }
                byte[] bytes2 = Integer.toString(i15).getBytes(StandardCharsets.ISO_8859_1);
                int length2 = bytes2.length;
                m2cVar.getClass();
                rua ruaVar2 = new rua(m2cVar, length2, 3);
                int length3 = bytes2.length;
                int i16 = 0;
                while (i16 < length3) {
                    rua ruaVar3 = new rua(ruaVar2, bytes2[i16] - 46, 4);
                    i16++;
                    ruaVar2 = ruaVar3;
                }
                length = (bytes2.length << 2) + 3;
                ruaVar = ruaVar2;
            }
            s8bVar = new s8b(ruaVar, s8bVar.a, 0, s8bVar.d + length);
        }
        List<s8b> singletonList = Collections.singletonList(s8bVar);
        int i17 = 0;
        while (true) {
            boolean z = true;
            if (i17 >= bytes.length) {
                break;
            }
            int i18 = i17 + 1;
            al0 al0Var2 = al0Var;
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
                for (s8b s8bVar2 : singletonList) {
                    s8b b7 = s8bVar2.b(i17);
                    linkedList.add(b7.d(i12, i11));
                    if (s8bVar2.a != i12) {
                        linkedList.add(b7.e(i12, i11));
                    }
                    if (i11 == 3 || i11 == i12) {
                        linkedList.add(b7.d(i13, 16 - i11).d(i13, 1));
                    }
                    if (s8bVar2.c > 0) {
                        linkedList.add(s8bVar2.a(i17).a(i18));
                    }
                }
                singletonList = ol5.a(linkedList);
                i17 = i18;
            } else {
                LinkedList linkedList2 = new LinkedList();
                for (s8b s8bVar3 : singletonList) {
                    char c2 = (char) (bytes[i17] & 255);
                    int[][] iArr = ol5.c;
                    int i19 = s8bVar3.a;
                    boolean z2 = iArr[i19][c2] > 0 ? z : false;
                    Object obj = al0Var2;
                    int i20 = 0;
                    while (i20 <= i12) {
                        boolean z3 = z;
                        int i21 = iArr[i20][c2];
                        Object obj2 = obj;
                        if (i21 > 0) {
                            if (obj == null) {
                                obj2 = s8bVar3.b(i17);
                            }
                            ?? r6 = obj2;
                            if (!z2 || i20 == i19 || i20 == i13) {
                                linkedList2.add(r6.d(i20, i21));
                            }
                            if (!z2 && ol5.d[i19][i20] >= 0) {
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
                    if (s8bVar3.c > 0 || iArr[i19][c2] == 0) {
                        linkedList2.add(s8bVar3.a(i17));
                    }
                    z = z4;
                    i12 = 4;
                    i13 = 2;
                }
                singletonList = ol5.a(linkedList2);
            }
            i17++;
            i12 = 4;
            b3 = 0;
            i13 = 2;
            b4 = 46;
            al0Var = al0Var2;
        }
        al0 al0Var3 = al0Var;
        int i22 = 1;
        s8b s8bVar4 = (s8b) Collections.min(singletonList, new g07((byte) 8));
        s8bVar4.getClass();
        ArrayList arrayList = new ArrayList();
        for (m2c m2cVar2 = s8bVar4.b(bytes.length).b; m2cVar2 != null; m2cVar2 = m2cVar2.a) {
            arrayList.add(m2cVar2);
        }
        zk0 zk0Var2 = new zk0();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((m2c) arrayList.get(size)).a(zk0Var2, bytes);
        }
        int i23 = zk0Var2.b;
        int i24 = 11;
        int y2 = j07.y(i23, parseInt, 100, 11);
        int i25 = i23 + y2;
        int[] iArr2 = vmd.a;
        if (parseInt2 == 0) {
            ?? r8 = al0Var3;
            int i26 = 0;
            int i27 = 0;
            while (i26 <= 32) {
                int i28 = i26 <= i14 ? i22 : 0;
                if (i28 != 0) {
                    i = i26 + 1;
                    i2 = 88;
                } else {
                    i = i26;
                    i2 = dv7.w1;
                }
                int i29 = (i2 + (i << 4)) * i;
                if (i25 > i29) {
                    i8 = i22;
                    i3 = i27;
                } else {
                    if (r8 == 0 || i27 != iArr2[i]) {
                        i3 = iArr2[i];
                        r8 = vmd.c(zk0Var2, i3);
                    } else {
                        i3 = i27;
                        r8 = r8;
                    }
                    int i30 = i29 - (i29 % i3);
                    if ((i28 == 0 || r8.b <= (i3 << 6)) && r8.b + y2 <= i30) {
                        i4 = i3;
                        zk0Var = r8;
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
            jh6.j("Data too large for an Aztec code");
            return al0Var3;
        }
        i5 = parseInt2 < 0 ? 1 : 0;
        i6 = Math.abs(parseInt2);
        if (i6 > (i5 != 0 ? 4 : 32)) {
            jh6.j(bh4.n(parseInt2, "Illegal value ", " for layers"));
            return al0Var3;
        }
        i7 = ((i5 != 0 ? 88 : dv7.w1) + (i6 << 4)) * i6;
        i4 = iArr2[i6];
        int i31 = i7 - (i7 % i4);
        zk0Var = vmd.c(zk0Var2, i4);
        int i32 = zk0Var.b;
        if (y2 + i32 > i31) {
            jh6.j("Data to large for user specified layer");
            return al0Var3;
        }
        if (i5 != 0 && i32 > (i4 << 6)) {
            jh6.j("Data to large for user specified layer");
            return al0Var3;
        }
        zk0 b8 = vmd.b(zk0Var, i7, i4);
        int i33 = zk0Var.b / i4;
        zk0 zk0Var3 = new zk0();
        if (i5 != 0) {
            zk0Var3.b(i6 - 1, 2);
            zk0Var3.b(i33 - 1, 6);
            b2 = vmd.b(zk0Var3, 28, 4);
        } else {
            zk0Var3.b(i6 - 1, 5);
            zk0Var3.b(i33 - 1, 11);
            b2 = vmd.b(zk0Var3, 40, 4);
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
        al0 al0Var4 = new al0(i9, i9);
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
                        al0Var4.c(iArr3[i45 + i44], iArr3[i45 + i42]);
                    }
                    if (b8.d((i41 << 1) + i40 + i43 + i44)) {
                        int i46 = i39 << 1;
                        i10 = i5;
                        al0Var4.c(iArr3[i46 + i42], iArr3[bh4.f(i34, i22, i46, i44)]);
                    } else {
                        i10 = i5;
                    }
                    if (b8.d((i41 << 2) + i40 + i43 + i44)) {
                        int i47 = (i34 - 1) - (i39 << 1);
                        al0Var4.c(iArr3[i47 - i44], iArr3[i47 - i42]);
                    }
                    if (b8.d((i41 * 6) + i40 + i43 + i44)) {
                        int i48 = i39 << 1;
                        al0Var4.c(iArr3[((i34 - 1) - i48) - i42], iArr3[i48 + i44]);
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
                    al0Var4.c(i52, i50 - 5);
                }
                if (b2.d(i51 + 7)) {
                    al0Var4.c(i50 + 5, i52);
                }
                if (b2.d(20 - i51)) {
                    al0Var4.c(i52, i50 + 5);
                }
                if (b2.d(27 - i51)) {
                    al0Var4.c(i50 - 5, i52);
                }
                i51++;
            }
        } else {
            while (i51 < 10) {
                int i53 = (i51 / 5) + (i50 - 5) + i51;
                if (b2.d(i51)) {
                    al0Var4.c(i53, i50 - 7);
                }
                if (b2.d(i51 + 10)) {
                    al0Var4.c(i50 + 7, i53);
                }
                if (b2.d(29 - i51)) {
                    al0Var4.c(i53, i50 + 7);
                }
                if (b2.d(39 - i51)) {
                    al0Var4.c(i50 - 7, i53);
                }
                i51++;
            }
        }
        if (i49 != 0) {
            vmd.a(al0Var4, i50, 5);
        } else {
            vmd.a(al0Var4, i50, 7);
            int i54 = 0;
            int i55 = 0;
            while (i54 < (i34 / 2) - 1) {
                for (int i56 = i50 & 1; i56 < i9; i56 += 2) {
                    int i57 = i50 - i55;
                    al0Var4.c(i57, i56);
                    int i58 = i50 + i55;
                    al0Var4.c(i58, i56);
                    al0Var4.c(i56, i57);
                    al0Var4.c(i56, i58);
                }
                i54 += 15;
                i55 += 16;
            }
        }
        int i59 = al0Var4.a;
        int i60 = al0Var4.b;
        int max = Math.max(0, i59);
        int max2 = Math.max(0, i60);
        int min = Math.min(max / i59, max2 / i60);
        int i61 = (max - (i59 * min)) / 2;
        int i62 = (max2 - (i60 * min)) / 2;
        al0 al0Var5 = new al0(max, max2);
        int i63 = 0;
        while (i63 < i60) {
            int i64 = i61;
            int i65 = 0;
            while (i65 < i59) {
                if (al0Var4.b(i65, i63)) {
                    al0Var5.d(i64, i62, min, min);
                }
                i65++;
                i64 += min;
            }
            i63++;
            i62 += min;
        }
        return al0Var5;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        return Tasks.forResult(Boolean.TRUE);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        zo zoVar = ae4.r;
        return null;
    }
}
