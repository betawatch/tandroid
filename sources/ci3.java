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
import android.text.TextUtils;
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
import java.util.Locale;
import java.util.TreeMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ci3 implements ut3, iu8, ln9, gzc, zk6, aw5, m0d, za4, cga, qn2, w1d, hf1, md1, zva {
    public Object a;

    public ci3(byte b) {
        switch (b) {
            case 8:
                this.a = new x05(5, 1.0f, false, (byte) 0);
                break;
            case 14:
                this.a = new yd8(10);
                break;
            case 23:
                this.a = new Bundle();
                break;
            default:
                this.a = new o16();
                break;
        }
    }

    public static void O0(String str, TreeMap treeMap) {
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

    @Override // hf1
    public final nf1 A() {
        ytb ytbVar = (ytb) this.a;
        ytbVar.V1 = true;
        return ytbVar.Y();
    }

    @Override // iu8
    public final boolean A0() {
        return false;
    }

    @Override // iu8
    public final boolean B() {
        return false;
    }

    @Override // hf1
    public final void B0(hb4 hb4Var) {
        ((ytb) this.a).v0(hb4Var);
    }

    @Override // zk6
    public final void C0(int i, int i2) {
        ((g65) this.a).t1.q(i + 1, i2);
    }

    @Override // qn2
    public final boolean D() {
        return false;
    }

    @Override // iu8
    public final boolean D0() {
        return true;
    }

    @Override // iu8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // iu8
    public final boolean E0() {
        return false;
    }

    @Override // hf1
    public final nf1 F() {
        tc8 tc8Var = ((ytb) this.a).v0;
        for (int i = 0; i < tc8Var.getChildCount(); i++) {
            if (tc8Var.getChildAt(i) instanceof nf1) {
                return (nf1) tc8Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // za4
    public final void G() {
        ((fs8) this.a).o0(null, true);
    }

    public final float G0(rq4 rq4Var, rq4 rq4Var2) {
        int i = (int) rq4Var.a;
        int i2 = (int) rq4Var.b;
        int i3 = (int) rq4Var2.a;
        int i4 = (int) rq4Var2.b;
        float Y0 = Y0(i, i2, i3, i4);
        float Y02 = Y0((int) rq4Var2.a, i4, (int) rq4Var.a, i2);
        return Float.isNaN(Y0) ? Y02 / 7.0f : Float.isNaN(Y02) ? Y0 / 7.0f : (Y0 + Y02) / 14.0f;
    }

    @Override // iu8
    public final View H(LaunchActivity launchActivity) {
        return null;
    }

    public final String H0(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            t96 t96Var = (t96) this.a;
            z96 z96Var = new z96(stringWriter, t96Var.a, t96Var.b, t96Var.c, t96Var.d);
            z96Var.h(obj);
            z96Var.j();
            z96Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public final gl I0(float f, float f2, int i, int i2) {
        gl b;
        gl b2;
        int i3 = (int) (f2 * f);
        int max = Math.max(0, i - i3);
        mm0 mm0Var = (mm0) this.a;
        int min = Math.min(mm0Var.a - 1, i + i3) - max;
        float f3 = 3.0f * f;
        if (min < f3) {
            throw e28.a();
        }
        int max2 = Math.max(0, i2 - i3);
        int min2 = Math.min(mm0Var.b - 1, i2 + i3) - max2;
        if (min2 < f3) {
            throw e28.a();
        }
        mm0 mm0Var2 = (mm0) this.a;
        hl hlVar = new hl(mm0Var2, max, max2, min, min2, f);
        int i4 = hlVar.e;
        int i5 = hlVar.c;
        int i6 = i4 + i5;
        int i7 = hlVar.f;
        int i8 = (i7 / 2) + hlVar.d;
        int[] iArr = new int[3];
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = ((i9 & 1) == 0 ? (i9 + 1) / 2 : -((i9 + 1) / 2)) + i8;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i11 = i5;
            while (i11 < i6 && !mm0Var2.b(i11, i10)) {
                i11++;
            }
            int i12 = 0;
            while (i11 < i6) {
                if (!mm0Var2.b(i11, i10)) {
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
                    if (hlVar.a(iArr) && (b2 = hlVar.b(i10, i11, iArr)) != null) {
                        return b2;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i12 = 1;
                }
                i11++;
            }
            if (hlVar.a(iArr) && (b = hlVar.b(i10, i6, iArr)) != null) {
                return b;
            }
        }
        ArrayList arrayList = hlVar.b;
        if (arrayList.isEmpty()) {
            throw e28.a();
        }
        return (gl) arrayList.get(0);
    }

    @Override // md1
    public final void J0(nv7 nv7Var) {
        wg8 wg8Var = (wg8) this.a;
        if (!TextUtils.isEmpty(nv7Var.b)) {
            wg8Var.c0[0].setText(nv7Var.b);
        }
        if (!TextUtils.isEmpty(nv7Var.d)) {
            wg8Var.c0[1].setText(nv7Var.d);
        }
        if (!TextUtils.isEmpty(nv7Var.c)) {
            wg8Var.c0[2].setText(nv7Var.c);
        }
        int i = nv7Var.n;
        if (i != 0) {
            if (i == 1) {
                wg8Var.x = "male";
                wg8Var.c0[4].setText(uo6.M0(2131747073, null));
            } else if (i == 2) {
                wg8Var.x = "female";
                wg8Var.c0[4].setText(uo6.M0(2131747134, null));
            }
        }
        if (!TextUtils.isEmpty(nv7Var.m)) {
            String str = nv7Var.m;
            wg8Var.s = str;
            String str2 = (String) wg8Var.c1.get(str);
            if (str2 != null) {
                wg8Var.c0[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(nv7Var.l)) {
            String str3 = nv7Var.l;
            wg8Var.w = str3;
            String str4 = (String) wg8Var.c1.get(str3);
            if (str4 != null) {
                wg8Var.c0[6].setText(str4);
            }
        }
        int i2 = nv7Var.k;
        if (i2 <= 0 || nv7Var.j <= 0 || nv7Var.i <= 0) {
            return;
        }
        wg8Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(nv7Var.j), Integer.valueOf(nv7Var.i)));
    }

    @Override // hf1
    public final long K() {
        jub jubVar = ((ytb) this.a).M1;
        if (jubVar != null) {
            return jubVar.getCurrentPosition();
        }
        return 0L;
    }

    public final void K0(int i, long j) {
        hz6 hz6Var = (hz6) this.a;
        if (i == 136) {
            hz6Var.h(i);
            hz6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            hz6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            hz6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            hz6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (hz6Var.C) {
                return;
            }
            hz6Var.g(i);
            if (hz6Var.K == -1) {
                hz6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (hz6Var.C) {
                return;
            }
            hz6Var.g(i);
            if (hz6Var.J == -1) {
                hz6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw be8.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw be8.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            hz6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            hz6Var.h(i);
            hz6Var.B.e = j;
            return;
        }
        switch (i) {
            case v28.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    hz6Var.h(i);
                    hz6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    hz6Var.h(i);
                    hz6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    hz6Var.h(i);
                    hz6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    hz6Var.h(i);
                    hz6Var.B.f = -1;
                    return;
                } else {
                    hz6Var.h(i);
                    hz6Var.B.f = 5;
                    return;
                }
            case v28.h2 /* 152 */:
                hz6Var.k(i).d = j == 1;
                return;
            case v28.k2 /* 155 */:
                hz6Var.X = hz6Var.p(j);
                return;
            case v28.o2 /* 159 */:
                hz6Var.h(i);
                hz6Var.B.Q = (int) j;
                return;
            case v28.F2 /* 176 */:
                hz6Var.h(i);
                hz6Var.B.o = (int) j;
                return;
            case v28.I2 /* 179 */:
                if (hz6Var.C) {
                    return;
                }
                hz6Var.g(i);
                hz6Var.H = hz6Var.p(j);
                return;
            case v28.P2 /* 186 */:
                hz6Var.h(i);
                hz6Var.B.p = (int) j;
                return;
            case 215:
                hz6Var.h(i);
                hz6Var.B.d = (int) j;
                return;
            case v28.H3 /* 231 */:
                hz6Var.T = hz6Var.p(j);
                return;
            case v28.N3 /* 238 */:
                hz6Var.e0 = (int) j;
                return;
            case v28.V3 /* 247 */:
                if (hz6Var.C) {
                    return;
                }
                hz6Var.g(i);
                hz6Var.I = (int) j;
                return;
            case v28.Z3 /* 251 */:
                hz6Var.f0 = true;
                return;
            case 16871:
                hz6Var.h(i);
                hz6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw be8.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw be8.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw be8.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw be8.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw be8.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                hz6Var.E = j + hz6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                hz6Var.h(i);
                if (i3 == 0) {
                    hz6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    hz6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    hz6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        hz6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                hz6Var.h(i);
                hz6Var.B.r = (int) j;
                return;
            case 21682:
                hz6Var.h(i);
                hz6Var.B.t = (int) j;
                return;
            case 21690:
                hz6Var.h(i);
                hz6Var.B.s = (int) j;
                return;
            case 21930:
                hz6Var.h(i);
                hz6Var.B.a0 = j == 1;
                return;
            case 21938:
                hz6Var.h(i);
                hz6Var.B.q = (int) j;
                return;
            case 21998:
                hz6Var.h(i);
                hz6Var.B.h = (int) j;
                return;
            case 22186:
                hz6Var.h(i);
                hz6Var.B.U = j;
                return;
            case 22203:
                hz6Var.h(i);
                hz6Var.B.V = j;
                return;
            case 25188:
                hz6Var.h(i);
                hz6Var.B.R = (int) j;
                return;
            case 30114:
                hz6Var.g0 = j;
                return;
            case 30321:
                hz6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    hz6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    hz6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    hz6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        hz6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                hz6Var.h(i);
                hz6Var.B.g = (int) j;
                return;
            case 2807729:
                hz6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        hz6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            hz6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                hz6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        hz6Var.h(i);
                        int j2 = rq2.j((int) j);
                        if (j2 != -1) {
                            hz6Var.B.B = j2;
                            return;
                        }
                        return;
                    case 21947:
                        hz6Var.h(i);
                        int i6 = rq2.i((int) j);
                        if (i6 != -1) {
                            hz6Var.B.A = i6;
                            return;
                        }
                        return;
                    case 21948:
                        hz6Var.h(i);
                        hz6Var.B.D = (int) j;
                        return;
                    case 21949:
                        hz6Var.h(i);
                        hz6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @Override // md1
    public final boolean L(String str, fd1 fd1Var) {
        return false;
    }

    public final void L0() {
        ((ey4) this.a).d.R();
    }

    @Override // zk6
    public final void M(int i, int i2) {
        ((g65) this.a).t1.p(i + 1, i2);
    }

    public final void M0(pu6 pu6Var) {
        av6 av6Var = (av6) this.a;
        boolean z = true;
        av6Var.R = true;
        bv6 bv6Var = av6Var.m0;
        bv6Var.N = false;
        bv6Var.R1(0, false);
        if (cn.P1()) {
            boolean z2 = bv6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = bv6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || bv6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || bv6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            yu6 yu6Var = av6Var.a;
            if (yu6Var != null && "888".equals(yu6Var.getText())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (bv6Var.w) {
                bv6Var.r.clear();
                if (!z2) {
                    bv6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    bv6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    bv6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    bv6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!bv6Var.r.isEmpty()) {
                    SharedPreferences g1 = cq7.g1();
                    if (!g1.getBoolean("firstlogin", true) && !bv6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !bv6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            bv6Var.getParentActivity().requestPermissions((String[]) bv6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            rk4.g(e, true);
                            return;
                        }
                    }
                    g1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bv6Var.getParentActivity());
                    alertDialog$Builder.j(uo6.M0(2131751694, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    ef efVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        efVar.X = uo6.M0(2131754227, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        efVar.X = uo6.M0(2131754228, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        efVar.X = uo6.M0(2131754226, "AllowReadCallLog");
                    }
                    int i3 = d7c.F5;
                    alertDialog$Builder.l(i2, 46, d7c.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    bv6Var.h = bv6Var.showDialog(efVar);
                    av6Var.R = true;
                    return;
                }
            }
            z = true;
        }
        zu6 zu6Var = new zu6((byte) 0, this, pu6Var);
        int i4 = pu6.J;
        pu6Var.h.b.a(z, z);
        cn.h3(zu6Var, 400L);
    }

    @Override // iu8
    public final boolean N() {
        return false;
    }

    public final void N0(u87 u87Var, z77 z77Var, ArrayList arrayList) {
        sb5 sb5Var = (sb5) this.a;
        if (u87Var != sb5Var.y || z77Var == null) {
            if (u87Var == sb5Var.e) {
                if (z77Var != null) {
                    sb5Var.n(sb5Var.d, z77Var);
                }
                sb5Var.d.n(arrayList);
                return;
            }
            return;
        }
        d97 d97Var = sb5Var.x.a;
        String d = z77Var.d();
        e97 e97Var = new e97(d97Var, d, sb5Var.b(d97Var, d), false);
        e97Var.i(z77Var);
        if (sb5Var.d != e97Var) {
            sb5Var.h(sb5Var, e97Var, sb5Var.y, 3, sb5Var.x, arrayList);
            sb5Var.x = null;
            sb5Var.y = null;
        }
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
    
        b2e.g("Id3Peeker", "Skipping ID3 tag with tagLength=" + r10 + " greater than input length=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r6 = new byte[r10];
        java.lang.System.arraycopy(r3.a, r8, r6, 0, 10);
        r17.h(r6, 10, r9, false);
        r6 = new dy5(r18).c(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        r17.a(r9, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ct7 P0(vg3 vg3Var, by5 by5Var, int i) {
        int i2;
        long j = vg3Var.c;
        yd8 yd8Var = (yd8) this.a;
        int i3 = 0;
        ct7 ct7Var = null;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = yd8Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    vg3Var.h(yd8Var.a, i6 - i7, i7, false);
                    yd8Var.N(i5);
                    yd8Var.M(i6);
                    if (yd8Var.a() < 3) {
                        bf5.k("position=", yd8Var.b, ", limit=", yd8Var.c);
                        return null;
                    }
                    int D = yd8Var.D();
                    yd8Var.b -= 3;
                    if (D != 4801587) {
                        if (k2e.a(yd8Var.i()) != -1) {
                            break loop0;
                        }
                    } else {
                        yd8Var.O(3);
                        int A = yd8Var.A();
                        if (A >= 2 && A <= 4) {
                            break;
                        }
                    }
                    if (i4 == 0) {
                        yd8Var.c(20);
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
        vg3Var.f = 0;
        vg3Var.a(i3, false);
        return ct7Var;
    }

    @Override // iu8
    public final View Q() {
        return ((l24) this.a).M1;
    }

    public final void Q0(String str, Bitmap bitmap) {
        ru ruVar = MediaMetadataCompat.d;
        if (!ruVar.containsKey(str) || ((Integer) ruVar.get(str)).intValue() == 2) {
            ((Bundle) this.a).putParcelable(str, bitmap);
        } else {
            to6.k(jz6.n("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    @Override // iu8
    public final boolean R() {
        return false;
    }

    public final void R0(long j) {
        ru ruVar = MediaMetadataCompat.d;
        if (!ruVar.containsKey("android.media.metadata.DURATION") || ((Integer) ruVar.get("android.media.metadata.DURATION")).intValue() == 0) {
            ((Bundle) this.a).putLong("android.media.metadata.DURATION", j);
        } else {
            to6.k("The android.media.metadata.DURATION key cannot be used to put a long");
        }
    }

    public final void S0(String str, String str2) {
        ru ruVar = MediaMetadataCompat.d;
        if (!ruVar.containsKey(str) || ((Integer) ruVar.get(str)).intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, str2);
        } else {
            to6.k(jz6.n("The ", str, " key cannot be used to put a String"));
        }
    }

    @Override // iu8
    public final int T() {
        return 0;
    }

    public final void T0() {
        dv8 dv8Var = (dv8) this.a;
        dv8Var.getClass();
        try {
            p7e p7eVar = (p7e) dv8Var.b;
            Parcel R = p7eVar.R();
            int i = a8e.a;
            R.writeInt(0);
            p7eVar.V(R, 2);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    public final void U0() {
        dv8 dv8Var = (dv8) this.a;
        dv8Var.getClass();
        try {
            p7e p7eVar = (p7e) dv8Var.b;
            Parcel R = p7eVar.R();
            int i = a8e.a;
            R.writeInt(0);
            p7eVar.V(R, 3);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    @Override // hf1
    public final FrameLayout V() {
        return (ytb) this.a;
    }

    @Override // zk6
    public final void V0(int i, int i2) {
        ((g65) this.a).t1.n(i + 1, i2, null);
    }

    public final void W0() {
        dv8 dv8Var = (dv8) this.a;
        dv8Var.getClass();
        try {
            p7e p7eVar = (p7e) dv8Var.b;
            Parcel R = p7eVar.R();
            int i = a8e.a;
            R.writeInt(0);
            p7eVar.V(R, 1);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    @Override // hf1
    public final long X() {
        crb crbVar = ((ytb) this.a).R1;
        if (crbVar == null) {
            return 0L;
        }
        return (long) (crbVar.a0 * crbVar.h0);
    }

    public final float X0(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        ci3 ci3Var;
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
                ci3Var = this;
            } else {
                i12 = 0;
                ci3Var = this;
                i13 = abs;
            }
            if (i12 == ((mm0) ci3Var.a).b(i10, i11)) {
                if (i22 == 2) {
                    return hgf.b(i20, i21, i5, i6);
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
            return hgf.b(i19, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override // iu8
    public final int Y() {
        return ((l24) this.a).N1;
    }

    public final float Y0(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        mm0 mm0Var = (mm0) this.a;
        float X0 = X0(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = mm0Var.a;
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
            int i10 = mm0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (X0(i, i2, (int) (((i5 - i) * f2) + i), i6) + X0) - 1.0f;
    }

    public final void Z0(long j, int i, long j2) {
        hz6 hz6Var = (hz6) this.a;
        hz6Var.q0.getClass();
        if (i == 128) {
            hz6Var.k(i).h = null;
            hz6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            hz6Var.f0 = false;
            hz6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            gz6 gz6Var = new gz6();
            gz6Var.o = -1;
            gz6Var.p = -1;
            gz6Var.q = -1;
            gz6Var.r = -1;
            gz6Var.s = -1;
            gz6Var.t = 0;
            gz6Var.u = -1;
            gz6Var.v = 0.0f;
            gz6Var.w = 0.0f;
            gz6Var.x = 0.0f;
            gz6Var.y = null;
            gz6Var.z = -1;
            gz6Var.A = -1;
            gz6Var.B = -1;
            gz6Var.C = -1;
            gz6Var.D = 1000;
            gz6Var.E = v28.d3;
            gz6Var.F = -1.0f;
            gz6Var.G = -1.0f;
            gz6Var.H = -1.0f;
            gz6Var.I = -1.0f;
            gz6Var.J = -1.0f;
            gz6Var.K = -1.0f;
            gz6Var.L = -1.0f;
            gz6Var.M = -1.0f;
            gz6Var.N = -1.0f;
            gz6Var.O = -1.0f;
            gz6Var.Q = 1;
            gz6Var.R = -1;
            gz6Var.S = -1;
            gz6Var.T = 8000;
            gz6Var.U = 0L;
            gz6Var.V = 0L;
            gz6Var.X = false;
            gz6Var.b0 = true;
            gz6Var.c0 = "eng";
            hz6Var.B = gz6Var;
            gz6Var.a = hz6Var.y;
            return;
        }
        if (i == 187) {
            if (hz6Var.C) {
                return;
            }
            hz6Var.g(i);
            hz6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            hz6Var.D = -1;
            hz6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            hz6Var.h(i);
            hz6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = hz6Var.u;
            if (j3 != -1 && j3 != j) {
                throw be8.a("Multiple Segment elements not supported", null);
            }
            hz6Var.u = j;
            hz6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (hz6Var.C) {
                return;
            }
            hz6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (hz6Var.P == -1 || hz6Var.S) {
                hz6Var.m();
                return;
            } else {
                hz6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            dz6 dz6Var = new dz6();
            dz6Var.b = -9223372036854775807L;
            dz6Var.c = -9223372036854775807L;
            hz6Var.A = dz6Var;
            return;
        }
        if (i != 183 || hz6Var.C) {
            return;
        }
        hz6Var.g(i);
        hz6Var.I = -1;
        hz6Var.J = -1L;
        hz6Var.K = -1L;
    }

    @Override // iu8
    public final void a() {
        bld bldVar = ((l24) this.a).l1;
        if (bldVar == null || !bldVar.x) {
            return;
        }
        bldVar.a.f0();
        bldVar.n();
        bldVar.j0.d(true, true);
    }

    @Override // iu8
    public final boolean a0() {
        return false;
    }

    public final void a1(int i, String str) {
        hz6 hz6Var = (hz6) this.a;
        if (i == 133) {
            hz6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            hz6Var.h(i);
            hz6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                hz6Var.y = str.equals("webm");
                return;
            }
            throw be8.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            hz6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            hz6Var.h(i);
            hz6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            hz6Var.h(i);
            hz6Var.B.c0 = str;
        }
    }

    @Override // iu8
    public final boolean b0() {
        return false;
    }

    public final void b1(wu5 wu5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list == null || (str = (String) list.get(0)) == null || str.length() == 0) {
            return;
        }
        synchronized (((lld) this.a).c) {
        }
        throw new l98(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), wu5Var);
    }

    @Override // iu8
    public final ew8 c0() {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026b, code lost:
    
        throw be8.a("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, int i2, vg3 vg3Var) {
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
        hz6 hz6Var = (hz6) this.a;
        pxc pxcVar = hz6Var.b;
        SparseArray sparseArray = hz6Var.c;
        yd8 yd8Var = hz6Var.m;
        yd8 yd8Var2 = hz6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (hz6Var.V == 2) {
                    gz6 gz6Var = (gz6) sparseArray.get(hz6Var.b0);
                    int i12 = hz6Var.e0;
                    yd8 yd8Var3 = hz6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(gz6Var.c)) {
                        vg3Var.i(i2, false);
                        return;
                    }
                    yd8Var3.K(i2);
                    vg3Var.f(yd8Var3.a, 0, i2, false);
                    if (hz6Var.f) {
                        return;
                    }
                    byte[] bArr = yd8Var3.a;
                    byte[] bArr2 = gp2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        yd8Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                hz6Var.h(i);
                gz6 gz6Var2 = hz6Var.B;
                int i14 = gz6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    vg3Var.i(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                gz6Var2.P = bArr3;
                vg3Var.f(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                hz6Var.h(i);
                byte[] bArr4 = new byte[i2];
                hz6Var.B.k = bArr4;
                vg3Var.f(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                vg3Var.f(bArr5, 0, i2, false);
                hz6Var.h(i);
                hz6Var.B.l = new klc(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(yd8Var.a, (byte) 0);
                vg3Var.f(yd8Var.a, 4 - i2, i2, false);
                yd8Var.N(0);
                hz6Var.D = (int) yd8Var.C();
                return;
            }
            if (i == 25506) {
                hz6Var.h(i);
                byte[] bArr6 = new byte[i2];
                hz6Var.B.m = bArr6;
                vg3Var.f(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw be8.a("Unexpected id: " + i, null);
            }
            hz6Var.h(i);
            byte[] bArr7 = new byte[i2];
            hz6Var.B.y = bArr7;
            vg3Var.f(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (hz6Var.V == 0) {
            hz6Var.b0 = (int) pxcVar.e(vg3Var, false, true, 8);
            hz6Var.c0 = pxcVar.b;
            hz6Var.X = -9223372036854775807L;
            hz6Var.V = (byte) 1;
            yd8Var2.K(0);
        }
        gz6 gz6Var3 = (gz6) sparseArray.get(hz6Var.b0);
        if (gz6Var3 == null) {
            vg3Var.i(i2 - hz6Var.c0, false);
            hz6Var.V = (byte) 0;
            return;
        }
        gz6Var3.d0.getClass();
        if (hz6Var.V == 1) {
            hz6Var.n(vg3Var, 3);
            int i16 = (yd8Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                hz6Var.Z = 1;
                int[] iArr2 = hz6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                hz6Var.a0 = iArr2;
                iArr2[0] = (i2 - hz6Var.c0) - 3;
            } else {
                hz6Var.n(vg3Var, 4);
                int i17 = (yd8Var2.a[3] & v28.d4) + 1;
                hz6Var.Z = i17;
                int[] iArr3 = hz6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                hz6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - hz6Var.c0) - 4;
                    int i19 = hz6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = hz6Var.Z - 1;
                        iArr = hz6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            hz6Var.n(vg3Var, i9);
                            int i23 = yd8Var2.a[i22] & 255;
                            int[] iArr4 = hz6Var.a0;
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
                    iArr[i8] = ((i2 - hz6Var.c0) - i22) - i21;
                } else {
                    if (i16 != 3) {
                        throw be8.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = hz6Var.Z - 1;
                        int[] iArr5 = hz6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = ((i2 - hz6Var.c0) - i26) - i25;
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        hz6Var.n(vg3Var, i28);
                        if (yd8Var2.a[i26] == 0) {
                            throw be8.a("No valid varint length mask found", null);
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
                            if ((yd8Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                hz6Var.n(vg3Var, i7);
                                b2 = b3;
                                j = yd8Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (yd8Var2.a[i28] & 255);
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
                        int[] iArr6 = hz6Var.a0;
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
            byte[] bArr8 = yd8Var2.a;
            hz6Var.W = hz6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + hz6Var.T;
            hz6Var.d0 = (gz6Var3.f == 1 || (i == 163 && (yd8Var2.a[b] & 128) == 128)) ? 1 : i4;
            hz6Var.V = b;
            hz6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = hz6Var.Y;
                if (i32 >= hz6Var.Z) {
                    hz6Var.V = (byte) 0;
                    return;
                } else {
                    hz6Var.i(gz6Var3, ((hz6Var.Y * gz6Var3.g) / 1000) + hz6Var.W, hz6Var.d0, hz6Var.r(vg3Var, gz6Var3, hz6Var.a0[i32], false), 0);
                    hz6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = hz6Var.Y;
                if (i33 >= hz6Var.Z) {
                    return;
                }
                int[] iArr7 = hz6Var.a0;
                iArr7[i33] = hz6Var.r(vg3Var, gz6Var3, iArr7[i33], true);
                hz6Var.Y++;
            }
        }
    }

    @Override // iu8
    public final boolean d0() {
        return false;
    }

    @Override // ln9
    public final void e() {
        ((vp4) this.a).m0.finish();
    }

    @Override // cga
    public final int e0() {
        return 0;
    }

    @Override // ln9
    public final boolean f(float f, float f2, int i, View view) {
        vp4 vp4Var = (vp4) this.a;
        if (view instanceof zwa) {
            vp4Var.f(((zwa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof cxa) {
            vp4Var.f(((cxa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof vwa) {
            vp4Var.f(((vwa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof r13) {
            vp4Var.f(((r13) view).getMessageObject(), view, 0);
            return true;
        }
        if (view instanceof am3) {
            if (!vp4Var.s0.r()) {
                am3 am3Var = (am3) view;
                if (am3Var.W(f)) {
                    vp4Var.m0.K(am3Var);
                    return true;
                }
            }
            vp4Var.f(((am3) view).getMessage(), view, 0);
        }
        return true;
    }

    @Override // qn2
    public final boolean f0(float f, float f2) {
        rw6 rw6Var = (rw6) this.a;
        View view = null;
        rw6Var.S = null;
        int childCount = rw6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = rw6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || rw6Var.T.contains(view)) ? false : true;
    }

    @Override // iu8
    public final boolean g() {
        return false;
    }

    @Override // iu8
    public final void g0() {
        l24 l24Var = (l24) this.a;
        l24Var.L1 = null;
        l24Var.A0();
    }

    @Override // cga
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // iu8
    public final long getDuration() {
        return 0L;
    }

    @Override // qn2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // qn2
    public final void h(View view, float f, float f2) {
        rw6 rw6Var = (rw6) this.a;
        rw6.n(view, f, f2);
        rw6Var.m(false, true, f);
        cn.h3(rw6Var.L, 450L);
        View view2 = rw6Var.S;
        if (view2 != null) {
            view2.performClick();
        }
        rw6Var.S = null;
        rw6Var.invalidate();
        rw6Var.U.a(false, true);
    }

    @Override // w1d
    public final void h0() {
        n07 n07Var = (n07) this.a;
        if (n07Var.y1 != null) {
            n07Var.Y0(0, 1);
        }
    }

    @Override // qn2
    public final boolean i0(View view, float f, float f2) {
        rw6 rw6Var = (rw6) this.a;
        rw6.n(view, f, f2);
        cn.r(rw6Var.L);
        rw6Var.setSkipDrawSelector(true);
        rw6Var.m(true, false, f);
        rw6Var.invalidate();
        rw6Var.U.a(true, true);
        return true;
    }

    @Override // gzc
    public final void invalidate() {
        ((qu4) this.a).p.invalidate();
    }

    @Override // ln9
    public final void j(float f) {
        ((vp4) this.a).m0.r(f);
    }

    @Override // iu8
    public final long k() {
        return 0L;
    }

    @Override // w1d
    public final void k0(y1d y1dVar) {
        n07 n07Var = (n07) this.a;
        n07Var.Q0 = n07Var.e(y1dVar, y1dVar.a, false, 7001);
    }

    @Override // w1d
    public final void l0() {
        ce4 ce4Var = ((n07) this.a).b0;
        if (ce4Var != null) {
            ce4Var.a();
        }
    }

    @Override // hf1
    public final long m0() {
        crb crbVar = ((ytb) this.a).R1;
        if (crbVar == null) {
            return 0L;
        }
        return (long) (crbVar.Z * crbVar.h0);
    }

    @Override // cga
    public final void n(boolean z, float f) {
        sl6 sl6Var = (sl6) this.a;
        ul6 ul6Var = sl6Var.H;
        int round = Math.round(f * 100.0f);
        if (round != ml6.c()) {
            ml6.g = igf.b(round, 0, 100);
            ml6.k();
            ml6.d(false);
            ul6Var.k0();
            ArrayList arrayList = ul6Var.s;
            if (arrayList.isEmpty()) {
                ul6Var.j0();
            } else if (arrayList.size() >= 2) {
                arrayList.set(1, new ol6(2, 0, 0, 0, ml6.c() <= 0 ? uo6.M0(2131748510, null) : ml6.c() >= 100 ? uo6.M0(2131748509, null) : uo6.a0(null, null, 2131748511, String.format("%d%%", Integer.valueOf(ml6.c())))));
                ul6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    sl6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // iu8
    public final void n0() {
        ((l24) this.a).B0();
    }

    @Override // hf1
    public final void o(boolean z) {
        jub jubVar = ((ytb) this.a).M1;
        if (jubVar != null) {
            jubVar.x(-8713, z);
        }
    }

    @Override // hf1
    public final void o0(nf1 nf1Var) {
        ((ytb) this.a).U(nf1Var);
    }

    @Override // w1d
    public final void onFirstFrameRendered() {
        n07 n07Var = (n07) this.a;
        Surface surface = n07Var.y1;
        if (surface != null) {
            n07Var.f1.D(surface);
            n07Var.B1 = true;
        }
    }

    @Override // iu8
    public final int p() {
        return 0;
    }

    @Override // zva
    public final boolean p0() {
        ((jm8) this.a).C0();
        return true;
    }

    @Override // qn2
    public final void q(View view, float f, float f2) {
        rw6 rw6Var = (rw6) this.a;
        rw6.n(view, f, f2);
        rw6Var.m(false, true, f);
        cn.h3(rw6Var.L, 450L);
        rw6Var.S = null;
        rw6Var.invalidate();
        rw6Var.U.a(false, true);
    }

    @Override // iu8
    public final int q0() {
        return ((l24) this.a).O1;
    }

    @Override // qn2
    public final void r0(View view, float f, float f2) {
        rw6 rw6Var = (rw6) this.a;
        rw6.n(view, f, f2);
        rw6Var.m(false, false, f);
        rw6Var.invalidate();
    }

    @Override // iu8
    public final boolean s() {
        return false;
    }

    @Override // iu8
    public final o5a s0() {
        return null;
    }

    @Override // hf1
    public final FrameLayout t() {
        return ((ytb) this.a).s1;
    }

    @Override // iu8
    public final float t0() {
        return 0.0f;
    }

    @Override // hf1
    public final z6c u() {
        return ((ytb) this.a).m1;
    }

    @Override // md1
    public final String v0() {
        return null;
    }

    @Override // za4
    public final hb4 w0() {
        return ((fs8) this.a).w0;
    }

    @Override // zk6
    public final void x(int i, int i2) {
        ((g65) this.a).t1.j(i + 1, i2 + 1);
    }

    @Override // qn2
    public final boolean x0() {
        return true;
    }

    @Override // iu8
    public final boolean y() {
        l24 l24Var = (l24) this.a;
        return (l24Var.M1 == l24Var.k1 && l24Var.w1 && "inapp".equals(cq7.w1(l24Var.a).r4.X0.f)) ? false : true;
    }

    @Override // hf1
    public final void y0(long j) {
        yd4 yd4Var;
        jub jubVar = ((ytb) this.a).M1;
        if (jubVar != null) {
            a1d a1dVar = jubVar.e;
            if (a1dVar == null || ((yd4Var = a1dVar.d) != null && yd4Var.c0())) {
                jubVar.m(j);
            }
        }
    }

    @Override // iu8
    public final boolean z(boolean z, float f, lga lgaVar) {
        return false;
    }

    @Override // zva
    public final void J() {
    }

    @Override // qn2
    public final void P() {
    }

    @Override // qn2
    public final void U() {
    }

    @Override // iu8
    public final void W() {
    }

    @Override // iu8
    public final void i() {
    }

    @Override // md1
    public final void onDismiss() {
    }

    @Override // cga
    public final void w() {
    }

    @Override // md1
    public final void C(String str) {
    }

    @Override // iu8
    public final void F0(int i) {
    }

    @Override // iu8
    public final void I(View view) {
    }

    @Override // iu8
    public final void O(View view) {
    }

    @Override // iu8
    public final void S(mu8 mu8Var) {
    }

    @Override // iu8
    public final void Z(float f) {
    }

    @Override // w1d
    public final void b(a2d a2dVar) {
    }

    @Override // iu8
    public final void c(long j) {
    }

    @Override // iu8
    public final void j0(View view) {
    }

    @Override // iu8
    public final void l(View view) {
    }

    @Override // qn2
    public final void m(float f, float f2) {
    }

    @Override // iu8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override // iu8
    public final void u0(int i, ArrayList arrayList) {
    }

    @Override // qn2
    public final void v(float f, float f2) {
    }

    public /* synthetic */ ci3(Object obj) {
        this.a = obj;
    }

    public ci3(MediaMetadataCompat mediaMetadataCompat) {
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.a = bundle;
        ma7.C(bundle);
    }

    @Override // iu8
    public final void z0(Canvas canvas, int i, int i2) {
    }
}
