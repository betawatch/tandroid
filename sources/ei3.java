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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ei3 implements wt3, iv8, lo9, s0d, bl6, ew5, y1d, bb4, cha, sn2, h3d, jf1, od1, zwa {
    public Object a;

    public ei3(byte b) {
        switch (b) {
            case 8:
                this.a = new z05(5, 1.0f, false, (byte) 0);
                break;
            case 14:
                this.a = new ye8(10);
                break;
            case 23:
                this.a = new Bundle();
                break;
            default:
                this.a = new s16();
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

    @Override // jf1
    public final pf1 A() {
        xub xubVar = (xub) this.a;
        xubVar.V1 = true;
        return xubVar.Y();
    }

    @Override // iv8
    public final boolean A0() {
        return false;
    }

    @Override // iv8
    public final boolean B() {
        return false;
    }

    @Override // jf1
    public final void B0(jb4 jb4Var) {
        ((xub) this.a).v0(jb4Var);
    }

    @Override // iv8
    public final boolean C0() {
        return true;
    }

    @Override // sn2
    public final boolean D() {
        return false;
    }

    @Override // bl6
    public final void D0(int i, int i2) {
        ((j65) this.a).u1.q(i + 1, i2);
    }

    @Override // iv8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // iv8
    public final boolean E0() {
        return false;
    }

    @Override // jf1
    public final pf1 F() {
        td8 td8Var = ((xub) this.a).v0;
        for (int i = 0; i < td8Var.getChildCount(); i++) {
            if (td8Var.getChildAt(i) instanceof pf1) {
                return (pf1) td8Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // bb4
    public final void G() {
        ((ft8) this.a).n0(null, true);
    }

    public final float G0(tq4 tq4Var, tq4 tq4Var2) {
        int i = (int) tq4Var.a;
        int i2 = (int) tq4Var.b;
        int i3 = (int) tq4Var2.a;
        int i4 = (int) tq4Var2.b;
        float Y0 = Y0(i, i2, i3, i4);
        float Y02 = Y0((int) tq4Var2.a, i4, (int) tq4Var.a, i2);
        return Float.isNaN(Y0) ? Y02 / 7.0f : Float.isNaN(Y02) ? Y0 / 7.0f : (Y0 + Y02) / 14.0f;
    }

    @Override // iv8
    public final View H(LaunchActivity launchActivity) {
        return null;
    }

    public final String H0(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            w96 w96Var = (w96) this.a;
            ca6 ca6Var = new ca6(stringWriter, w96Var.a, w96Var.b, w96Var.c, w96Var.d);
            ca6Var.h(obj);
            ca6Var.j();
            ca6Var.b.flush();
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
            throw r28.a();
        }
        int max2 = Math.max(0, i2 - i3);
        int min2 = Math.min(mm0Var.b - 1, i2 + i3) - max2;
        if (min2 < f3) {
            throw r28.a();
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
            throw r28.a();
        }
        return (gl) arrayList.get(0);
    }

    public final void J0(int i, long j) {
        wz6 wz6Var = (wz6) this.a;
        if (i == 136) {
            wz6Var.h(i);
            wz6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            wz6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            wz6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            wz6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (wz6Var.C) {
                return;
            }
            wz6Var.g(i);
            if (wz6Var.K == -1) {
                wz6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (wz6Var.C) {
                return;
            }
            wz6Var.g(i);
            if (wz6Var.J == -1) {
                wz6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw bf8.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw bf8.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            wz6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            wz6Var.h(i);
            wz6Var.B.e = j;
            return;
        }
        switch (i) {
            case j38.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    wz6Var.h(i);
                    wz6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    wz6Var.h(i);
                    wz6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    wz6Var.h(i);
                    wz6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    wz6Var.h(i);
                    wz6Var.B.f = -1;
                    return;
                } else {
                    wz6Var.h(i);
                    wz6Var.B.f = 5;
                    return;
                }
            case j38.h2 /* 152 */:
                wz6Var.k(i).d = j == 1;
                return;
            case j38.k2 /* 155 */:
                wz6Var.X = wz6Var.p(j);
                return;
            case j38.o2 /* 159 */:
                wz6Var.h(i);
                wz6Var.B.Q = (int) j;
                return;
            case j38.F2 /* 176 */:
                wz6Var.h(i);
                wz6Var.B.o = (int) j;
                return;
            case j38.I2 /* 179 */:
                if (wz6Var.C) {
                    return;
                }
                wz6Var.g(i);
                wz6Var.H = wz6Var.p(j);
                return;
            case j38.P2 /* 186 */:
                wz6Var.h(i);
                wz6Var.B.p = (int) j;
                return;
            case 215:
                wz6Var.h(i);
                wz6Var.B.d = (int) j;
                return;
            case j38.H3 /* 231 */:
                wz6Var.T = wz6Var.p(j);
                return;
            case j38.N3 /* 238 */:
                wz6Var.e0 = (int) j;
                return;
            case j38.V3 /* 247 */:
                if (wz6Var.C) {
                    return;
                }
                wz6Var.g(i);
                wz6Var.I = (int) j;
                return;
            case j38.Z3 /* 251 */:
                wz6Var.f0 = true;
                return;
            case 16871:
                wz6Var.h(i);
                wz6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw bf8.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw bf8.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw bf8.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw bf8.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw bf8.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                wz6Var.E = j + wz6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                wz6Var.h(i);
                if (i3 == 0) {
                    wz6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    wz6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    wz6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        wz6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                wz6Var.h(i);
                wz6Var.B.r = (int) j;
                return;
            case 21682:
                wz6Var.h(i);
                wz6Var.B.t = (int) j;
                return;
            case 21690:
                wz6Var.h(i);
                wz6Var.B.s = (int) j;
                return;
            case 21930:
                wz6Var.h(i);
                wz6Var.B.a0 = j == 1;
                return;
            case 21938:
                wz6Var.h(i);
                wz6Var.B.q = (int) j;
                return;
            case 21998:
                wz6Var.h(i);
                wz6Var.B.h = (int) j;
                return;
            case 22186:
                wz6Var.h(i);
                wz6Var.B.U = j;
                return;
            case 22203:
                wz6Var.h(i);
                wz6Var.B.V = j;
                return;
            case 25188:
                wz6Var.h(i);
                wz6Var.B.R = (int) j;
                return;
            case 30114:
                wz6Var.g0 = j;
                return;
            case 30321:
                wz6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    wz6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    wz6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    wz6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        wz6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                wz6Var.h(i);
                wz6Var.B.g = (int) j;
                return;
            case 2807729:
                wz6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        wz6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            wz6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                wz6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        wz6Var.h(i);
                        int j2 = tq2.j((int) j);
                        if (j2 != -1) {
                            wz6Var.B.B = j2;
                            return;
                        }
                        return;
                    case 21947:
                        wz6Var.h(i);
                        int i6 = tq2.i((int) j);
                        if (i6 != -1) {
                            wz6Var.B.A = i6;
                            return;
                        }
                        return;
                    case 21948:
                        wz6Var.h(i);
                        wz6Var.B.D = (int) j;
                        return;
                    case 21949:
                        wz6Var.h(i);
                        wz6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @Override // jf1
    public final long K() {
        ivb ivbVar = ((xub) this.a).M1;
        if (ivbVar != null) {
            return ivbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // od1
    public final void K0(bw7 bw7Var) {
        wh8 wh8Var = (wh8) this.a;
        if (!TextUtils.isEmpty(bw7Var.b)) {
            wh8Var.c0[0].setText(bw7Var.b);
        }
        if (!TextUtils.isEmpty(bw7Var.d)) {
            wh8Var.c0[1].setText(bw7Var.d);
        }
        if (!TextUtils.isEmpty(bw7Var.c)) {
            wh8Var.c0[2].setText(bw7Var.c);
        }
        int i = bw7Var.n;
        if (i != 0) {
            if (i == 1) {
                wh8Var.x = "male";
                wh8Var.c0[4].setText(xo6.M0(2131747070, null));
            } else if (i == 2) {
                wh8Var.x = "female";
                wh8Var.c0[4].setText(xo6.M0(2131747131, null));
            }
        }
        if (!TextUtils.isEmpty(bw7Var.m)) {
            String str = bw7Var.m;
            wh8Var.s = str;
            String str2 = (String) wh8Var.c1.get(str);
            if (str2 != null) {
                wh8Var.c0[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(bw7Var.l)) {
            String str3 = bw7Var.l;
            wh8Var.w = str3;
            String str4 = (String) wh8Var.c1.get(str3);
            if (str4 != null) {
                wh8Var.c0[6].setText(str4);
            }
        }
        int i2 = bw7Var.k;
        if (i2 <= 0 || bw7Var.j <= 0 || bw7Var.i <= 0) {
            return;
        }
        wh8Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(bw7Var.j), Integer.valueOf(bw7Var.i)));
    }

    @Override // od1
    public final boolean L(String str, hd1 hd1Var) {
        return false;
    }

    public final void L0() {
        ((gy4) this.a).d.R();
    }

    @Override // bl6
    public final void M(int i, int i2) {
        ((j65) this.a).u1.p(i + 1, i2);
    }

    public final void M0(su6 su6Var) {
        dv6 dv6Var = (dv6) this.a;
        boolean z = true;
        dv6Var.R = true;
        ev6 ev6Var = dv6Var.m0;
        ev6Var.N = false;
        ev6Var.R1(0, false);
        if (cn.P1()) {
            boolean z2 = ev6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = ev6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || ev6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || ev6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            bv6 bv6Var = dv6Var.a;
            if (bv6Var != null && "888".equals(bv6Var.getText())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (ev6Var.w) {
                ev6Var.r.clear();
                if (!z2) {
                    ev6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    ev6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    ev6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    ev6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!ev6Var.r.isEmpty()) {
                    SharedPreferences f1 = pq7.f1();
                    if (!f1.getBoolean("firstlogin", true) && !ev6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !ev6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            ev6Var.getParentActivity().requestPermissions((String[]) ev6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            tk4.g(e, true);
                            return;
                        }
                    }
                    f1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ev6Var.getParentActivity());
                    alertDialog$Builder.j(xo6.M0(2131751694, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    ef efVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        efVar.X = xo6.M0(2131754227, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        efVar.X = xo6.M0(2131754228, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        efVar.X = xo6.M0(2131754226, "AllowReadCallLog");
                    }
                    int i3 = l8c.F5;
                    alertDialog$Builder.l(i2, 46, l8c.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    ev6Var.h = ev6Var.showDialog(efVar);
                    dv6Var.R = true;
                    return;
                }
            }
            z = true;
        }
        cv6 cv6Var = new cv6((byte) 0, this, su6Var);
        int i4 = su6.J;
        su6Var.h.b.a(z, z);
        cn.h3(cv6Var, 400L);
    }

    @Override // iv8
    public final boolean N() {
        return false;
    }

    public final void N0(j97 j97Var, o87 o87Var, ArrayList arrayList) {
        vb5 vb5Var = (vb5) this.a;
        if (j97Var != vb5Var.y || o87Var == null) {
            if (j97Var == vb5Var.e) {
                if (o87Var != null) {
                    vb5Var.n(vb5Var.d, o87Var);
                }
                vb5Var.d.n(arrayList);
                return;
            }
            return;
        }
        s97 s97Var = vb5Var.x.a;
        String d = o87Var.d();
        t97 t97Var = new t97(s97Var, d, vb5Var.b(s97Var, d), false);
        t97Var.i(o87Var);
        if (vb5Var.d != t97Var) {
            vb5Var.h(vb5Var, t97Var, vb5Var.y, 3, vb5Var.x, arrayList);
            vb5Var.x = null;
            vb5Var.y = null;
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
    
        j3e.g("Id3Peeker", "Skipping ID3 tag with tagLength=" + r10 + " greater than input length=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r6 = new byte[r10];
        java.lang.System.arraycopy(r3.a, r8, r6, 0, 10);
        r17.h(r6, 10, r9, false);
        r6 = new hy5(r18).c(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        r17.a(r9, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qt7 P0(xg3 xg3Var, fy5 fy5Var, int i) {
        int i2;
        long j = xg3Var.c;
        ye8 ye8Var = (ye8) this.a;
        int i3 = 0;
        qt7 qt7Var = null;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = ye8Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    xg3Var.h(ye8Var.a, i6 - i7, i7, false);
                    ye8Var.N(i5);
                    ye8Var.M(i6);
                    if (ye8Var.a() < 3) {
                        ff5.k("position=", ye8Var.b, ", limit=", ye8Var.c);
                        return null;
                    }
                    int D = ye8Var.D();
                    ye8Var.b -= 3;
                    if (D != 4801587) {
                        if (s3e.a(ye8Var.i()) != -1) {
                            break loop0;
                        }
                    } else {
                        ye8Var.O(3);
                        int A = ye8Var.A();
                        if (A >= 2 && A <= 4) {
                            break;
                        }
                    }
                    if (i4 == 0) {
                        ye8Var.c(20);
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
        xg3Var.f = 0;
        xg3Var.a(i3, false);
        return qt7Var;
    }

    @Override // iv8
    public final View Q() {
        return ((n24) this.a).M1;
    }

    public final void Q0(String str, Bitmap bitmap) {
        ru ruVar = MediaMetadataCompat.d;
        if (!ruVar.containsKey(str) || ((Integer) ruVar.get(str)).intValue() == 2) {
            ((Bundle) this.a).putParcelable(str, bitmap);
        } else {
            wo6.j(yz6.m("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    @Override // iv8
    public final boolean R() {
        return false;
    }

    public final void R0(long j) {
        ru ruVar = MediaMetadataCompat.d;
        if (!ruVar.containsKey("android.media.metadata.DURATION") || ((Integer) ruVar.get("android.media.metadata.DURATION")).intValue() == 0) {
            ((Bundle) this.a).putLong("android.media.metadata.DURATION", j);
        } else {
            wo6.j("The android.media.metadata.DURATION key cannot be used to put a long");
        }
    }

    public final void S0(String str, String str2) {
        ru ruVar = MediaMetadataCompat.d;
        if (!ruVar.containsKey(str) || ((Integer) ruVar.get(str)).intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, str2);
        } else {
            wo6.j(yz6.m("The ", str, " key cannot be used to put a String"));
        }
    }

    @Override // iv8
    public final int T() {
        return 0;
    }

    public final void T0() {
        dw8 dw8Var = (dw8) this.a;
        dw8Var.getClass();
        try {
            y8e y8eVar = (y8e) dw8Var.b;
            Parcel R = y8eVar.R();
            int i = j9e.a;
            R.writeInt(0);
            y8eVar.V(R, 2);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final void U0() {
        dw8 dw8Var = (dw8) this.a;
        dw8Var.getClass();
        try {
            y8e y8eVar = (y8e) dw8Var.b;
            Parcel R = y8eVar.R();
            int i = j9e.a;
            R.writeInt(0);
            y8eVar.V(R, 3);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    @Override // jf1
    public final FrameLayout V() {
        return (xub) this.a;
    }

    public final void V0() {
        dw8 dw8Var = (dw8) this.a;
        dw8Var.getClass();
        try {
            y8e y8eVar = (y8e) dw8Var.b;
            Parcel R = y8eVar.R();
            int i = j9e.a;
            R.writeInt(0);
            y8eVar.V(R, 1);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    @Override // bl6
    public final void W0(int i, int i2) {
        ((j65) this.a).u1.n(i + 1, i2, null);
    }

    @Override // jf1
    public final long X() {
        bsb bsbVar = ((xub) this.a).R1;
        if (bsbVar == null) {
            return 0L;
        }
        return (long) (bsbVar.a0 * bsbVar.h0);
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
        ei3 ei3Var;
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
                ei3Var = this;
            } else {
                i12 = 0;
                ei3Var = this;
                i13 = abs;
            }
            if (i12 == ((mm0) ei3Var.a).b(i10, i11)) {
                if (i22 == 2) {
                    return phf.b(i20, i21, i5, i6);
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
            return phf.b(i19, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override // iv8
    public final int Y() {
        return ((n24) this.a).N1;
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
        wz6 wz6Var = (wz6) this.a;
        wz6Var.q0.getClass();
        if (i == 128) {
            wz6Var.k(i).h = null;
            wz6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            wz6Var.f0 = false;
            wz6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            vz6 vz6Var = new vz6();
            vz6Var.o = -1;
            vz6Var.p = -1;
            vz6Var.q = -1;
            vz6Var.r = -1;
            vz6Var.s = -1;
            vz6Var.t = 0;
            vz6Var.u = -1;
            vz6Var.v = 0.0f;
            vz6Var.w = 0.0f;
            vz6Var.x = 0.0f;
            vz6Var.y = null;
            vz6Var.z = -1;
            vz6Var.A = -1;
            vz6Var.B = -1;
            vz6Var.C = -1;
            vz6Var.D = 1000;
            vz6Var.E = j38.d3;
            vz6Var.F = -1.0f;
            vz6Var.G = -1.0f;
            vz6Var.H = -1.0f;
            vz6Var.I = -1.0f;
            vz6Var.J = -1.0f;
            vz6Var.K = -1.0f;
            vz6Var.L = -1.0f;
            vz6Var.M = -1.0f;
            vz6Var.N = -1.0f;
            vz6Var.O = -1.0f;
            vz6Var.Q = 1;
            vz6Var.R = -1;
            vz6Var.S = -1;
            vz6Var.T = 8000;
            vz6Var.U = 0L;
            vz6Var.V = 0L;
            vz6Var.X = false;
            vz6Var.b0 = true;
            vz6Var.c0 = "eng";
            wz6Var.B = vz6Var;
            vz6Var.a = wz6Var.y;
            return;
        }
        if (i == 187) {
            if (wz6Var.C) {
                return;
            }
            wz6Var.g(i);
            wz6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            wz6Var.D = -1;
            wz6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            wz6Var.h(i);
            wz6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = wz6Var.u;
            if (j3 != -1 && j3 != j) {
                throw bf8.a("Multiple Segment elements not supported", null);
            }
            wz6Var.u = j;
            wz6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (wz6Var.C) {
                return;
            }
            wz6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (wz6Var.P == -1 || wz6Var.S) {
                wz6Var.m();
                return;
            } else {
                wz6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            sz6 sz6Var = new sz6();
            sz6Var.b = -9223372036854775807L;
            sz6Var.c = -9223372036854775807L;
            wz6Var.A = sz6Var;
            return;
        }
        if (i != 183 || wz6Var.C) {
            return;
        }
        wz6Var.g(i);
        wz6Var.I = -1;
        wz6Var.J = -1L;
        wz6Var.K = -1L;
    }

    @Override // iv8
    public final void a() {
        kmd kmdVar = ((n24) this.a).l1;
        if (kmdVar == null || !kmdVar.x) {
            return;
        }
        kmdVar.a.f0();
        kmdVar.n();
        kmdVar.j0.d(true, true);
    }

    @Override // iv8
    public final boolean a0() {
        return false;
    }

    public final void a1(int i, String str) {
        wz6 wz6Var = (wz6) this.a;
        if (i == 133) {
            wz6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            wz6Var.h(i);
            wz6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                wz6Var.y = str.equals("webm");
                return;
            }
            throw bf8.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            wz6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            wz6Var.h(i);
            wz6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            wz6Var.h(i);
            wz6Var.B.c0 = str;
        }
    }

    @Override // iv8
    public final boolean b0() {
        return false;
    }

    public final void b1(av5 av5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list == null || (str = (String) list.get(0)) == null || str.length() == 0) {
            return;
        }
        synchronized (((tmd) this.a).c) {
        }
        throw new ja8(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), av5Var);
    }

    @Override // iv8
    public final ex8 c0() {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026b, code lost:
    
        throw bf8.a("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, int i2, xg3 xg3Var) {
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
        wz6 wz6Var = (wz6) this.a;
        xyc xycVar = wz6Var.b;
        SparseArray sparseArray = wz6Var.c;
        ye8 ye8Var = wz6Var.m;
        ye8 ye8Var2 = wz6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (wz6Var.V == 2) {
                    vz6 vz6Var = (vz6) sparseArray.get(wz6Var.b0);
                    int i12 = wz6Var.e0;
                    ye8 ye8Var3 = wz6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(vz6Var.c)) {
                        xg3Var.i(i2, false);
                        return;
                    }
                    ye8Var3.K(i2);
                    xg3Var.f(ye8Var3.a, 0, i2, false);
                    if (wz6Var.f) {
                        return;
                    }
                    byte[] bArr = ye8Var3.a;
                    byte[] bArr2 = ip2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        ye8Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                wz6Var.h(i);
                vz6 vz6Var2 = wz6Var.B;
                int i14 = vz6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    xg3Var.i(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                vz6Var2.P = bArr3;
                xg3Var.f(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                wz6Var.h(i);
                byte[] bArr4 = new byte[i2];
                wz6Var.B.k = bArr4;
                xg3Var.f(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                xg3Var.f(bArr5, 0, i2, false);
                wz6Var.h(i);
                wz6Var.B.l = new umc(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(ye8Var.a, (byte) 0);
                xg3Var.f(ye8Var.a, 4 - i2, i2, false);
                ye8Var.N(0);
                wz6Var.D = (int) ye8Var.C();
                return;
            }
            if (i == 25506) {
                wz6Var.h(i);
                byte[] bArr6 = new byte[i2];
                wz6Var.B.m = bArr6;
                xg3Var.f(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw bf8.a("Unexpected id: " + i, null);
            }
            wz6Var.h(i);
            byte[] bArr7 = new byte[i2];
            wz6Var.B.y = bArr7;
            xg3Var.f(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (wz6Var.V == 0) {
            wz6Var.b0 = (int) xycVar.e(xg3Var, false, true, 8);
            wz6Var.c0 = xycVar.b;
            wz6Var.X = -9223372036854775807L;
            wz6Var.V = (byte) 1;
            ye8Var2.K(0);
        }
        vz6 vz6Var3 = (vz6) sparseArray.get(wz6Var.b0);
        if (vz6Var3 == null) {
            xg3Var.i(i2 - wz6Var.c0, false);
            wz6Var.V = (byte) 0;
            return;
        }
        vz6Var3.d0.getClass();
        if (wz6Var.V == 1) {
            wz6Var.n(xg3Var, 3);
            int i16 = (ye8Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                wz6Var.Z = 1;
                int[] iArr2 = wz6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                wz6Var.a0 = iArr2;
                iArr2[0] = (i2 - wz6Var.c0) - 3;
            } else {
                wz6Var.n(xg3Var, 4);
                int i17 = (ye8Var2.a[3] & j38.d4) + 1;
                wz6Var.Z = i17;
                int[] iArr3 = wz6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                wz6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - wz6Var.c0) - 4;
                    int i19 = wz6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = wz6Var.Z - 1;
                        iArr = wz6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            wz6Var.n(xg3Var, i9);
                            int i23 = ye8Var2.a[i22] & 255;
                            int[] iArr4 = wz6Var.a0;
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
                    iArr[i8] = ((i2 - wz6Var.c0) - i22) - i21;
                } else {
                    if (i16 != 3) {
                        throw bf8.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = wz6Var.Z - 1;
                        int[] iArr5 = wz6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = ((i2 - wz6Var.c0) - i26) - i25;
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        wz6Var.n(xg3Var, i28);
                        if (ye8Var2.a[i26] == 0) {
                            throw bf8.a("No valid varint length mask found", null);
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
                            if ((ye8Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                wz6Var.n(xg3Var, i7);
                                b2 = b3;
                                j = ye8Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (ye8Var2.a[i28] & 255);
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
                        int[] iArr6 = wz6Var.a0;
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
            byte[] bArr8 = ye8Var2.a;
            wz6Var.W = wz6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + wz6Var.T;
            wz6Var.d0 = (vz6Var3.f == 1 || (i == 163 && (ye8Var2.a[b] & 128) == 128)) ? 1 : i4;
            wz6Var.V = b;
            wz6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = wz6Var.Y;
                if (i32 >= wz6Var.Z) {
                    wz6Var.V = (byte) 0;
                    return;
                } else {
                    wz6Var.i(vz6Var3, ((wz6Var.Y * vz6Var3.g) / 1000) + wz6Var.W, wz6Var.d0, wz6Var.r(xg3Var, vz6Var3, wz6Var.a0[i32], false), 0);
                    wz6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = wz6Var.Y;
                if (i33 >= wz6Var.Z) {
                    return;
                }
                int[] iArr7 = wz6Var.a0;
                iArr7[i33] = wz6Var.r(xg3Var, vz6Var3, iArr7[i33], true);
                wz6Var.Y++;
            }
        }
    }

    @Override // iv8
    public final boolean d0() {
        return false;
    }

    @Override // lo9
    public final void e() {
        ((xp4) this.a).m0.finish();
    }

    @Override // sn2
    public final boolean e0(float f, float f2) {
        uw6 uw6Var = (uw6) this.a;
        View view = null;
        uw6Var.S = null;
        int childCount = uw6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = uw6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || uw6Var.T.contains(view)) ? false : true;
    }

    @Override // lo9
    public final boolean f(float f, float f2, int i, View view) {
        xp4 xp4Var = (xp4) this.a;
        if (view instanceof aya) {
            xp4Var.f(((aya) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof dya) {
            xp4Var.f(((dya) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof wxa) {
            xp4Var.f(((wxa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof t13) {
            xp4Var.f(((t13) view).getMessageObject(), view, 0);
            return true;
        }
        if (view instanceof cm3) {
            if (!xp4Var.s0.r()) {
                cm3 cm3Var = (cm3) view;
                if (cm3Var.W(f)) {
                    xp4Var.m0.K(cm3Var);
                    return true;
                }
            }
            xp4Var.f(((cm3) view).getMessage(), view, 0);
        }
        return true;
    }

    @Override // cha
    public final int f0() {
        return 0;
    }

    @Override // iv8
    public final boolean g() {
        return false;
    }

    @Override // h3d
    public final void g0() {
        c17 c17Var = (c17) this.a;
        if (c17Var.y1 != null) {
            c17Var.Y0(0, 1);
        }
    }

    @Override // cha
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // iv8
    public final long getDuration() {
        return 0L;
    }

    @Override // sn2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // sn2
    public final void h(View view, float f, float f2) {
        uw6 uw6Var = (uw6) this.a;
        uw6.n(view, f, f2);
        uw6Var.m(false, true, f);
        cn.h3(uw6Var.L, 450L);
        View view2 = uw6Var.S;
        if (view2 != null) {
            view2.performClick();
        }
        uw6Var.S = null;
        uw6Var.invalidate();
        uw6Var.U.a(false, true);
    }

    @Override // iv8
    public final void h0() {
        n24 n24Var = (n24) this.a;
        n24Var.L1 = null;
        n24Var.A0();
    }

    @Override // sn2
    public final boolean i0(View view, float f, float f2) {
        uw6 uw6Var = (uw6) this.a;
        uw6.n(view, f, f2);
        cn.r(uw6Var.L);
        uw6Var.setSkipDrawSelector(true);
        uw6Var.m(true, false, f);
        uw6Var.invalidate();
        uw6Var.U.a(true, true);
        return true;
    }

    @Override // s0d
    public final void invalidate() {
        ((su4) this.a).p.invalidate();
    }

    @Override // lo9
    public final void j(float f) {
        ((xp4) this.a).m0.r(f);
    }

    @Override // iv8
    public final long k() {
        return 0L;
    }

    @Override // jf1
    public final long k0() {
        bsb bsbVar = ((xub) this.a).R1;
        if (bsbVar == null) {
            return 0L;
        }
        return (long) (bsbVar.Z * bsbVar.h0);
    }

    @Override // h3d
    public final void l0(j3d j3dVar) {
        c17 c17Var = (c17) this.a;
        c17Var.Q0 = c17Var.e(j3dVar, j3dVar.a, false, 7001);
    }

    @Override // h3d
    public final void m0() {
        ee4 ee4Var = ((c17) this.a).b0;
        if (ee4Var != null) {
            ee4Var.a();
        }
    }

    @Override // cha
    public final void n(boolean z, float f) {
        ul6 ul6Var = (ul6) this.a;
        wl6 wl6Var = ul6Var.H;
        int round = Math.round(f * 100.0f);
        if (round != ol6.c()) {
            ol6.g = qhf.b(round, 0, 100);
            ol6.k();
            ol6.d(false);
            wl6Var.k0();
            ArrayList arrayList = wl6Var.s;
            if (arrayList.isEmpty()) {
                wl6Var.j0();
            } else if (arrayList.size() >= 2) {
                arrayList.set(1, new ql6(2, 0, 0, 0, ol6.c() <= 0 ? xo6.M0(2131748507, null) : ol6.c() >= 100 ? xo6.M0(2131748506, null) : xo6.a0(null, null, 2131748508, String.format("%d%%", Integer.valueOf(ol6.c())))));
                wl6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    ul6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // iv8
    public final void n0() {
        ((n24) this.a).B0();
    }

    @Override // jf1
    public final void o(boolean z) {
        ivb ivbVar = ((xub) this.a).M1;
        if (ivbVar != null) {
            ivbVar.x(-8713, z);
        }
    }

    @Override // jf1
    public final void o0(pf1 pf1Var) {
        ((xub) this.a).U(pf1Var);
    }

    @Override // h3d
    public final void onFirstFrameRendered() {
        c17 c17Var = (c17) this.a;
        Surface surface = c17Var.y1;
        if (surface != null) {
            c17Var.f1.D(surface);
            c17Var.B1 = true;
        }
    }

    @Override // iv8
    public final int p() {
        return 0;
    }

    @Override // iv8
    public final int p0() {
        return ((n24) this.a).O1;
    }

    @Override // sn2
    public final void q(View view, float f, float f2) {
        uw6 uw6Var = (uw6) this.a;
        uw6.n(view, f, f2);
        uw6Var.m(false, true, f);
        cn.h3(uw6Var.L, 450L);
        uw6Var.S = null;
        uw6Var.invalidate();
        uw6Var.U.a(false, true);
    }

    @Override // zwa
    public final boolean q0() {
        ((jn8) this.a).C0();
        return true;
    }

    @Override // sn2
    public final void r0(View view, float f, float f2) {
        uw6 uw6Var = (uw6) this.a;
        uw6.n(view, f, f2);
        uw6Var.m(false, false, f);
        uw6Var.invalidate();
    }

    @Override // iv8
    public final boolean s() {
        return false;
    }

    @Override // iv8
    public final p6a s0() {
        return null;
    }

    @Override // jf1
    public final FrameLayout t() {
        return ((xub) this.a).s1;
    }

    @Override // iv8
    public final float t0() {
        return 0.0f;
    }

    @Override // jf1
    public final h8c u() {
        return ((xub) this.a).m1;
    }

    @Override // bb4
    public final jb4 v0() {
        return ((ft8) this.a).w0;
    }

    @Override // od1
    public final String w0() {
        return null;
    }

    @Override // bl6
    public final void x(int i, int i2) {
        ((j65) this.a).u1.j(i + 1, i2 + 1);
    }

    @Override // sn2
    public final boolean x0() {
        return true;
    }

    @Override // iv8
    public final boolean y() {
        n24 n24Var = (n24) this.a;
        return (n24Var.M1 == n24Var.k1 && n24Var.w1 && "inapp".equals(pq7.v1(n24Var.a).r4.X0.f)) ? false : true;
    }

    @Override // jf1
    public final void y0(long j) {
        ae4 ae4Var;
        ivb ivbVar = ((xub) this.a).M1;
        if (ivbVar != null) {
            m2d m2dVar = ivbVar.e;
            if (m2dVar == null || ((ae4Var = m2dVar.d) != null && ae4Var.c0())) {
                ivbVar.m(j);
            }
        }
    }

    @Override // iv8
    public final boolean z(boolean z, float f, lha lhaVar) {
        return false;
    }

    @Override // zwa
    public final void J() {
    }

    @Override // sn2
    public final void P() {
    }

    @Override // sn2
    public final void U() {
    }

    @Override // iv8
    public final void W() {
    }

    @Override // iv8
    public final void i() {
    }

    @Override // od1
    public final void onDismiss() {
    }

    @Override // cha
    public final void w() {
    }

    @Override // od1
    public final void C(String str) {
    }

    @Override // iv8
    public final void F0(int i) {
    }

    @Override // iv8
    public final void I(View view) {
    }

    @Override // iv8
    public final void O(View view) {
    }

    @Override // iv8
    public final void S(mv8 mv8Var) {
    }

    @Override // iv8
    public final void Z(float f) {
    }

    @Override // h3d
    public final void b(l3d l3dVar) {
    }

    @Override // iv8
    public final void c(long j) {
    }

    @Override // iv8
    public final void j0(View view) {
    }

    @Override // iv8
    public final void l(View view) {
    }

    @Override // sn2
    public final void m(float f, float f2) {
    }

    @Override // iv8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override // iv8
    public final void u0(int i, ArrayList arrayList) {
    }

    @Override // sn2
    public final void v(float f, float f2) {
    }

    public /* synthetic */ ei3(Object obj) {
        this.a = obj;
    }

    public ei3(MediaMetadataCompat mediaMetadataCompat) {
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.a = bundle;
        bb7.C(bundle);
    }

    @Override // iv8
    public final void z0(Canvas canvas, int i, int i2) {
    }
}
