// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.util.SparseArray;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.TreeMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ah3 implements ps3, wt8, sm9, hyc, sj6, xu5, nzc, u94, mfa, pm2, x0d, je1 {
    public Object a;

    public ah3(byte b) {
        switch (b) {
            case 9:
                this.a = new uz4(5, 1.0f, false, (byte) 0);
                break;
            case 15:
                this.a = new jd8(10);
                break;
            case 25:
                this.a = new Bundle();
                break;
            default:
                this.a = new l06();
                break;
        }
    }

    public static void I0(String str, TreeMap treeMap) {
        String[] split = str.split(":", 2);
        if (split.length < 2) {
            return;
        }
        String trim = split[0].trim();
        String trim2 = split[1].trim();
        List list = (List) treeMap.get(trim);
        if (list == null) {
            list = new ArrayList();
            treeMap.put(trim, list);
        }
        list.add(trim2);
    }

    @Override // wt8
    public final boolean A() {
        return false;
    }

    public final float A0(np4 np4Var, np4 np4Var2) {
        int i = (int) np4Var.a;
        int i2 = (int) np4Var.b;
        int i3 = (int) np4Var2.a;
        int i4 = (int) np4Var2.b;
        float S0 = S0(i, i2, i3, i4);
        float S02 = S0((int) np4Var2.a, i4, (int) np4Var.a, i2);
        return Float.isNaN(S0) ? S02 / 7.0f : Float.isNaN(S02) ? S0 / 7.0f : (S0 + S02) / 14.0f;
    }

    @Override // je1
    public final pe1 B() {
        vsb vsbVar = (vsb) this.a;
        vsbVar.T1 = true;
        return vsbVar.Y();
    }

    public final String B0(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            o86 o86Var = (o86) this.a;
            u86 u86Var = new u86(stringWriter, o86Var.a, o86Var.b, o86Var.c, o86Var.d);
            u86Var.h(obj);
            u86Var.j();
            u86Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override // wt8
    public final void C(Rect rect) {
        rect.setEmpty();
    }

    public final gk C0(float f, float f2, int i, int i2) {
        gk b;
        gk b2;
        int i3 = (int) (f2 * f);
        int max = Math.max(0, i - i3);
        ml0 ml0Var = (ml0) this.a;
        int min = Math.min(ml0Var.a - 1, i + i3) - max;
        float f3 = 3.0f * f;
        if (min < f3) {
            throw d18.a();
        }
        int max2 = Math.max(0, i2 - i3);
        int min2 = Math.min(ml0Var.b - 1, i2 + i3) - max2;
        if (min2 < f3) {
            throw d18.a();
        }
        ml0 ml0Var2 = (ml0) this.a;
        hk hkVar = new hk(ml0Var2, max, max2, min, min2, f);
        int i4 = hkVar.e;
        int i5 = hkVar.c;
        int i6 = i4 + i5;
        int i7 = hkVar.f;
        int i8 = (i7 / 2) + hkVar.d;
        int[] iArr = new int[3];
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = ((i9 & 1) == 0 ? (i9 + 1) / 2 : -((i9 + 1) / 2)) + i8;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i11 = i5;
            while (i11 < i6 && !ml0Var2.b(i11, i10)) {
                i11++;
            }
            int i12 = 0;
            while (i11 < i6) {
                if (!ml0Var2.b(i11, i10)) {
                    if (i12 == 1) {
                        i12++;
                    }
                    iArr[i12] = iArr[i12] + 1;
                } else if (i12 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i12 != 2) {
                    i12++;
                    iArr[i12] = iArr[i12] + 1;
                } else {
                    if (hkVar.a(iArr) && (b2 = hkVar.b(i10, i11, iArr)) != null) {
                        return b2;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i12 = 1;
                }
                i11++;
            }
            if (hkVar.a(iArr) && (b = hkVar.b(i10, i6, iArr)) != null) {
                return b;
            }
        }
        ArrayList arrayList = hkVar.b;
        if (arrayList.isEmpty()) {
            throw d18.a();
        }
        return (gk) arrayList.get(0);
    }

    @Override // pm2
    public final boolean D() {
        return false;
    }

    public final void D0(int i, long j) {
        ly6 ly6Var = (ly6) this.a;
        if (i == 136) {
            ly6Var.h(i);
            ly6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            ly6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            ly6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            ly6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (ly6Var.C) {
                return;
            }
            ly6Var.g(i);
            if (ly6Var.K == -1) {
                ly6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (ly6Var.C) {
                return;
            }
            ly6Var.g(i);
            if (ly6Var.J == -1) {
                ly6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw md8.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw md8.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            ly6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            ly6Var.h(i);
            ly6Var.B.e = j;
            return;
        }
        switch (i) {
            case v18.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    ly6Var.h(i);
                    ly6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    ly6Var.h(i);
                    ly6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    ly6Var.h(i);
                    ly6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    ly6Var.h(i);
                    ly6Var.B.f = -1;
                    return;
                } else {
                    ly6Var.h(i);
                    ly6Var.B.f = 5;
                    return;
                }
            case v18.h2 /* 152 */:
                ly6Var.k(i).d = j == 1;
                return;
            case v18.k2 /* 155 */:
                ly6Var.X = ly6Var.p(j);
                return;
            case v18.o2 /* 159 */:
                ly6Var.h(i);
                ly6Var.B.Q = (int) j;
                return;
            case v18.F2 /* 176 */:
                ly6Var.h(i);
                ly6Var.B.o = (int) j;
                return;
            case v18.I2 /* 179 */:
                if (ly6Var.C) {
                    return;
                }
                ly6Var.g(i);
                ly6Var.H = ly6Var.p(j);
                return;
            case v18.P2 /* 186 */:
                ly6Var.h(i);
                ly6Var.B.p = (int) j;
                return;
            case v18.r3 /* 215 */:
                ly6Var.h(i);
                ly6Var.B.d = (int) j;
                return;
            case 231:
                ly6Var.T = ly6Var.p(j);
                return;
            case 238:
                ly6Var.e0 = (int) j;
                return;
            case v18.V3 /* 247 */:
                if (ly6Var.C) {
                    return;
                }
                ly6Var.g(i);
                ly6Var.I = (int) j;
                return;
            case v18.Z3 /* 251 */:
                ly6Var.f0 = true;
                return;
            case 16871:
                ly6Var.h(i);
                ly6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw md8.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw md8.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw md8.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw md8.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw md8.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                ly6Var.E = j + ly6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                ly6Var.h(i);
                if (i3 == 0) {
                    ly6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    ly6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    ly6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        ly6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                ly6Var.h(i);
                ly6Var.B.r = (int) j;
                return;
            case 21682:
                ly6Var.h(i);
                ly6Var.B.t = (int) j;
                return;
            case 21690:
                ly6Var.h(i);
                ly6Var.B.s = (int) j;
                return;
            case 21930:
                ly6Var.h(i);
                ly6Var.B.a0 = j == 1;
                return;
            case 21938:
                ly6Var.h(i);
                ly6Var.B.q = (int) j;
                return;
            case 21998:
                ly6Var.h(i);
                ly6Var.B.h = (int) j;
                return;
            case 22186:
                ly6Var.h(i);
                ly6Var.B.U = j;
                return;
            case 22203:
                ly6Var.h(i);
                ly6Var.B.V = j;
                return;
            case 25188:
                ly6Var.h(i);
                ly6Var.B.R = (int) j;
                return;
            case 30114:
                ly6Var.g0 = j;
                return;
            case 30321:
                ly6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    ly6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    ly6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    ly6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        ly6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                ly6Var.h(i);
                ly6Var.B.g = (int) j;
                return;
            case 2807729:
                ly6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        ly6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            ly6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                ly6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        ly6Var.h(i);
                        int j2 = rp2.j((int) j);
                        if (j2 != -1) {
                            ly6Var.B.B = j2;
                            return;
                        }
                        return;
                    case 21947:
                        ly6Var.h(i);
                        int i6 = rp2.i((int) j);
                        if (i6 != -1) {
                            ly6Var.B.A = i6;
                            return;
                        }
                        return;
                    case 21948:
                        ly6Var.h(i);
                        ly6Var.B.D = (int) j;
                        return;
                    case 21949:
                        ly6Var.h(i);
                        ly6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @Override // wt8
    public final View E(LaunchActivity launchActivity) {
        return null;
    }

    @Override // sj6
    public final void E0(int i, int i2) {
        ((c55) this.a).u1.q(i + 1, i2);
    }

    @Override // je1
    public final pe1 F() {
        dc8 dc8Var = ((vsb) this.a).v0;
        for (int i = 0; i < dc8Var.getChildCount(); i++) {
            if (dc8Var.getChildAt(i) instanceof pe1) {
                return (pe1) dc8Var.getChildAt(i);
            }
        }
        return null;
    }

    public final void F0() {
        ((cx4) this.a).d.R();
    }

    public final void G0(it6 it6Var) {
        tt6 tt6Var = (tt6) this.a;
        boolean z = true;
        tt6Var.R = true;
        ut6 ut6Var = tt6Var.k0;
        ut6Var.N = false;
        ut6Var.J1(0, false);
        if (cm.O1()) {
            boolean z2 = ut6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = ut6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || ut6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || ut6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            rt6 rt6Var = tt6Var.a;
            if (rt6Var != null && "888".equals(rt6Var.getText())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (ut6Var.w) {
                ut6Var.r.clear();
                if (!z2) {
                    ut6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    ut6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    ut6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    ut6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!ut6Var.r.isEmpty()) {
                    SharedPreferences e1 = ep7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !ut6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !ut6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            ut6Var.getParentActivity().requestPermissions((String[]) ut6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            pj4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ut6Var.getParentActivity());
                    alertDialog$Builder.j(on6.M0(2131751730, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    ee eeVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        eeVar.X = on6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        eeVar.X = on6.M0(2131754260, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        eeVar.X = on6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = j6c.F5;
                    alertDialog$Builder.l(i2, 46, j6c.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    ut6Var.h = ut6Var.showDialog(eeVar);
                    tt6Var.R = true;
                    return;
                }
            }
            z = true;
        }
        st6 st6Var = new st6((byte) 0, this, it6Var);
        int i4 = it6.J;
        it6Var.h.b.a(z, z);
        cm.g3(st6Var, 400L);
    }

    @Override // u94
    public final void H() {
        ((sr8) this.a).n0(null, true);
    }

    public final void H0(y77 y77Var, d77 d77Var, ArrayList arrayList) {
        la5 la5Var = (la5) this.a;
        if (y77Var != la5Var.y || d77Var == null) {
            if (y77Var == la5Var.e) {
                if (d77Var != null) {
                    la5Var.n(la5Var.d, d77Var);
                }
                la5Var.d.n(arrayList);
                return;
            }
            return;
        }
        g87 g87Var = la5Var.x.a;
        String d = d77Var.d();
        h87 h87Var = new h87(g87Var, d, la5Var.b(g87Var, d), false);
        h87Var.i(d77Var);
        if (la5Var.d != h87Var) {
            la5Var.h(la5Var, h87Var, la5Var.y, 3, la5Var.x, arrayList);
            la5Var.x = null;
            la5Var.y = null;
        }
    }

    @Override // wt8
    public final boolean I() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        r3.N(r9);
        r8 = r3.b;
        r3.O(6);
        r9 = r3.z();
        r10 = r9 + 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        if (r1 == (-1)) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        if ((r17.m() + r9) <= r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0073, code lost:
    
        v0e.g("Id3Peeker", "Skipping ID3 tag with tagLength=" + r10 + " greater than input length=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r6 = new byte[r10];
        java.lang.System.arraycopy(r3.a, r8, r6, 0, 10);
        r17.l(r6, 10, r9, false);
        r6 = new ax5(r18).c(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        r17.a(r9, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final es7 J0(tf3 tf3Var, yw5 yw5Var, int i) {
        int i2;
        long j = tf3Var.c;
        jd8 jd8Var = (jd8) this.a;
        int i3 = 0;
        es7 es7Var = null;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = jd8Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    tf3Var.l(jd8Var.a, i6 - i7, i7, false);
                    jd8Var.N(i5);
                    jd8Var.M(i6);
                    if (jd8Var.a() < 3) {
                        wd5.k("position=", jd8Var.b, ", limit=", jd8Var.c);
                        return null;
                    }
                    int D = jd8Var.D();
                    jd8Var.b -= 3;
                    if (D != 4801587) {
                        if (e1e.a(jd8Var.i()) != -1) {
                            break loop0;
                        }
                    } else {
                        jd8Var.O(3);
                        int A = jd8Var.A();
                        if (A >= 2 && A <= 4) {
                            break;
                        }
                    }
                    if (i4 == 0) {
                        jd8Var.c(20);
                    }
                    i4++;
                    if (i4 > i) {
                        break loop0;
                    }
                } catch (EOFException unused) {
                }
            }
            i3 += i2;
        }
        tf3Var.f = 0;
        tf3Var.a(i3, false);
        return es7Var;
    }

    @Override // je1
    public final long K() {
        gtb gtbVar = ((vsb) this.a).K1;
        if (gtbVar != null) {
            return gtbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // sj6
    public final void K0(int i, int i2) {
        ((c55) this.a).u1.n(i + 1, i2, null);
    }

    @Override // wt8
    public final View L() {
        return ((f14) this.a).M1;
    }

    public final void L0(String str, Bitmap bitmap) {
        rt rtVar = MediaMetadataCompat.d;
        if (!rtVar.containsKey(str) || ((Integer) rtVar.get(str)).intValue() == 2) {
            ((Bundle) this.a).putParcelable(str, bitmap);
        } else {
            nn6.k(ny6.m("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    @Override // wt8
    public final boolean M() {
        return false;
    }

    public final void M0(long j) {
        rt rtVar = MediaMetadataCompat.d;
        if (!rtVar.containsKey("android.media.metadata.DURATION") || ((Integer) rtVar.get("android.media.metadata.DURATION")).intValue() == 0) {
            ((Bundle) this.a).putLong("android.media.metadata.DURATION", j);
        } else {
            nn6.k("The android.media.metadata.DURATION key cannot be used to put a long");
        }
    }

    public final void N0(String str, String str2) {
        rt rtVar = MediaMetadataCompat.d;
        if (!rtVar.containsKey(str) || ((Integer) rtVar.get(str)).intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, str2);
        } else {
            nn6.k(ny6.m("The ", str, " key cannot be used to put a String"));
        }
    }

    @Override // sj6
    public final void O(int i, int i2) {
        ((c55) this.a).u1.p(i + 1, i2);
    }

    public final void O0() {
        it8 it8Var = (it8) this.a;
        it8Var.getClass();
        try {
            j6e j6eVar = (j6e) it8Var.b;
            Parcel R = j6eVar.R();
            int i = u6e.a;
            R.writeInt(0);
            j6eVar.V(R, 2);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final void P0() {
        it8 it8Var = (it8) this.a;
        it8Var.getClass();
        try {
            j6e j6eVar = (j6e) it8Var.b;
            Parcel R = j6eVar.R();
            int i = u6e.a;
            R.writeInt(0);
            j6eVar.V(R, 3);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    @Override // wt8
    public final int Q() {
        return 0;
    }

    public final void Q0() {
        it8 it8Var = (it8) this.a;
        it8Var.getClass();
        try {
            j6e j6eVar = (j6e) it8Var.b;
            Parcel R = j6eVar.R();
            int i = u6e.a;
            R.writeInt(0);
            j6eVar.V(R, 1);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final float R0(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        ah3 ah3Var;
        int i13;
        int i14 = 1;
        boolean z = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int abs = Math.abs(i7 - i5);
        int abs2 = Math.abs(i8 - i6);
        int i15 = 2;
        int i16 = (-abs) / 2;
        int i17 = i5 < i7 ? 1 : -1;
        int i18 = i6 < i8 ? 1 : -1;
        int i19 = i7 + i17;
        int i20 = i5;
        int i21 = i6;
        int i22 = 0;
        while (true) {
            if (i20 == i19) {
                i9 = i15;
                break;
            }
            if (z) {
                i11 = i20;
                i10 = i21;
            } else {
                i10 = i20;
                i11 = i21;
            }
            boolean z2 = z;
            if (i22 == i14) {
                i12 = i14;
                i13 = abs;
                ah3Var = this;
            } else {
                i12 = 0;
                ah3Var = this;
                i13 = abs;
            }
            if (i12 == ((ml0) ah3Var.a).b(i10, i11)) {
                if (i22 == 2) {
                    return cff.b(i20, i21, i5, i6);
                }
                i22++;
            }
            i16 += abs2;
            if (i16 > 0) {
                if (i21 == i8) {
                    i9 = 2;
                    break;
                }
                i21 += i18;
                i16 -= i13;
            }
            i20 += i17;
            abs = i13;
            z = z2;
            i14 = 1;
            i15 = 2;
        }
        if (i22 == i9) {
            return cff.b(i19, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override // je1
    public final FrameLayout S() {
        return (vsb) this.a;
    }

    public final float S0(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        ml0 ml0Var = (ml0) this.a;
        float R0 = R0(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = ml0Var.a;
            if (i5 >= i7) {
                float f3 = ((i7 - 1) - i) / (i5 - i);
                int i8 = i7 - 1;
                f = f3;
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f4 = i2;
        int i9 = (int) (f4 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f4 / (i2 - i9);
        } else {
            int i10 = ml0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (R0(i, i2, (int) (((i5 - i) * f2) + i), i6) + R0) - 1.0f;
    }

    public final void T0(long j, int i, long j2) {
        ly6 ly6Var = (ly6) this.a;
        ly6Var.q0.getClass();
        if (i == 128) {
            ly6Var.k(i).h = null;
            ly6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            ly6Var.f0 = false;
            ly6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            ky6 ky6Var = new ky6();
            ky6Var.o = -1;
            ky6Var.p = -1;
            ky6Var.q = -1;
            ky6Var.r = -1;
            ky6Var.s = -1;
            ky6Var.t = 0;
            ky6Var.u = -1;
            ky6Var.v = 0.0f;
            ky6Var.w = 0.0f;
            ky6Var.x = 0.0f;
            ky6Var.y = null;
            ky6Var.z = -1;
            ky6Var.A = -1;
            ky6Var.B = -1;
            ky6Var.C = -1;
            ky6Var.D = 1000;
            ky6Var.E = v18.d3;
            ky6Var.F = -1.0f;
            ky6Var.G = -1.0f;
            ky6Var.H = -1.0f;
            ky6Var.I = -1.0f;
            ky6Var.J = -1.0f;
            ky6Var.K = -1.0f;
            ky6Var.L = -1.0f;
            ky6Var.M = -1.0f;
            ky6Var.N = -1.0f;
            ky6Var.O = -1.0f;
            ky6Var.Q = 1;
            ky6Var.R = -1;
            ky6Var.S = -1;
            ky6Var.T = 8000;
            ky6Var.U = 0L;
            ky6Var.V = 0L;
            ky6Var.X = false;
            ky6Var.b0 = true;
            ky6Var.c0 = "eng";
            ly6Var.B = ky6Var;
            ky6Var.a = ly6Var.y;
            return;
        }
        if (i == 187) {
            if (ly6Var.C) {
                return;
            }
            ly6Var.g(i);
            ly6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            ly6Var.D = -1;
            ly6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            ly6Var.h(i);
            ly6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = ly6Var.u;
            if (j3 != -1 && j3 != j) {
                throw md8.a("Multiple Segment elements not supported", null);
            }
            ly6Var.u = j;
            ly6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (ly6Var.C) {
                return;
            }
            ly6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (ly6Var.P == -1 || ly6Var.S) {
                ly6Var.m();
                return;
            } else {
                ly6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            hy6 hy6Var = new hy6();
            hy6Var.b = -9223372036854775807L;
            hy6Var.c = -9223372036854775807L;
            ly6Var.A = hy6Var;
            return;
        }
        if (i != 183 || ly6Var.C) {
            return;
        }
        ly6Var.g(i);
        ly6Var.I = -1;
        ly6Var.J = -1L;
        ly6Var.K = -1L;
    }

    @Override // je1
    public final long U() {
        aqb aqbVar = ((vsb) this.a).P1;
        if (aqbVar == null) {
            return 0L;
        }
        return (long) (aqbVar.a0 * aqbVar.h0);
    }

    public final void U0(int i, String str) {
        ly6 ly6Var = (ly6) this.a;
        if (i == 133) {
            ly6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            ly6Var.h(i);
            ly6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                ly6Var.y = str.equals("webm");
                return;
            }
            throw md8.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            ly6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            ly6Var.h(i);
            ly6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            ly6Var.h(i);
            ly6Var.B.c0 = str;
        }
    }

    @Override // wt8
    public final int V() {
        return ((f14) this.a).N1;
    }

    public final void V0(tt5 tt5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list == null || (str = (String) list.get(0)) == null || str.length() == 0) {
            return;
        }
        synchronized (((ekd) this.a).c) {
        }
        throw new u88(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), tt5Var);
    }

    @Override // wt8
    public final boolean X() {
        return false;
    }

    @Override // wt8
    public final boolean Y() {
        return false;
    }

    @Override // wt8
    public final rv8 Z() {
        return null;
    }

    @Override // wt8
    public final void a() {
        vjd vjdVar = ((f14) this.a).l1;
        if (vjdVar == null || !vjdVar.x) {
            return;
        }
        vjdVar.a.f0();
        vjdVar.n();
        vjdVar.j0.d(true, true);
    }

    @Override // wt8
    public final boolean a0() {
        return false;
    }

    @Override // pm2
    public final boolean b0(float f, float f2) {
        kv6 kv6Var = (kv6) this.a;
        View view = null;
        kv6Var.S = null;
        int childCount = kv6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = kv6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || kv6Var.T.contains(view)) ? false : true;
    }

    @Override // x0d
    public final void c0() {
        rz6 rz6Var = (rz6) this.a;
        if (rz6Var.y1 != null) {
            rz6Var.Y0(0, 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026b, code lost:
    
        throw md8.a("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, int i2, tf3 tf3Var) {
        int i3;
        byte b;
        int i4;
        int i5;
        byte b2;
        int i6;
        long j;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int i10;
        ly6 ly6Var = (ly6) this.a;
        lwc lwcVar = ly6Var.b;
        SparseArray sparseArray = ly6Var.c;
        jd8 jd8Var = ly6Var.m;
        jd8 jd8Var2 = ly6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (ly6Var.V == 2) {
                    ky6 ky6Var = (ky6) sparseArray.get(ly6Var.b0);
                    int i12 = ly6Var.e0;
                    jd8 jd8Var3 = ly6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(ky6Var.c)) {
                        tf3Var.h(i2, false);
                        return;
                    }
                    jd8Var3.K(i2);
                    tf3Var.f(jd8Var3.a, 0, i2, false);
                    if (ly6Var.f) {
                        return;
                    }
                    byte[] bArr = jd8Var3.a;
                    byte[] bArr2 = go2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        jd8Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                ly6Var.h(i);
                ky6 ky6Var2 = ly6Var.B;
                int i14 = ky6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    tf3Var.h(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                ky6Var2.P = bArr3;
                tf3Var.f(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                ly6Var.h(i);
                byte[] bArr4 = new byte[i2];
                ly6Var.B.k = bArr4;
                tf3Var.f(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                tf3Var.f(bArr5, 0, i2, false);
                ly6Var.h(i);
                ly6Var.B.l = new qkc(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(jd8Var.a, (byte) 0);
                tf3Var.f(jd8Var.a, 4 - i2, i2, false);
                jd8Var.N(0);
                ly6Var.D = (int) jd8Var.C();
                return;
            }
            if (i == 25506) {
                ly6Var.h(i);
                byte[] bArr6 = new byte[i2];
                ly6Var.B.m = bArr6;
                tf3Var.f(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw md8.a("Unexpected id: " + i, null);
            }
            ly6Var.h(i);
            byte[] bArr7 = new byte[i2];
            ly6Var.B.y = bArr7;
            tf3Var.f(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (ly6Var.V == 0) {
            ly6Var.b0 = (int) lwcVar.e(tf3Var, false, true, 8);
            ly6Var.c0 = lwcVar.b;
            ly6Var.X = -9223372036854775807L;
            ly6Var.V = (byte) 1;
            jd8Var2.K(0);
        }
        ky6 ky6Var3 = (ky6) sparseArray.get(ly6Var.b0);
        if (ky6Var3 == null) {
            tf3Var.h(i2 - ly6Var.c0, false);
            ly6Var.V = (byte) 0;
            return;
        }
        ky6Var3.d0.getClass();
        if (ly6Var.V == 1) {
            ly6Var.n(tf3Var, 3);
            int i16 = (jd8Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                ly6Var.Z = 1;
                int[] iArr2 = ly6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                ly6Var.a0 = iArr2;
                iArr2[0] = (i2 - ly6Var.c0) - 3;
            } else {
                ly6Var.n(tf3Var, 4);
                int i17 = (jd8Var2.a[3] & v18.d4) + 1;
                ly6Var.Z = i17;
                int[] iArr3 = ly6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                ly6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - ly6Var.c0) - 4;
                    int i19 = ly6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = ly6Var.Z - 1;
                        iArr = ly6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            ly6Var.n(tf3Var, i9);
                            int i23 = jd8Var2.a[i22] & 255;
                            int[] iArr4 = ly6Var.a0;
                            i10 = iArr4[i20] + i23;
                            iArr4[i20] = i10;
                            if (i23 != 255) {
                                break;
                            } else {
                                i22 = i9;
                            }
                        }
                        i21 += i10;
                        i20++;
                        i22 = i9;
                    }
                    iArr[i8] = ((i2 - ly6Var.c0) - i22) - i21;
                } else {
                    if (i16 != 3) {
                        throw md8.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = ly6Var.Z - 1;
                        int[] iArr5 = ly6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = ((i2 - ly6Var.c0) - i26) - i25;
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        ly6Var.n(tf3Var, i28);
                        if (jd8Var2.a[i26] == 0) {
                            throw md8.a("No valid varint length mask found", null);
                        }
                        int i29 = i11;
                        while (true) {
                            if (i29 >= i15) {
                                i5 = i15;
                                b2 = b3;
                                i6 = i11;
                                j = 0;
                                i7 = i28;
                                break;
                            }
                            i5 = i15;
                            int i30 = 1 << (7 - i29);
                            i6 = i11;
                            if ((jd8Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                ly6Var.n(tf3Var, i7);
                                b2 = b3;
                                j = jd8Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (jd8Var2.a[i28] & 255);
                                    i28++;
                                }
                                if (i24 > 0) {
                                    j -= (1 << ((i29 * 7) + 6)) - 1;
                                }
                            } else {
                                i29++;
                                i11 = i6;
                                i15 = i5;
                            }
                        }
                        if (j < -2147483648L || j > 2147483647L) {
                            break;
                        }
                        int i31 = (int) j;
                        int[] iArr6 = ly6Var.a0;
                        if (i24 != 0) {
                            i31 += iArr6[i24 - 1];
                        }
                        iArr6[i24] = i31;
                        i25 += i31;
                        i24++;
                        i26 = i7;
                        i11 = i6;
                        i15 = i5;
                        b3 = b2;
                    }
                }
            }
            b = 2;
            i4 = 0;
            byte[] bArr8 = jd8Var2.a;
            ly6Var.W = ly6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + ly6Var.T;
            ly6Var.d0 = (ky6Var3.f == 1 || (i == 163 && (jd8Var2.a[b] & 128) == 128)) ? 1 : i4;
            ly6Var.V = b;
            ly6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = ly6Var.Y;
                if (i32 >= ly6Var.Z) {
                    ly6Var.V = (byte) 0;
                    return;
                } else {
                    ly6Var.i(ky6Var3, ((ly6Var.Y * ky6Var3.g) / 1000) + ly6Var.W, ly6Var.d0, ly6Var.r(tf3Var, ky6Var3, ly6Var.a0[i32], false), 0);
                    ly6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = ly6Var.Y;
                if (i33 >= ly6Var.Z) {
                    return;
                }
                int[] iArr7 = ly6Var.a0;
                iArr7[i33] = ly6Var.r(tf3Var, ky6Var3, iArr7[i33], true);
                ly6Var.Y++;
            }
        }
    }

    @Override // pm2
    public final boolean d0(View view, float f, float f2) {
        kv6 kv6Var = (kv6) this.a;
        kv6.n(view, f, f2);
        cm.r(kv6Var.L);
        kv6Var.setSkipDrawSelector(true);
        kv6Var.m(true, false, f);
        kv6Var.invalidate();
        kv6Var.U.a(true, true);
        return true;
    }

    @Override // sm9
    public final void e() {
        ((po4) this.a).m0.finish();
    }

    @Override // wt8
    public final void e0() {
        f14 f14Var = (f14) this.a;
        f14Var.L1 = null;
        f14Var.y0();
    }

    @Override // sm9
    public final boolean f(float f, float f2, int i, View view) {
        po4 po4Var = (po4) this.a;
        if (view instanceof jwa) {
            po4Var.f(((jwa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof mwa) {
            po4Var.f(((mwa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof fwa) {
            po4Var.f(((fwa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof r03) {
            po4Var.f(((r03) view).getMessageObject(), view, 0);
            return true;
        }
        if (view instanceof yk3) {
            if (!po4Var.s0.k()) {
                yk3 yk3Var = (yk3) view;
                if (yk3Var.Y(f)) {
                    po4Var.m0.u(yk3Var);
                    return true;
                }
            }
            po4Var.f(((yk3) view).getMessage(), view, 0);
        }
        return true;
    }

    @Override // wt8
    public final boolean g() {
        return false;
    }

    @Override // mfa
    public final int g0() {
        return 0;
    }

    @Override // mfa
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // wt8
    public final long getDuration() {
        return 0L;
    }

    @Override // pm2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // pm2
    public final void h(View view, float f, float f2) {
        kv6 kv6Var = (kv6) this.a;
        kv6.n(view, f, f2);
        kv6Var.m(false, true, f);
        cm.g3(kv6Var.L, 450L);
        View view2 = kv6Var.S;
        if (view2 != null) {
            view2.performClick();
        }
        kv6Var.S = null;
        kv6Var.invalidate();
        kv6Var.U.a(false, true);
    }

    @Override // wt8
    public final void h0() {
        ((f14) this.a).A0();
    }

    @Override // wt8
    public final int i0() {
        return ((f14) this.a).O1;
    }

    @Override // hyc
    public final void invalidate() {
        ((nt4) this.a).p.invalidate();
    }

    @Override // sm9
    public final void j(float f) {
        ((po4) this.a).m0.l(f);
    }

    @Override // pm2
    public final void j0(View view, float f, float f2) {
        kv6 kv6Var = (kv6) this.a;
        kv6.n(view, f, f2);
        kv6Var.m(false, false, f);
        kv6Var.invalidate();
    }

    @Override // wt8
    public final long k() {
        return 0L;
    }

    @Override // x0d
    public final void k0(z0d z0dVar) {
        rz6 rz6Var = (rz6) this.a;
        rz6Var.Q0 = rz6Var.e(z0dVar, z0dVar.a, false, 7001);
    }

    @Override // x0d
    public final void l0() {
        zc4 zc4Var = ((rz6) this.a).b0;
        if (zc4Var != null) {
            zc4Var.a();
        }
    }

    @Override // je1
    public final long m0() {
        aqb aqbVar = ((vsb) this.a).P1;
        if (aqbVar == null) {
            return 0L;
        }
        return (long) (aqbVar.Z * aqbVar.h0);
    }

    @Override // mfa
    public final void n(boolean z, float f) {
        lk6 lk6Var = (lk6) this.a;
        nk6 nk6Var = lk6Var.H;
        int round = Math.round(f * 100.0f);
        if (round != fk6.c()) {
            fk6.g = dff.b(round, 0, 100);
            fk6.k();
            fk6.d(false);
            nk6Var.k0();
            ArrayList arrayList = nk6Var.s;
            if (arrayList.isEmpty()) {
                nk6Var.j0();
            } else if (arrayList.size() >= 2) {
                arrayList.set(1, new hk6(2, 0, 0, 0, fk6.c() <= 0 ? on6.M0(2131748553, null) : fk6.c() >= 100 ? on6.M0(2131748552, null) : on6.a0(null, null, 2131748554, String.format("%d%%", Integer.valueOf(fk6.c())))));
                nk6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    lk6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // je1
    public final void n0(pe1 pe1Var) {
        ((vsb) this.a).U(pe1Var);
    }

    @Override // je1
    public final void o(boolean z) {
        gtb gtbVar = ((vsb) this.a).K1;
        if (gtbVar != null) {
            gtbVar.x(-8713, z);
        }
    }

    @Override // wt8
    public final a5a o0() {
        return null;
    }

    @Override // x0d
    public final void onFirstFrameRendered() {
        rz6 rz6Var = (rz6) this.a;
        Surface surface = rz6Var.y1;
        if (surface != null) {
            rz6Var.f1.J(surface);
            rz6Var.B1 = true;
        }
    }

    @Override // wt8
    public final int p() {
        return 0;
    }

    @Override // wt8
    public final float p0() {
        return 0.0f;
    }

    @Override // pm2
    public final void r(View view, float f, float f2) {
        kv6 kv6Var = (kv6) this.a;
        kv6.n(view, f, f2);
        kv6Var.m(false, true, f);
        cm.g3(kv6Var.L, 450L);
        kv6Var.S = null;
        kv6Var.invalidate();
        kv6Var.U.a(false, true);
    }

    @Override // pm2
    public final boolean r0() {
        return true;
    }

    @Override // wt8
    public final boolean s() {
        return false;
    }

    @Override // u94
    public final ca4 s0() {
        return ((sr8) this.a).w0;
    }

    @Override // wt8
    public final boolean t() {
        f14 f14Var = (f14) this.a;
        return (f14Var.M1 == f14Var.k1 && f14Var.w1 && "inapp".equals(ep7.s1(f14Var.a).q4.S0.f)) ? false : true;
    }

    @Override // je1
    public final FrameLayout u() {
        return ((vsb) this.a).q1;
    }

    @Override // wt8
    public final boolean u0() {
        return false;
    }

    @Override // je1
    public final void v0(long j) {
        vc4 vc4Var;
        gtb gtbVar = ((vsb) this.a).K1;
        if (gtbVar != null) {
            b0d b0dVar = gtbVar.e;
            if (b0dVar == null || ((vc4Var = b0dVar.d) != null && vc4Var.c0())) {
                gtbVar.m(j);
            }
        }
    }

    @Override // je1
    public final void w0(ca4 ca4Var) {
        ((vsb) this.a).v0(ca4Var);
    }

    @Override // sj6
    public final void x(int i, int i2) {
        ((c55) this.a).u1.j(i + 1, i2 + 1);
    }

    @Override // wt8
    public final boolean x0() {
        return true;
    }

    @Override // wt8
    public final boolean y(boolean z, float f, vfa vfaVar) {
        return false;
    }

    @Override // wt8
    public final boolean y0() {
        return false;
    }

    @Override // je1
    public final f6c z() {
        return ((vsb) this.a).k1;
    }

    @Override // pm2
    public final void N() {
    }

    @Override // pm2
    public final void R() {
    }

    @Override // wt8
    public final void T() {
    }

    @Override // wt8
    public final void i() {
    }

    @Override // mfa
    public final void w() {
    }

    @Override // wt8
    public final void G(View view) {
    }

    @Override // wt8
    public final void J(View view) {
    }

    @Override // wt8
    public final void P(au8 au8Var) {
    }

    @Override // wt8
    public final void W(float f) {
    }

    @Override // x0d
    public final void b(b1d b1dVar) {
    }

    @Override // wt8
    public final void c(long j) {
    }

    @Override // wt8
    public final void f0(View view) {
    }

    @Override // wt8
    public final void l(View view) {
    }

    @Override // wt8
    public final void z0(int i) {
    }

    @Override // pm2
    public final void m(float f, float f2) {
    }

    @Override // wt8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override // wt8
    public final void q0(int i, ArrayList arrayList) {
    }

    @Override // pm2
    public final void v(float f, float f2) {
    }

    public /* synthetic */ ah3(Object obj) {
        this.a = obj;
    }

    public ah3(MediaMetadataCompat mediaMetadataCompat) {
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.a = bundle;
        p97.B(bundle);
    }

    @Override // wt8
    public final void t0(Canvas canvas, int i, int i2) {
    }
}
