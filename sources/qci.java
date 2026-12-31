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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qci implements tx2, Continuation, q9f, ocg, u61, l48, yk5, oqf, ac2, f50, l23, ofa {
    public static qci b;
    public final /* synthetic */ byte a;
    public static final qci c = new qci(1);
    public static final qci d = new qci(2);
    public static final qci e = new qci(3);
    public static final /* synthetic */ qci f = new qci(4);
    public static final qci h = new qci(5);
    public static final qci n = new qci(6);
    public static final qci r = new qci(7);
    public static final qci s = new qci(8);
    public static final qci w = new qci(9);
    public static final qci x = new qci(10);
    public static final /* synthetic */ qci y = new qci(11);
    public static final qci H = new qci(12);
    public static final /* synthetic */ qci I = new qci(13);

    public /* synthetic */ qci(byte b2) {
        this.a = b2;
    }

    public static synchronized void l() {
        synchronized (qci.class) {
            if (b == null) {
                b = new qci((byte) 0);
            }
        }
    }

    @Override // ac2
    public final boolean B0(long j) {
        return false;
    }

    @Override // ac2
    public final boolean F1(pn pnVar) {
        return false;
    }

    @Override // f50
    public final void G0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        switch (this.a) {
            case 24:
                shortBuffer2.put(shortBuffer);
                break;
            default:
                if (i2 != 1 && i2 != 2) {
                    qf6.j("Output must be 2 or 1 channels");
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
                            shortBuffer2.put(rfi.h(s2, s3));
                        }
                    }
                    break;
                }
        }
    }

    @Override // ac2
    public final boolean H() {
        return false;
    }

    @Override // ac2
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        return false;
    }

    @Override // oqf
    public final /* synthetic */ kqf I(ti2 ti2Var, m23 m23Var) {
        return loa.a(this, ti2Var, m23Var);
    }

    @Override // ac2
    public final boolean K() {
        return false;
    }

    @Override // ac2
    public final mj8 L1() {
        return null;
    }

    @Override // ac2
    public final int M() {
        return 0;
    }

    @Override // ac2
    public final boolean N1(long j) {
        return false;
    }

    @Override // ac2
    public final int O(hc2 hc2Var) {
        return 0;
    }

    @Override // ac2
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        return false;
    }

    @Override // ac2
    public final fv1 R() {
        return null;
    }

    @Override // ac2
    public final boolean R1(z77 z77Var) {
        return true;
    }

    @Override // ac2
    public final String S0(hc2 hc2Var) {
        return null;
    }

    @Override // ac2
    public final boolean U(hc2 hc2Var, toc tocVar) {
        return false;
    }

    @Override // ac2
    public final boolean U1(hc2 hc2Var) {
        return false;
    }

    @Override // ac2
    public final boolean X() {
        return false;
    }

    @Override // ac2
    public final CharacterStyle Y(hc2 hc2Var) {
        return null;
    }

    @Override // yk5
    public final l48 a(uk5 uk5Var, qk5 qk5Var) {
        return new xk5(uk5Var, qk5Var);
    }

    @Override // q9f
    public final Object apply(Object obj) {
        switch (this.a) {
        }
        return (byte[]) obj;
    }

    @Override // u61
    public final byte[] b(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // ac2
    public final boolean b0() {
        return false;
    }

    @Override // ac2
    public final boolean c() {
        return false;
    }

    @Override // ofa
    public final xea d(hsi hsiVar, JSONObject jSONObject) {
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        d50 d50Var = jSONObject.has("session") ? new d50(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8)) : new d50(new JSONObject().optInt("max_custom_exception_events", 8));
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        return new xea(jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : (optInt * 1000) + System.currentTimeMillis(), d50Var, new g20(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false)), optDouble, optDouble2, optInt2);
    }

    @Override // ac2
    public final boolean d2(int i) {
        return false;
    }

    public final boolean e(int i) {
        return 4 <= i || Log.isLoggable("FirebaseCrashlytics", i);
    }

    @Override // yk5
    public final l48 f() {
        return new xk5(uk5.o, null);
    }

    public final void g(String str) {
        if (e(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override // ac2
    public final boolean g1(hc2 hc2Var, p1d p1dVar, boolean z) {
        return false;
    }

    @Override // ac2
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        return false;
    }

    public final void h(String str) {
        if (e(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    @Override // ac2
    public final boolean h1() {
        return false;
    }

    @Override // ac2, tl1
    public final boolean i() {
        return true;
    }

    @Override // ac2
    public final /* synthetic */ boolean i1(z77 z77Var) {
        return vp1.a(z77Var);
    }

    public final void j(String str, Exception exc) {
        if (e(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    @Override // ac2
    public final boolean j0(hc2 hc2Var, boolean z) {
        return false;
    }

    @Override // ac2
    public final boolean j1(hc2 hc2Var, int i) {
        return false;
    }

    @Override // ac2
    public final bte j2() {
        return null;
    }

    @Override // l48
    public final Object k(Uri uri, x73 x73Var) {
        return Long.valueOf(pjf.a0(new BufferedReader(new InputStreamReader(x73Var)).readLine()));
    }

    @Override // ac2
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        return false;
    }

    @Override // ac2
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        j4h.u(hc2Var.getContext(), str);
    }

    @Override // ac2
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        return false;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        op opVar = fd4.r;
        return null;
    }

    @Override // ac2
    public final String u(long j) {
        return null;
    }

    @Override // f50
    public final int v1(int i, int i2, int i3) {
        switch (this.a) {
            case 24:
                return i;
            default:
                return (i / i2) * i3;
        }
    }

    @Override // ac2
    public final boolean w0(hc2 hc2Var) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v24, types: [h3b] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v5, types: [hl0] */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // ocg
    public final il0 x(String str, ug0 ug0Var, EnumMap enumMap) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        hl0 hl0Var;
        boolean z;
        int i6;
        hl0 b2;
        int i7;
        int i8;
        int length;
        lpa lpaVar;
        q44 q44Var = q44.b;
        il0 il0Var = null;
        Charset forName = enumMap.containsKey(q44Var) ? Charset.forName(enumMap.get(q44Var).toString()) : null;
        q44 q44Var2 = q44.a;
        int parseInt = enumMap.containsKey(q44Var2) ? Integer.parseInt(enumMap.get(q44Var2).toString()) : 33;
        q44 q44Var3 = q44.n;
        byte b3 = 0;
        int parseInt2 = enumMap.containsKey(q44Var3) ? Integer.parseInt(enumMap.get(q44Var3).toString()) : 0;
        if (ug0Var != ug0.a) {
            qf6.i(ug0Var, "Can only encode AZTEC, but got ");
            return null;
        }
        byte[] bytes = str.getBytes(forName != null ? forName : StandardCharsets.ISO_8859_1);
        h3b h3bVar = h3b.f;
        int i9 = 4;
        int i10 = 2;
        byte b4 = 46;
        int i11 = 3;
        if (forName != null) {
            gl1 a = gl1.a(forName);
            if (a == null) {
                qf6.i(forName, "No ECI code for character set ");
                return null;
            }
            int i12 = a.a[0];
            y0f y0fVar = h3bVar.e(4, 0).b;
            if (i12 < 0) {
                y0fVar.getClass();
                lpaVar = new lpa(y0fVar, 0, 3);
                length = 3;
            } else {
                if (i12 > 999999) {
                    qf6.j("ECI code must be between 0 and 999999");
                    return null;
                }
                byte[] bytes2 = Integer.toString(i12).getBytes(StandardCharsets.ISO_8859_1);
                int length2 = bytes2.length;
                y0fVar.getClass();
                lpa lpaVar2 = new lpa(y0fVar, length2, 3);
                int length3 = bytes2.length;
                int i13 = 0;
                while (i13 < length3) {
                    lpa lpaVar3 = new lpa(lpaVar2, bytes2[i13] - 46, 4);
                    i13++;
                    lpaVar2 = lpaVar3;
                }
                length = (bytes2.length << 2) + 3;
                lpaVar = lpaVar2;
            }
            h3bVar = new h3b(lpaVar, h3bVar.a, 0, h3bVar.d + length);
        }
        List<h3b> singletonList = Collections.singletonList(h3bVar);
        int i14 = 0;
        while (true) {
            boolean z2 = true;
            if (i14 >= bytes.length) {
                break;
            }
            int i15 = i14 + 1;
            il0 il0Var2 = il0Var;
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
                for (h3b h3bVar2 : singletonList) {
                    h3b b7 = h3bVar2.b(i14);
                    linkedList.add(b7.d(i9, i8));
                    if (h3bVar2.a != i9) {
                        linkedList.add(b7.e(i9, i8));
                    }
                    if (i8 == 3 || i8 == i9) {
                        linkedList.add(b7.d(i10, 16 - i8).d(i10, 1));
                    }
                    if (h3bVar2.c > 0) {
                        linkedList.add(h3bVar2.a(i14).a(i15));
                    }
                }
                singletonList = mj5.a(linkedList);
                i14 = i15;
            } else {
                LinkedList linkedList2 = new LinkedList();
                for (h3b h3bVar3 : singletonList) {
                    char c2 = (char) (bytes[i14] & 255);
                    int[][] iArr = mj5.c;
                    int i16 = h3bVar3.a;
                    boolean z3 = iArr[i16][c2] > 0 ? z2 : false;
                    Object obj = il0Var2;
                    int i17 = 0;
                    while (i17 <= i9) {
                        boolean z4 = z2;
                        int i18 = iArr[i17][c2];
                        Object obj2 = obj;
                        if (i18 > 0) {
                            if (obj == null) {
                                obj2 = h3bVar3.b(i14);
                            }
                            ?? r6 = obj2;
                            if (!z3 || i17 == i16 || i17 == i10) {
                                linkedList2.add(r6.d(i17, i18));
                            }
                            if (!z3 && mj5.d[i16][i17] >= 0) {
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
                    if (h3bVar3.c > 0 || iArr[i16][c2] == 0) {
                        linkedList2.add(h3bVar3.a(i14));
                    }
                    z2 = z5;
                    i9 = 4;
                    i10 = 2;
                }
                singletonList = mj5.a(linkedList2);
            }
            i14++;
            i9 = 4;
            b3 = 0;
            i10 = 2;
            b4 = 46;
            il0Var = il0Var2;
        }
        il0 il0Var3 = il0Var;
        h3b h3bVar4 = (h3b) Collections.min(singletonList, new ey6((byte) 9));
        h3bVar4.getClass();
        ArrayList arrayList = new ArrayList();
        for (y0f y0fVar2 = h3bVar4.b(bytes.length).b; y0fVar2 != null; y0fVar2 = y0fVar2.a) {
            arrayList.add(y0fVar2);
        }
        hl0 hl0Var2 = new hl0();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((y0f) arrayList.get(size)).a(hl0Var2, bytes);
        }
        int i19 = hl0Var2.b;
        int i20 = 11;
        int f2 = dd8.f(i19, parseInt, 100, 11);
        int i21 = i19 + f2;
        int[] iArr2 = omg.a;
        if (parseInt2 == 0) {
            ?? r9 = il0Var3;
            int i22 = 0;
            int i23 = 0;
            while (i22 <= 32) {
                boolean z6 = i22 <= i11;
                if (z6) {
                    i = i22 + 1;
                    i2 = 88;
                } else {
                    i = i22;
                    i2 = ws7.w1;
                }
                i3 = (i2 + (i << 4)) * i;
                if (i21 > i3) {
                    i4 = i23;
                } else {
                    if (r9 == 0 || i23 != iArr2[i]) {
                        i4 = iArr2[i];
                        r9 = omg.c(hl0Var2, i4);
                    } else {
                        i4 = i23;
                        r9 = r9;
                    }
                    int i24 = i3 - (i3 % i4);
                    if ((!z6 || r9.b <= (i4 << 6)) && r9.b + f2 <= i24) {
                        i5 = i4;
                        hl0Var = r9;
                        z = z6;
                        i6 = i;
                    }
                }
                i22++;
                i23 = i4;
                i11 = 3;
                r9 = r9;
            }
            qf6.j("Data too large for an Aztec code");
            return il0Var3;
        }
        z = parseInt2 < 0;
        i6 = Math.abs(parseInt2);
        if (i6 > (z ? 4 : 32)) {
            qf6.j(of4.q(parseInt2, "Illegal value ", " for layers"));
            return il0Var3;
        }
        i3 = ((z ? 88 : ws7.w1) + (i6 << 4)) * i6;
        i5 = iArr2[i6];
        int i25 = i3 - (i3 % i5);
        hl0Var = omg.c(hl0Var2, i5);
        int i26 = hl0Var.b;
        if (f2 + i26 > i25) {
            qf6.j("Data to large for user specified layer");
            return il0Var3;
        }
        if (z && i26 > (i5 << 6)) {
            qf6.j("Data to large for user specified layer");
            return il0Var3;
        }
        hl0 b8 = omg.b(hl0Var, i3, i5);
        int i27 = hl0Var.b / i5;
        hl0 hl0Var3 = new hl0();
        if (z) {
            hl0Var3.b(i6 - 1, 2);
            hl0Var3.b(i27 - 1, 6);
            b2 = omg.b(hl0Var3, 28, 4);
        } else {
            hl0Var3.b(i6 - 1, 5);
            hl0Var3.b(i27 - 1, 11);
            b2 = omg.b(hl0Var3, 40, 4);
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
        il0 il0Var4 = new il0(i7, i7);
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
                        il0Var4.d(iArr3[i40 + i39], iArr3[i40 + i37]);
                    }
                    if (b8.d((i36 << 1) + i33 + i38 + i39)) {
                        int i41 = i34 << 1;
                        il0Var4.d(iArr3[i41 + i37], iArr3[((i28 - 1) - i41) - i39]);
                    }
                    if (b8.d((i36 << 2) + i33 + i38 + i39)) {
                        int i42 = (i28 - 1) - (i34 << 1);
                        il0Var4.d(iArr3[i42 - i39], iArr3[i42 - i37]);
                    }
                    if (b8.d((i36 * 6) + i33 + i38 + i39)) {
                        int i43 = i34 << 1;
                        il0Var4.d(iArr3[((i28 - 1) - i43) - i37], iArr3[i43 + i39]);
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
                    il0Var4.d(i46, i44 - 5);
                }
                if (b2.d(i45 + 7)) {
                    il0Var4.d(i44 + 5, i46);
                }
                if (b2.d(20 - i45)) {
                    il0Var4.d(i46, i44 + 5);
                }
                if (b2.d(27 - i45)) {
                    il0Var4.d(i44 - 5, i46);
                }
                i45++;
            }
        } else {
            while (i45 < 10) {
                int i47 = (i45 / 5) + (i44 - 5) + i45;
                if (b2.d(i45)) {
                    il0Var4.d(i47, i44 - 7);
                }
                if (b2.d(i45 + 10)) {
                    il0Var4.d(i44 + 7, i47);
                }
                if (b2.d(29 - i45)) {
                    il0Var4.d(i47, i44 + 7);
                }
                if (b2.d(39 - i45)) {
                    il0Var4.d(i44 - 7, i47);
                }
                i45++;
            }
        }
        if (z) {
            omg.a(il0Var4, i44, 5);
        } else {
            omg.a(il0Var4, i44, 7);
            int i48 = 0;
            int i49 = 0;
            while (i48 < i28 / 2) {
                for (int i50 = i44 & 1; i50 < i7; i50 += 2) {
                    int i51 = i44 - i49;
                    il0Var4.d(i51, i50);
                    int i52 = i44 + i49;
                    il0Var4.d(i52, i50);
                    il0Var4.d(i50, i51);
                    il0Var4.d(i50, i52);
                }
                i48 += 15;
                i49 += 16;
            }
        }
        int i53 = il0Var4.a;
        int i54 = il0Var4.b;
        int max = Math.max(0, i53);
        int max2 = Math.max(0, i54);
        int min = Math.min(max / i53, max2 / i54);
        int i55 = (max - (i53 * min)) / 2;
        int i56 = (max2 - (i54 * min)) / 2;
        il0 il0Var5 = new il0(max, max2);
        int i57 = 0;
        while (i57 < i54) {
            int i58 = i55;
            int i59 = 0;
            while (i59 < i53) {
                if (il0Var4.b(i59, i57)) {
                    il0Var5.e(i58, i56, min, min);
                }
                i59++;
                i58 += min;
            }
            i57++;
            i56 += min;
        }
        return il0Var5;
    }

    @Override // ac2
    public final int x0() {
        return 0;
    }

    @Override // oqf
    public final kqf y(Class cls, m23 m23Var) {
        m23Var.getClass();
        return new ee6();
    }

    @Override // ac2
    public final boolean y1() {
        return false;
    }

    @Override // ac2
    public final void E1() {
    }

    @Override // ac2
    public final void W0() {
    }

    @Override // ac2
    public final void Z1() {
    }

    @Override // ac2
    public final void i2() {
    }

    @Override // ac2
    public final void m() {
    }

    @Override // ac2
    public final void s() {
    }

    @Override // ac2
    public final void s0() {
    }

    @Override // ac2
    public final void A(hc2 hc2Var) {
    }

    @Override // ac2
    public final void D(hc2 hc2Var) {
    }

    @Override // ac2
    public final void F0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void J1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void K1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void N(hc2 hc2Var) {
    }

    @Override // ac2
    public final void N0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void P(hc2 hc2Var) {
    }

    @Override // ac2
    public final void P1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void S(z77 z77Var) {
    }

    @Override // ac2
    public final void U0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void W(int i) {
    }

    @Override // ac2
    public final void X0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void Y0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void Z0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void a2(hc2 hc2Var) {
    }

    @Override // ac2
    public final void d0(z77 z77Var) {
    }

    @Override // ac2
    public final void e0(String str) {
    }

    @Override // ac2
    public final void e1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void i0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void k2(hc2 hc2Var) {
    }

    @Override // ac2
    public final void n1(w77 w77Var) {
    }

    @Override // ac2
    public final void q(hc2 hc2Var) {
    }

    @Override // ac2
    public final void w1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
    }

    @Override // ac2
    public final void E0(hc2 hc2Var, boolean z) {
    }

    @Override // ac2
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ac2
    public final void M1(String str, String str2) {
    }

    @Override // ac2
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // ac2
    public final void f0(hc2 hc2Var, int i) {
    }

    @Override // ac2
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ac2
    public final void m1(hc2 hc2Var, boolean z) {
    }

    @Override // ac2
    public final void q1(hc2 hc2Var, int i) {
    }

    @Override // ac2
    public final void t(hc2 hc2Var, gfc gfcVar) {
    }

    @Override // ac2
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
    }

    @Override // ac2
    public final void v0(hc2 hc2Var, long j) {
    }

    @Override // ac2
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // ac2
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    @Override // ac2
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // ac2
    public final void P0(hc2 hc2Var, float f2, float f3) {
    }

    @Override // ac2
    public final void X1(hc2 hc2Var, float f2, float f3) {
    }

    @Override // ac2
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override // ac2
    public final void d1(hc2 hc2Var, float f2, float f3) {
    }

    @Override // ac2
    public final void m0(hc2 hc2Var, int i, int i2) {
    }

    @Override // ac2
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override // ac2
    public final void w(hc2 hc2Var, float f2, float f3) {
    }

    @Override // ac2
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    @Override // ac2
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f2, float f3) {
    }

    @Override // ac2
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    @Override // ac2
    public final void r0(hc2 hc2Var, float f2, float f3, boolean z) {
    }

    @Override // ac2
    public final void G(hc2 hc2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // ac2
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // ac2
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f2, float f3) {
    }

    @Override // ac2
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f2, float f3, boolean z) {
    }

    @Override // ac2
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
