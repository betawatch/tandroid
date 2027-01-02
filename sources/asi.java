// default package

import android.graphics.RectF;
import android.media.MediaDrmException;
import android.text.style.CharacterStyle;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class asi implements eq2, y7a, r9f, ml1, rm0, SuccessContinuation, u54, u05, fo6, gb2, lcg, ny8, e50 {
    public static asi b;
    public final /* synthetic */ byte a;
    public static final asi c = new asi(1);
    public static final asi d = new asi(2);
    public static final /* synthetic */ asi e = new asi(3);
    public static final /* synthetic */ asi f = new asi(4);
    public static final asi h = new asi(5);
    public static final asi n = new asi(6);
    public static final asi r = new asi(7);
    public static final /* synthetic */ asi s = new asi(8);
    public static final asi w = new asi(9);
    public static final asi x = new asi(10);
    public static final asi y = new asi(11);
    public static final asi H = new asi(12);

    public /* synthetic */ asi(byte b2) {
        this.a = b2;
    }

    public static synchronized void q0() {
        synchronized (asi.class) {
            if (b == null) {
                b = new asi((byte) 0);
            }
        }
    }

    @Override // gb2
    public final boolean A0() {
        return false;
    }

    @Override // ml1
    public final e B() {
        return null;
    }

    @Override // gb2
    public final boolean B2(long j) {
        return false;
    }

    @Override // lcg
    public final gl0 C(String str, tg0 tg0Var, EnumMap enumMap) {
        int i;
        if (str.isEmpty()) {
            ld6.l("Found empty contents");
            return null;
        }
        if (tg0Var != tg0.d) {
            ld6.i(tg0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        y24 y24Var = y24.a;
        g44 valueOf = enumMap.containsKey(y24Var) ? g44.valueOf(enumMap.get(y24Var).toString()) : g44.b;
        y24 y24Var2 = y24.c;
        if (enumMap.containsKey(y24Var2)) {
            i = Integer.parseInt(enumMap.get(y24Var2).toString());
            if (i < 0) {
                ld6.l(dja.j(i, "Negative margin is not allowed: "));
                return null;
            }
        } else {
            i = 4;
        }
        wz0 wz0Var = (wz0) b34.b(str, valueOf, enumMap).f;
        if (wz0Var == null) {
            fce.a();
            return null;
        }
        if (i < 0) {
            ld6.l(dja.j(i, "Negative quiet zone is not allowed: "));
            return null;
        }
        int i2 = wz0Var.b;
        int i3 = wz0Var.c;
        long j = i << 1;
        long j2 = i2 + j;
        long j3 = i3 + j;
        if (j2 > 2147483647L || j3 > 2147483647L) {
            ld6.l(dja.j(i, "Quiet zone too large: "));
            return null;
        }
        int i4 = (int) j2;
        int i5 = (int) j3;
        int max = Math.max(0, i4);
        int max2 = Math.max(0, i5);
        int min = Math.min(max / i4, max2 / i5);
        int i6 = (max - (i2 * min)) / 2;
        int i7 = (max2 - (i3 * min)) / 2;
        gl0 gl0Var = new gl0(max, max2);
        int i8 = 0;
        while (i8 < i3) {
            int i9 = i6;
            int i10 = 0;
            while (i10 < i2) {
                if (wz0Var.d(i10, i8) == 1) {
                    gl0Var.e(i9, i7, min, min);
                }
                i10++;
                i9 += min;
            }
            i8++;
            i7 += min;
        }
        return gl0Var;
    }

    @Override // gb2
    public final String D(long j) {
        return null;
    }

    @Override // e50
    public final void E(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    @Override // fo6
    public final long F() {
        throw new NoSuchElementException();
    }

    @Override // eq2
    public final Object G(ll2 ll2Var) {
        switch (this.a) {
            case 1:
                Object h2 = ll2Var.h(new y19(kff.class, Executor.class));
                h2.getClass();
                return new d54((Executor) h2);
            case 2:
            default:
                return new q0h((p6h) ll2Var.b(p6h.class), (e54) ll2Var.b(e54.class));
            case 3:
                return new q6h((ih7) ll2Var.b(ih7.class));
        }
    }

    @Override // u54
    public final void H(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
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

    @Override // rm0
    public final float M0() {
        return -1.0f;
    }

    @Override // rm0
    public final float N0() {
        return -1.0f;
    }

    @Override // gb2
    public final boolean O1(nb2 nb2Var, t1d t1dVar, boolean z) {
        return false;
    }

    @Override // gb2
    public final boolean P1() {
        return false;
    }

    @Override // u54
    public final byte[] Q(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // gb2
    public final /* synthetic */ boolean Q1(n57 n57Var) {
        return op1.a(n57Var);
    }

    @Override // rm0
    public final float R0() {
        return 0.0f;
    }

    @Override // gb2
    public final boolean R1(nb2 nb2Var, int i) {
        return false;
    }

    @Override // e50
    public final int S(int i, int i2, int i3) {
        return i << 1;
    }

    @Override // gb2
    public final boolean S0(nb2 nb2Var, oic oicVar) {
        return false;
    }

    @Override // rm0
    public final int T() {
        return 0;
    }

    @Override // u54
    public final void U(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // gb2
    public final boolean W2(int i) {
        return false;
    }

    @Override // gb2
    public final boolean X2(nb2 nb2Var, n57 n57Var) {
        return false;
    }

    @Override // u54
    public final s54 Y(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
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

    @Override // ml1
    public final long a() {
        return 0L;
    }

    @Override // u54
    public final int a0() {
        return 1;
    }

    @Override // rm0
    public final int a1() {
        return 0;
    }

    @Override // r9f
    public final Object apply(Object obj) {
        ahi ahiVar = (ahi) obj;
        try {
            int i = ahiVar.i();
            byte[] bArr = new byte[i];
            fri friVar = new fri(i, bArr);
            rti a = oti.c.a(ahi.class);
            pqf pqfVar = friVar.a;
            if (pqfVar == null) {
                pqfVar = new pqf(friVar);
            }
            a.b(ahiVar, pqfVar);
            if (i - friVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            o7f.g(tm6.p("Serializing ", ahiVar.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    @Override // ml1
    public final long b() {
        return 0L;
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

    @Override // u54
    public final Map d(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // gb2
    public final boolean d2(nb2 nb2Var, jlb jlbVar) {
        return false;
    }

    @Override // y7a
    public final Object e() {
        return new tk7(true);
    }

    @Override // gb2
    public final boolean e0() {
        return false;
    }

    @Override // u54
    public final t54 f() {
        throw new IllegalStateException();
    }

    @Override // gb2
    public final boolean f1(long j) {
        return false;
    }

    @Override // y7a
    public final void g(Object obj, mff mffVar) {
        sv4 a;
        Map a2 = ((tk7) obj).a();
        km8 n2 = mm8.n();
        for (Map.Entry entry : a2.entrySet()) {
            hm8 hm8Var = (hm8) entry.getKey();
            Object value = entry.getValue();
            String str = hm8Var.a;
            if (value instanceof Boolean) {
                pm8 v = rm8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((rm8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                pm8 v2 = rm8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((rm8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                pm8 v3 = rm8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((rm8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                pm8 v4 = rm8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((rm8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                pm8 v5 = rm8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((rm8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                pm8 v6 = rm8.v();
                v6.c();
                ((rm8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                pm8 v7 = rm8.v();
                nm8 o = om8.o();
                o.c();
                ((om8) o.b).l((Set) value);
                v7.c();
                ((rm8) v7.b).D((om8) o.a());
                a = v7.a();
            } else {
                if (!(value instanceof byte[])) {
                    fce.b("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                pm8 v8 = rm8.v();
                byte[] bArr = (byte[]) value;
                p61 h2 = p61.h(0, bArr.length, bArr);
                v8.c();
                ((rm8) v8.b).x(h2);
                a = v8.a();
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((mm8) n2.b).m().put(str, (rm8) a);
        }
        mm8 mm8Var = (mm8) n2.a();
        int a3 = mm8Var.a(null);
        Logger logger = jk2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        jk2 jk2Var = new jk2(mffVar, a3);
        mm8Var.b(jk2Var);
        if (jk2Var.d > 0) {
            jk2Var.j();
        }
    }

    @Override // gb2
    public final int g0() {
        return 0;
    }

    @Override // ny8
    public final Object get() {
        sxf sxfVar = new sxf();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            tag.j("Null flags");
            return null;
        }
        hashMap.put(uo8.a, new ic0(30000L, 86400000L, set));
        if (set == null) {
            tag.j("Null flags");
            return null;
        }
        hashMap.put(uo8.c, new ic0(1000L, 86400000L, set));
        if (set == null) {
            tag.j("Null flags");
            return null;
        }
        Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(xt9.b)));
        if (unmodifiableSet == null) {
            tag.j("Null flags");
            return null;
        }
        hashMap.put(uo8.b, new ic0(86400000L, 86400000L, unmodifiableSet));
        if (hashMap.keySet().size() >= uo8.values().length) {
            return new hc0(sxfVar, hashMap);
        }
        fce.b("Not all priorities have been configured");
        return null;
    }

    @Override // fo6
    public final long i() {
        throw new NoSuchElementException();
    }

    @Override // gb2
    public final int i0(nb2 nb2Var) {
        return 0;
    }

    @Override // gb2
    public final boolean i2() {
        return false;
    }

    @Override // y7a
    public final Object k(FileInputStream fileInputStream) {
        byte[] bArr;
        try {
            mm8 o = mm8.o(fileInputStream);
            tk7 tk7Var = new tk7(false);
            im8[] im8VarArr = (im8[]) Arrays.copyOf(new im8[0], 0);
            tk7Var.b();
            if (im8VarArr.length > 0) {
                im8 im8Var = im8VarArr[0];
                throw null;
            }
            Map l = o.l();
            l.getClass();
            for (Map.Entry entry : l.entrySet()) {
                String str = (String) entry.getKey();
                rm8 rm8Var = (rm8) entry.getValue();
                str.getClass();
                rm8Var.getClass();
                int u = rm8Var.u();
                switch (u == 0 ? -1 : jm8.a[qm8.F(u)]) {
                    case -1:
                        throw new hx2("Value case is null.", null);
                    case 0:
                    default:
                        throw new kp2();
                    case 1:
                        tk7Var.d(new hm8(str), Boolean.valueOf(rm8Var.l()));
                        break;
                    case 2:
                        tk7Var.d(new hm8(str), Float.valueOf(rm8Var.p()));
                        break;
                    case 3:
                        tk7Var.d(new hm8(str), Double.valueOf(rm8Var.o()));
                        break;
                    case 4:
                        tk7Var.d(new hm8(str), Integer.valueOf(rm8Var.q()));
                        break;
                    case 5:
                        tk7Var.d(new hm8(str), Long.valueOf(rm8Var.r()));
                        break;
                    case 6:
                        hm8 hm8Var = new hm8(str);
                        String s2 = rm8Var.s();
                        s2.getClass();
                        tk7Var.d(hm8Var, s2);
                        break;
                    case 7:
                        hm8 hm8Var2 = new hm8(str);
                        gt5 n2 = rm8Var.t().n();
                        n2.getClass();
                        tk7Var.d(hm8Var2, dl2.m(n2));
                        break;
                    case 8:
                        hm8 hm8Var3 = new hm8(str);
                        p61 m = rm8Var.m();
                        int size = m.size();
                        if (size == 0) {
                            bArr = ht5.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            m.k(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        tk7Var.d(hm8Var3, bArr);
                        break;
                    case 9:
                        throw new hx2("Value not set.", null);
                }
            }
            return new tk7(new LinkedHashMap(tk7Var.a()), true);
        } catch (tt5 e2) {
            throw new hx2("Unable to parse preferences proto.", e2);
        }
    }

    @Override // gb2
    public final tu1 k0() {
        return null;
    }

    @Override // ml1, gb2
    public final boolean l() {
        byte b2 = this.a;
        return true;
    }

    @Override // rm0
    public final int l0() {
        return 0;
    }

    @Override // rm0
    public final int m() {
        return 0;
    }

    @Override // ml1
    public final boolean m0(pl1 pl1Var, float f2, float f3) {
        return false;
    }

    @Override // fo6
    public final boolean next() {
        return false;
    }

    @Override // u54
    public final boolean o0(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // gb2
    public final boolean p0(nb2 nb2Var, boc bocVar) {
        return false;
    }

    @Override // gb2
    public final boolean q2(pn pnVar) {
        return false;
    }

    @Override // rm0
    public final int r0() {
        return 0;
    }

    @Override // gb2
    public final boolean t1(nb2 nb2Var, t1d t1dVar) {
        return false;
    }

    @Override // gb2
    public final boolean t2(nb2 nb2Var, w8d w8dVar) {
        return false;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        return Tasks.forResult(Boolean.TRUE);
    }

    @Override // gb2
    public final String u1(nb2 nb2Var) {
        return null;
    }

    @Override // gb2
    public final boolean v0() {
        return false;
    }

    @Override // u54
    public final gs4 w(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // gb2
    public final CharacterStyle w0(nb2 nb2Var) {
        return null;
    }

    @Override // rm0
    public final int w1() {
        return 0;
    }

    @Override // u54
    public final byte[] x() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // gb2
    public final sg8 z2() {
        return null;
    }

    @Override // u05
    public final void N() {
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

    @Override // u05
    public final void j() {
    }

    @Override // gb2
    public final void p() {
    }

    @Override // gb2
    public final void p2() {
    }

    @Override // u54
    public final void release() {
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

    @Override // u54
    public final void J(byte[] bArr) {
    }

    @Override // ml1
    public final void M(long j) {
    }

    @Override // gb2
    public final void M1(nb2 nb2Var) {
    }

    @Override // ml1
    public final void O(cvb cvbVar) {
    }

    @Override // gb2
    public final void P(nb2 nb2Var) {
    }

    @Override // ml1
    public final void R(pl1 pl1Var) {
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

    @Override // ml1
    public final void W(pl1 pl1Var) {
    }

    @Override // ml1
    public final void X(pl1 pl1Var) {
    }

    @Override // gb2
    public final void a3(nb2 nb2Var) {
    }

    @Override // gb2
    public final void g2(nb2 nb2Var) {
    }

    @Override // u54
    public final void h(pk6 pk6Var) {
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

    @Override // ml1
    public final void o(pl1 pl1Var) {
    }

    @Override // gb2
    public final void r1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void s(nb2 nb2Var) {
    }

    @Override // ml1
    public final void u(pl1 pl1Var) {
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

    @Override // u05
    public final void y(x05 x05Var) {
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

    @Override // ml1
    public final void K(pl1 pl1Var, int i) {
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

    @Override // u54
    public final void b0(byte[] bArr, yi8 yi8Var) {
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

    @Override // ml1
    public final void r(pl1 pl1Var, String str) {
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

    @Override // ml1
    public final void f0(pl1 pl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // ml1
    public final void n(n92 n92Var, dsb dsbVar, hbd hbdVar) {
    }

    @Override // gb2
    public final void s1(nb2 nb2Var, float f2, float f3) {
    }

    @Override // ml1
    public final void t(pl1 pl1Var, int i, int i2) {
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

    @Override // ml1
    public final void v(pl1 pl1Var, aqc aqcVar, boolean z, float f2, float f3) {
    }

    @Override // gb2
    public final void B0(nb2 nb2Var, jlb jlbVar, int i, float f2, float f3, boolean z) {
    }

    @Override // gb2
    public final void e2(n57 n57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
