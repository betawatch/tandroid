// default package

import android.graphics.RectF;
import android.net.Uri;
import android.text.style.CharacterStyle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.ShortBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kci implements tw2, Continuation, r9f, lcg, o61, v18, aj5, nqf, gb2, e50, h13, cba {
    public static kci b;
    public final /* synthetic */ byte a;
    public static final kci c = new kci(1);
    public static final kci d = new kci(2);
    public static final kci e = new kci(3);
    public static final /* synthetic */ kci f = new kci(4);
    public static final kci h = new kci(5);
    public static final kci n = new kci(6);
    public static final kci r = new kci(7);
    public static final kci s = new kci(8);
    public static final kci w = new kci(9);
    public static final kci x = new kci(10);
    public static final /* synthetic */ kci y = new kci(11);
    public static final kci H = new kci(12);
    public static final /* synthetic */ kci I = new kci(13);

    public /* synthetic */ kci(byte b2) {
        this.a = b2;
    }

    public static synchronized void k() {
        synchronized (kci.class) {
            if (b == null) {
                b = new kci((byte) 0);
            }
        }
    }

    @Override // gb2
    public final boolean A0() {
        return false;
    }

    @Override // nqf
    public final /* synthetic */ jqf B(xh2 xh2Var, i13 i13Var) {
        return dja.a(this, xh2Var, i13Var);
    }

    @Override // gb2
    public final boolean B2(long j) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v24, types: [iya] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v5, types: [fl0] */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // lcg
    public final gl0 C(String str, tg0 tg0Var, EnumMap enumMap) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        fl0 fl0Var;
        boolean z;
        int i6;
        fl0 b2;
        int i7;
        int i8;
        int length;
        oka okaVar;
        y24 y24Var = y24.b;
        gl0 gl0Var = null;
        Charset forName = enumMap.containsKey(y24Var) ? Charset.forName(enumMap.get(y24Var).toString()) : null;
        y24 y24Var2 = y24.a;
        int parseInt = enumMap.containsKey(y24Var2) ? Integer.parseInt(enumMap.get(y24Var2).toString()) : 33;
        y24 y24Var3 = y24.n;
        byte b3 = 0;
        int parseInt2 = enumMap.containsKey(y24Var3) ? Integer.parseInt(enumMap.get(y24Var3).toString()) : 0;
        if (tg0Var != tg0.a) {
            ld6.i(tg0Var, "Can only encode AZTEC, but got ");
            return null;
        }
        byte[] bytes = str.getBytes(forName != null ? forName : StandardCharsets.ISO_8859_1);
        iya iyaVar = iya.f;
        int i9 = 4;
        int i10 = 2;
        byte b4 = 46;
        int i11 = 3;
        if (forName != null) {
            zk1 a = zk1.a(forName);
            if (a == null) {
                ld6.i(forName, "No ECI code for character set ");
                return null;
            }
            int i12 = a.a[0];
            c1f c1fVar = iyaVar.e(4, 0).b;
            if (i12 < 0) {
                c1fVar.getClass();
                okaVar = new oka(c1fVar, 0, 3);
                length = 3;
            } else {
                if (i12 > 999999) {
                    ld6.l("ECI code must be between 0 and 999999");
                    return null;
                }
                byte[] bytes2 = Integer.toString(i12).getBytes(StandardCharsets.ISO_8859_1);
                int length2 = bytes2.length;
                c1fVar.getClass();
                oka okaVar2 = new oka(c1fVar, length2, 3);
                int length3 = bytes2.length;
                int i13 = 0;
                while (i13 < length3) {
                    oka okaVar3 = new oka(okaVar2, bytes2[i13] - 46, 4);
                    i13++;
                    okaVar2 = okaVar3;
                }
                length = (bytes2.length << 2) + 3;
                okaVar = okaVar2;
            }
            iyaVar = new iya(okaVar, iyaVar.a, 0, iyaVar.d + length);
        }
        List<iya> singletonList = Collections.singletonList(iyaVar);
        int i14 = 0;
        while (true) {
            boolean z2 = true;
            if (i14 >= bytes.length) {
                break;
            }
            int i15 = i14 + 1;
            gl0 gl0Var2 = gl0Var;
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
                for (iya iyaVar2 : singletonList) {
                    iya b7 = iyaVar2.b(i14);
                    linkedList.add(b7.d(i9, i8));
                    if (iyaVar2.a != i9) {
                        linkedList.add(b7.e(i9, i8));
                    }
                    if (i8 == 3 || i8 == i9) {
                        linkedList.add(b7.d(i10, 16 - i8).d(i10, 1));
                    }
                    if (iyaVar2.c > 0) {
                        linkedList.add(iyaVar2.a(i14).a(i15));
                    }
                }
                singletonList = qh5.a(linkedList);
                i14 = i15;
            } else {
                LinkedList linkedList2 = new LinkedList();
                for (iya iyaVar3 : singletonList) {
                    char c2 = (char) (bytes[i14] & 255);
                    int[][] iArr = qh5.c;
                    int i16 = iyaVar3.a;
                    boolean z3 = iArr[i16][c2] > 0 ? z2 : false;
                    Object obj = gl0Var2;
                    int i17 = 0;
                    while (i17 <= i9) {
                        boolean z4 = z2;
                        int i18 = iArr[i17][c2];
                        Object obj2 = obj;
                        if (i18 > 0) {
                            if (obj == null) {
                                obj2 = iyaVar3.b(i14);
                            }
                            ?? r6 = obj2;
                            if (!z3 || i17 == i16 || i17 == i10) {
                                linkedList2.add(r6.d(i17, i18));
                            }
                            if (!z3 && qh5.d[i16][i17] >= 0) {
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
                    if (iyaVar3.c > 0 || iArr[i16][c2] == 0) {
                        linkedList2.add(iyaVar3.a(i14));
                    }
                    z2 = z5;
                    i9 = 4;
                    i10 = 2;
                }
                singletonList = qh5.a(linkedList2);
            }
            i14++;
            i9 = 4;
            b3 = 0;
            i10 = 2;
            b4 = 46;
            gl0Var = gl0Var2;
        }
        gl0 gl0Var3 = gl0Var;
        iya iyaVar4 = (iya) Collections.min(singletonList, new wv6((byte) 9));
        iyaVar4.getClass();
        ArrayList arrayList = new ArrayList();
        for (c1f c1fVar2 = iyaVar4.b(bytes.length).b; c1fVar2 != null; c1fVar2 = c1fVar2.a) {
            arrayList.add(c1fVar2);
        }
        fl0 fl0Var2 = new fl0();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((c1f) arrayList.get(size)).a(fl0Var2, bytes);
        }
        int i19 = fl0Var2.b;
        int i20 = 11;
        int f2 = s98.f(i19, parseInt, 100, 11);
        int i21 = i19 + f2;
        int[] iArr2 = gmg.a;
        if (parseInt2 == 0) {
            ?? r9 = gl0Var3;
            int i22 = 0;
            int i23 = 0;
            while (i22 <= 32) {
                boolean z6 = i22 <= i11;
                if (z6) {
                    i = i22 + 1;
                    i2 = 88;
                } else {
                    i = i22;
                    i2 = jq7.w1;
                }
                i3 = (i2 + (i << 4)) * i;
                if (i21 > i3) {
                    i4 = i23;
                } else {
                    if (r9 == 0 || i23 != iArr2[i]) {
                        i4 = iArr2[i];
                        r9 = gmg.c(fl0Var2, i4);
                    } else {
                        i4 = i23;
                        r9 = r9;
                    }
                    int i24 = i3 - (i3 % i4);
                    if ((!z6 || r9.b <= (i4 << 6)) && r9.b + f2 <= i24) {
                        i5 = i4;
                        fl0Var = r9;
                        z = z6;
                        i6 = i;
                    }
                }
                i22++;
                i23 = i4;
                i11 = 3;
                r9 = r9;
            }
            ld6.l("Data too large for an Aztec code");
            return gl0Var3;
        }
        z = parseInt2 < 0;
        i6 = Math.abs(parseInt2);
        if (i6 > (z ? 4 : 32)) {
            ld6.l(vd4.q(parseInt2, "Illegal value ", " for layers"));
            return gl0Var3;
        }
        i3 = ((z ? 88 : jq7.w1) + (i6 << 4)) * i6;
        i5 = iArr2[i6];
        int i25 = i3 - (i3 % i5);
        fl0Var = gmg.c(fl0Var2, i5);
        int i26 = fl0Var.b;
        if (f2 + i26 > i25) {
            ld6.l("Data to large for user specified layer");
            return gl0Var3;
        }
        if (z && i26 > (i5 << 6)) {
            ld6.l("Data to large for user specified layer");
            return gl0Var3;
        }
        fl0 b8 = gmg.b(fl0Var, i3, i5);
        int i27 = fl0Var.b / i5;
        fl0 fl0Var3 = new fl0();
        if (z) {
            fl0Var3.b(i6 - 1, 2);
            fl0Var3.b(i27 - 1, 6);
            b2 = gmg.b(fl0Var3, 28, 4);
        } else {
            fl0Var3.b(i6 - 1, 5);
            fl0Var3.b(i27 - 1, 11);
            b2 = gmg.b(fl0Var3, 40, 4);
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
        gl0 gl0Var4 = new gl0(i7, i7);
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
                        gl0Var4.d(iArr3[i40 + i39], iArr3[i40 + i37]);
                    }
                    if (b8.d((i36 << 1) + i33 + i38 + i39)) {
                        int i41 = i34 << 1;
                        gl0Var4.d(iArr3[i41 + i37], iArr3[((i28 - 1) - i41) - i39]);
                    }
                    if (b8.d((i36 << 2) + i33 + i38 + i39)) {
                        int i42 = (i28 - 1) - (i34 << 1);
                        gl0Var4.d(iArr3[i42 - i39], iArr3[i42 - i37]);
                    }
                    if (b8.d((i36 * 6) + i33 + i38 + i39)) {
                        int i43 = i34 << 1;
                        gl0Var4.d(iArr3[((i28 - 1) - i43) - i37], iArr3[i43 + i39]);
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
                    gl0Var4.d(i46, i44 - 5);
                }
                if (b2.d(i45 + 7)) {
                    gl0Var4.d(i44 + 5, i46);
                }
                if (b2.d(20 - i45)) {
                    gl0Var4.d(i46, i44 + 5);
                }
                if (b2.d(27 - i45)) {
                    gl0Var4.d(i44 - 5, i46);
                }
                i45++;
            }
        } else {
            while (i45 < 10) {
                int i47 = (i45 / 5) + (i44 - 5) + i45;
                if (b2.d(i45)) {
                    gl0Var4.d(i47, i44 - 7);
                }
                if (b2.d(i45 + 10)) {
                    gl0Var4.d(i44 + 7, i47);
                }
                if (b2.d(29 - i45)) {
                    gl0Var4.d(i47, i44 + 7);
                }
                if (b2.d(39 - i45)) {
                    gl0Var4.d(i44 - 7, i47);
                }
                i45++;
            }
        }
        if (z) {
            gmg.a(gl0Var4, i44, 5);
        } else {
            gmg.a(gl0Var4, i44, 7);
            int i48 = 0;
            int i49 = 0;
            while (i48 < i28 / 2) {
                for (int i50 = i44 & 1; i50 < i7; i50 += 2) {
                    int i51 = i44 - i49;
                    gl0Var4.d(i51, i50);
                    int i52 = i44 + i49;
                    gl0Var4.d(i52, i50);
                    gl0Var4.d(i50, i51);
                    gl0Var4.d(i50, i52);
                }
                i48 += 15;
                i49 += 16;
            }
        }
        int i53 = gl0Var4.a;
        int i54 = gl0Var4.b;
        int max = Math.max(0, i53);
        int max2 = Math.max(0, i54);
        int min = Math.min(max / i53, max2 / i54);
        int i55 = (max - (i53 * min)) / 2;
        int i56 = (max2 - (i54 * min)) / 2;
        gl0 gl0Var5 = new gl0(max, max2);
        int i57 = 0;
        while (i57 < i54) {
            int i58 = i55;
            int i59 = 0;
            while (i59 < i53) {
                if (gl0Var4.b(i59, i57)) {
                    gl0Var5.e(i58, i56, min, min);
                }
                i59++;
                i58 += min;
            }
            i57++;
            i56 += min;
        }
        return gl0Var5;
    }

    @Override // gb2
    public final String D(long j) {
        return null;
    }

    @Override // e50
    public final void E(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        switch (this.a) {
            case 24:
                shortBuffer2.put(shortBuffer);
                break;
            default:
                if (i2 != 1 && i2 != 2) {
                    ld6.l("Output must be 2 or 1 channels");
                    break;
                } else {
                    int min = Math.min(shortBuffer.remaining() / i, shortBuffer2.remaining() / i2);
                    for (int i3 = 0; i3 < min; i3++) {
                        short s2 = shortBuffer.get();
                        short s3 = shortBuffer.get();
                        shortBuffer.position(shortBuffer.position() + 4);
                        if (i2 == 2) {
                            shortBuffer2.put(s2);
                            shortBuffer2.put(s3);
                        } else if (i2 == 1) {
                            shortBuffer2.put(kfi.h(s2, s3));
                        }
                    }
                    break;
                }
        }
    }

    @Override // gb2
    public final boolean I0(nb2 nb2Var, boolean z) {
        return false;
    }

    @Override // gb2
    public final boolean I2(n57 n57Var) {
        return true;
    }

    @Override // gb2
    public final boolean K2(nb2 nb2Var) {
        return false;
    }

    @Override // gb2
    public final boolean O1(nb2 nb2Var, t1d t1dVar, boolean z) {
        return false;
    }

    @Override // gb2
    public final boolean P1() {
        return false;
    }

    @Override // gb2
    public final /* synthetic */ boolean Q1(n57 n57Var) {
        return op1.a(n57Var);
    }

    @Override // gb2
    public final boolean R1(nb2 nb2Var, int i) {
        return false;
    }

    @Override // e50
    public final int S(int i, int i2, int i3) {
        switch (this.a) {
            case 24:
                return i;
            default:
                return (i / i2) * i3;
        }
    }

    @Override // gb2
    public final boolean S0(nb2 nb2Var, oic oicVar) {
        return false;
    }

    @Override // gb2
    public final boolean W2(int i) {
        return false;
    }

    @Override // gb2
    public final boolean X2(nb2 nb2Var, n57 n57Var) {
        return false;
    }

    @Override // gb2
    public final boolean Y0(nb2 nb2Var) {
        return false;
    }

    @Override // gb2
    public final int Z0() {
        return 0;
    }

    @Override // gb2
    public final jt1 Z2() {
        return null;
    }

    @Override // aj5
    public final v18 a(wi5 wi5Var, si5 si5Var) {
        return new zi5(wi5Var, si5Var);
    }

    @Override // r9f
    public final Object apply(Object obj) {
        switch (this.a) {
        }
        return (byte[]) obj;
    }

    @Override // o61
    public final byte[] b(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // gb2
    public final boolean c() {
        return false;
    }

    @Override // gb2
    public final boolean c0() {
        return false;
    }

    @Override // gb2
    public final void c2(nb2 nb2Var, xcd xcdVar, String str, boolean z) {
        i4h.u(nb2Var.getContext(), str);
    }

    @Override // cba
    public final laa d(asi asiVar, JSONObject jSONObject) {
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        c50 c50Var = jSONObject.has("session") ? new c50(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8)) : new c50(new JSONObject().optInt("max_custom_exception_events", 8));
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        return new laa(jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : (optInt * 1000) + System.currentTimeMillis(), c50Var, new f20(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false)), optDouble, optDouble2, optInt2);
    }

    @Override // gb2
    public final boolean d2(nb2 nb2Var, jlb jlbVar) {
        return false;
    }

    public final boolean e(int i) {
        return 4 <= i || Log.isLoggable("FirebaseCrashlytics", i);
    }

    @Override // gb2
    public final boolean e0() {
        return false;
    }

    @Override // aj5
    public final v18 f() {
        return new zi5(wi5.o, null);
    }

    @Override // gb2
    public final boolean f1(long j) {
        return false;
    }

    public final void g(String str) {
        if (e(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override // gb2
    public final int g0() {
        return 0;
    }

    public final void h(String str) {
        if (e(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    public final void i(String str, Exception exc) {
        if (e(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    @Override // gb2
    public final int i0(nb2 nb2Var) {
        return 0;
    }

    @Override // gb2
    public final boolean i2() {
        return false;
    }

    @Override // v18
    public final Object j(Uri uri, t63 t63Var) {
        return Long.valueOf(ojf.a0(new BufferedReader(new InputStreamReader(t63Var)).readLine()));
    }

    @Override // gb2
    public final tu1 k0() {
        return null;
    }

    @Override // gb2
    public final boolean l() {
        return true;
    }

    @Override // gb2
    public final boolean p0(nb2 nb2Var, boc bocVar) {
        return false;
    }

    @Override // gb2
    public final boolean q2(pn pnVar) {
        return false;
    }

    @Override // nqf
    public final jqf t(Class cls, i13 i13Var) {
        i13Var.getClass();
        return new cc6();
    }

    @Override // gb2
    public final boolean t1(nb2 nb2Var, t1d t1dVar) {
        return false;
    }

    @Override // gb2
    public final boolean t2(nb2 nb2Var, w8d w8dVar) {
        return false;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        op opVar = mb4.r;
        return null;
    }

    @Override // gb2
    public final String u1(nb2 nb2Var) {
        return null;
    }

    @Override // gb2
    public final boolean v0() {
        return false;
    }

    @Override // gb2
    public final CharacterStyle w0(nb2 nb2Var) {
        return null;
    }

    @Override // gb2
    public final sg8 z2() {
        return null;
    }

    @Override // gb2
    public final void T2() {
    }

    @Override // gb2
    public final void U0() {
    }

    @Override // gb2
    public final void Y2() {
    }

    @Override // gb2
    public final void p() {
    }

    @Override // gb2
    public final void p2() {
    }

    @Override // gb2
    public final void y1() {
    }

    @Override // gb2
    public final void z() {
    }

    @Override // gb2
    public final void A1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void C0(n57 n57Var) {
    }

    @Override // gb2
    public final void C1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void D2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void E0(String str) {
    }

    @Override // gb2
    public final void H0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void M1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void P(nb2 nb2Var) {
    }

    @Override // gb2
    public final void U2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void V(nb2 nb2Var) {
    }

    @Override // gb2
    public final void V1(k57 k57Var) {
    }

    @Override // gb2
    public final void a3(nb2 nb2Var) {
    }

    @Override // gb2
    public final void g2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void h0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void j0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void j1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void n0(n57 n57Var) {
    }

    @Override // gb2
    public final void r1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void s(nb2 nb2Var) {
    }

    @Override // gb2
    public final void u0(int i) {
    }

    @Override // gb2
    public final void v1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void w2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void x2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void z1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void A(nb2 nb2Var, zdc zdcVar) {
    }

    @Override // gb2
    public final void A2(String str, String str2) {
    }

    @Override // gb2
    public final void E2(nb2 nb2Var, v7c v7cVar) {
    }

    @Override // gb2
    public final void F0(nb2 nb2Var, int i) {
    }

    @Override // gb2
    public final void K0(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // gb2
    public final void U1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void W0(nb2 nb2Var, hu7 hu7Var) {
    }

    @Override // gb2
    public final void X0(nb2 nb2Var, long j) {
    }

    @Override // gb2
    public final void a2(nb2 nb2Var, int i) {
    }

    @Override // gb2
    public final void h1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void j2(nb2 nb2Var, tr0 tr0Var) {
    }

    @Override // gb2
    public final void p1(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // gb2
    public final void I(nb2 nb2Var, dsb dsbVar, RectF rectF) {
    }

    @Override // gb2
    public final void K1(nb2 nb2Var, float f2, float f3) {
    }

    @Override // gb2
    public final void L(nb2 nb2Var, float f2, float f3) {
    }

    @Override // gb2
    public final void L0(nb2 nb2Var, int i, int i2) {
    }

    @Override // gb2
    public final void Q2(nb2 nb2Var, float f2, float f3) {
    }

    @Override // gb2
    public final void V2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // gb2
    public final void b2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // gb2
    public final void d0(nb2 nb2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // gb2
    public final void s1(nb2 nb2Var, float f2, float f3) {
    }

    @Override // gb2
    public final void v2(nb2 nb2Var, TLObject tLObject, boolean z) {
    }

    @Override // gb2
    public final void F2(nb2 nb2Var, w8d w8dVar, float f2, float f3) {
    }

    @Override // gb2
    public final void O2(nb2 nb2Var, w8d w8dVar, dsb dsbVar, String str) {
    }

    @Override // gb2
    public final void T0(nb2 nb2Var, float f2, float f3, boolean z) {
    }

    @Override // gb2
    public final void q1(nb2 nb2Var, boc bocVar, fec fecVar, int i) {
    }

    @Override // gb2
    public final void F1(nb2 nb2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // gb2
    public final void Z(nb2 nb2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // gb2
    public final void q(nb2 nb2Var, aqc aqcVar, boolean z, float f2, float f3) {
    }

    @Override // gb2
    public final void B0(nb2 nb2Var, jlb jlbVar, int i, float f2, float f3, boolean z) {
    }

    @Override // gb2
    public final void e2(n57 n57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
