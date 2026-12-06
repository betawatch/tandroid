// default package

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.p;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ad3 implements qx7, t39, bj4, vq4, t9, eo5, gla, ke8, u39, s38, w5a, wk2, coc, gv3, l03, oh9, xf8, d2a {
    public final /* synthetic */ byte a;
    public Object b;

    public ad3(String str, Charset charset) {
        int i;
        this.a = (byte) 24;
        fv3 fv3Var = new fv3(str, charset);
        CharsetEncoder[] charsetEncoderArr = fv3Var.a;
        int i2 = 0;
        int i3 = -1;
        if (charsetEncoderArr.length == 1) {
            this.b = new int[str.length()];
            while (i2 < ((int[]) this.b).length) {
                char charAt = str.charAt(i2);
                int[] iArr = (int[]) this.b;
                if (charAt == 65535) {
                    charAt = 1000;
                }
                iArr[i2] = charAt;
                i2++;
            }
            return;
        }
        int length = str.length();
        bl7[][] bl7VarArr = (bl7[][]) Array.newInstance((Class<?>) bl7.class, length + 1, charsetEncoderArr.length);
        G(str, fv3Var, bl7VarArr, 0, null);
        for (int i4 = 1; i4 <= length; i4++) {
            for (int i5 = 0; i5 < charsetEncoderArr.length; i5++) {
                bl7 bl7Var = bl7VarArr[i4][i5];
                if (bl7Var != null && i4 < length) {
                    G(str, fv3Var, bl7VarArr, i4, bl7Var);
                }
            }
            for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                bl7VarArr[i4 - 1][i6] = null;
            }
        }
        int i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            bl7 bl7Var2 = bl7VarArr[length][i8];
            if (bl7Var2 != null && (i = bl7Var2.d) < i7) {
                i3 = i8;
                i7 = i;
            }
        }
        if (i3 < 0) {
            fpb.c(xg4.y("Failed to encode \"", str, "\""));
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        bl7 bl7Var3 = bl7VarArr[length][i3];
        while (bl7Var3 != null) {
            bl7 bl7Var4 = bl7Var3.c;
            int i9 = bl7Var3.b;
            char c = bl7Var3.a;
            if (c == 1000) {
                arrayList.add(0, 1000);
            } else {
                byte[] bytes = String.valueOf(c).getBytes(charsetEncoderArr[i9].charset());
                for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                    arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                }
            }
            if ((bl7Var4 == null ? 0 : bl7Var4.b) != i9) {
                arrayList.add(0, Integer.valueOf(ql1.a(charsetEncoderArr[i9].charset()).a[0] + 256));
            }
            bl7Var3 = bl7Var4;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        while (i2 < size) {
            iArr2[i2] = ((Integer) arrayList.get(i2)).intValue();
            i2++;
        }
        this.b = iArr2;
    }

    public static void G(String str, fv3 fv3Var, bl7[][] bl7VarArr, int i, bl7 bl7Var) {
        char charAt = str.charAt(i);
        CharsetEncoder[] charsetEncoderArr = fv3Var.a;
        int length = charsetEncoderArr.length;
        int i2 = fv3Var.b;
        if (i2 < 0 || !(charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt)))) {
            i2 = 0;
        } else {
            length = i2 + 1;
        }
        while (i2 < length) {
            if (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt))) {
                bl7 bl7Var2 = new bl7(charAt, fv3Var, i2, bl7Var);
                bl7[] bl7VarArr2 = bl7VarArr[i + 1];
                bl7 bl7Var3 = bl7VarArr2[i2];
                if (bl7Var3 == null || bl7Var3.d > bl7Var2.d) {
                    bl7VarArr2[i2] = bl7Var2;
                }
            }
            i2++;
        }
    }

    @Override // gla
    public final boolean A() {
        if (!ul.E3()) {
            return true;
        }
        ((td5) this.b).X0().k(0L, 33, null, null, null, null);
        return true;
    }

    @Override // coc
    public final void B() {
        b94 b94Var = ((sr6) this.b).Y;
        if (b94Var != null) {
            b94Var.a();
        }
    }

    @Override // l03
    public final void C(i03 i03Var) {
        kq7 kq7Var = (kq7) this.b;
        kq7Var.t1 = true;
        String str = i03Var.c;
        kq7Var.D1.setText(str);
        kq7Var.B0(str, i03Var);
        kq7Var.t1 = false;
        ul.f3(new ub7(this, (byte) 9), 300L);
        kq7Var.F1.requestFocus();
        jq7 jq7Var = kq7Var.F1;
        jq7Var.setSelection(jq7Var.length());
    }

    @Override // bj4
    public final boolean D() {
        return false;
    }

    @Override // bj4
    public final boolean E() {
        return !((et6) this.b).p.r();
    }

    @Override // ke8
    public final void F() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((is5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026c, code lost:
    
        throw u48.a("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(int i, int i2, hd3 hd3Var) {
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
        lq6 lq6Var = (lq6) this.b;
        zkc zkcVar = lq6Var.b;
        SparseArray sparseArray = lq6Var.c;
        r48 r48Var = lq6Var.m;
        r48 r48Var2 = lq6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (lq6Var.V == 2) {
                    kq6 kq6Var = (kq6) sparseArray.get(lq6Var.b0);
                    int i12 = lq6Var.e0;
                    r48 r48Var3 = lq6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(kq6Var.c)) {
                        hd3Var.l(i2, false);
                        return;
                    }
                    r48Var3.K(i2);
                    hd3Var.c(r48Var3.a, 0, i2, false);
                    if (lq6Var.f) {
                        return;
                    }
                    byte[] bArr = r48Var3.a;
                    byte[] bArr2 = mm2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        r48Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                lq6Var.h(i);
                kq6 kq6Var2 = lq6Var.B;
                int i14 = kq6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    hd3Var.l(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                kq6Var2.P = bArr3;
                hd3Var.c(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                lq6Var.h(i);
                byte[] bArr4 = new byte[i2];
                lq6Var.B.k = bArr4;
                hd3Var.c(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                hd3Var.c(bArr5, 0, i2, false);
                lq6Var.h(i);
                lq6Var.B.l = new o9c(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(r48Var.a, (byte) 0);
                hd3Var.c(r48Var.a, 4 - i2, i2, false);
                r48Var.N(0);
                lq6Var.D = (int) r48Var.C();
                return;
            }
            if (i == 25506) {
                lq6Var.h(i);
                byte[] bArr6 = new byte[i2];
                lq6Var.B.m = bArr6;
                hd3Var.c(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw u48.a("Unexpected id: " + i, null);
            }
            lq6Var.h(i);
            byte[] bArr7 = new byte[i2];
            lq6Var.B.y = bArr7;
            hd3Var.c(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (lq6Var.V == 0) {
            lq6Var.b0 = (int) zkcVar.e(hd3Var, false, true, 8);
            lq6Var.c0 = zkcVar.b;
            lq6Var.X = -9223372036854775807L;
            lq6Var.V = (byte) 1;
            r48Var2.K(0);
        }
        kq6 kq6Var3 = (kq6) sparseArray.get(lq6Var.b0);
        if (kq6Var3 == null) {
            hd3Var.l(i2 - lq6Var.c0, false);
            lq6Var.V = (byte) 0;
            return;
        }
        kq6Var3.d0.getClass();
        if (lq6Var.V == 1) {
            lq6Var.n(hd3Var, 3);
            int i16 = (r48Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                lq6Var.Z = 1;
                int[] iArr2 = lq6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                lq6Var.a0 = iArr2;
                iArr2[0] = (i2 - lq6Var.c0) - 3;
            } else {
                lq6Var.n(hd3Var, 4);
                int i17 = (r48Var2.a[3] & yt7.d4) + 1;
                lq6Var.Z = i17;
                int[] iArr3 = lq6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                lq6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - lq6Var.c0) - 4;
                    int i19 = lq6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = lq6Var.Z - 1;
                        iArr = lq6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            lq6Var.n(hd3Var, i9);
                            int i23 = r48Var2.a[i22] & 255;
                            int[] iArr4 = lq6Var.a0;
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
                    iArr[i8] = xg4.f(i2, lq6Var.c0, i22, i21);
                } else {
                    if (i16 != 3) {
                        throw u48.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = lq6Var.Z - 1;
                        int[] iArr5 = lq6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = xg4.f(i2, lq6Var.c0, i26, i25);
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        lq6Var.n(hd3Var, i28);
                        if (r48Var2.a[i26] == 0) {
                            throw u48.a("No valid varint length mask found", null);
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
                            if ((r48Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                lq6Var.n(hd3Var, i7);
                                b2 = b3;
                                j = r48Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (r48Var2.a[i28] & 255);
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
                        int[] iArr6 = lq6Var.a0;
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
            byte[] bArr8 = r48Var2.a;
            lq6Var.W = lq6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + lq6Var.T;
            lq6Var.d0 = (kq6Var3.f == 1 || (i == 163 && (r48Var2.a[b] & 128) == 128)) ? 1 : i4;
            lq6Var.V = b;
            lq6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = lq6Var.Y;
                if (i32 >= lq6Var.Z) {
                    lq6Var.V = (byte) 0;
                    return;
                } else {
                    lq6Var.i(kq6Var3, ((lq6Var.Y * kq6Var3.g) / 1000) + lq6Var.W, lq6Var.d0, lq6Var.r(hd3Var, kq6Var3, lq6Var.a0[i32], false), 0);
                    lq6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = lq6Var.Y;
                if (i33 >= lq6Var.Z) {
                    return;
                }
                int[] iArr7 = lq6Var.a0;
                iArr7[i33] = lq6Var.r(hd3Var, kq6Var3, iArr7[i33], true);
                lq6Var.Y++;
            }
        }
    }

    @Override // oh9
    public final void J() {
        oib oibVar = (oib) this.b;
        oibVar.d0.a.j();
        oibVar.D0.setViewHidden(false);
    }

    @Override // oh9
    public final void K() {
        oib oibVar = (oib) this.b;
        if (oibVar.j0 != null) {
            oibVar.x0(null, true);
        }
        oibVar.D0.setViewHidden(true);
    }

    public final u45 L() {
        b46 b46Var = (b46) this.b;
        r4f.j("no included points", !Double.isNaN(b46Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(b46Var.b, b46Var.d), new LatLng(b46Var.c, b46Var.e));
        u45 u45Var = new u45();
        u45Var.a = latLngBounds;
        return u45Var;
    }

    public final StringBuilder M() {
        y1 y1Var = (y1) this.b;
        if (!(y1Var instanceof o48)) {
            return null;
        }
        StringBuilder sb = ((o48) y1Var).b.b;
        if (sb.length() != 0) {
            return sb;
        }
        return null;
    }

    public final ad3 N(jo5 jo5Var) {
        b46 b46Var = (b46) this.b;
        LatLng latLng = new LatLng(jo5Var.a, jo5Var.b);
        b46Var.getClass();
        double d = b46Var.b;
        double d2 = latLng.a;
        b46Var.b = Math.min(d, d2);
        b46Var.c = Math.max(b46Var.c, d2);
        boolean isNaN = Double.isNaN(b46Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            b46Var.d = d3;
            b46Var.e = d3;
            return this;
        }
        double d4 = b46Var.d;
        double d5 = b46Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                b46Var.d = d3;
                return this;
            }
            b46Var.e = d3;
        }
        return this;
    }

    @Override // s38
    public final void O(float f) {
        zi8 zi8Var = (zi8) this.b;
        pd8.e(zi8Var.p1).k(String.valueOf(z11.a.indexOf(zi8Var.w0.getCurrentBrush())), f);
        znb znbVar = zi8Var.k1;
        znbVar.c = f;
        zi8Var.o0(znbVar, null);
    }

    public final void P(int i, long j) {
        lq6 lq6Var = (lq6) this.b;
        if (i == 136) {
            lq6Var.h(i);
            lq6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            lq6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            lq6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            lq6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (lq6Var.C) {
                return;
            }
            lq6Var.g(i);
            if (lq6Var.K == -1) {
                lq6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (lq6Var.C) {
                return;
            }
            lq6Var.g(i);
            if (lq6Var.J == -1) {
                lq6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw u48.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw u48.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            lq6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            lq6Var.h(i);
            lq6Var.B.e = j;
            return;
        }
        switch (i) {
            case yt7.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    lq6Var.h(i);
                    lq6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    lq6Var.h(i);
                    lq6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    lq6Var.h(i);
                    lq6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    lq6Var.h(i);
                    lq6Var.B.f = -1;
                    return;
                } else {
                    lq6Var.h(i);
                    lq6Var.B.f = 5;
                    return;
                }
            case yt7.h2 /* 152 */:
                lq6Var.k(i).d = j == 1;
                return;
            case yt7.k2 /* 155 */:
                lq6Var.X = lq6Var.p(j);
                return;
            case yt7.o2 /* 159 */:
                lq6Var.h(i);
                lq6Var.B.Q = (int) j;
                return;
            case yt7.F2 /* 176 */:
                lq6Var.h(i);
                lq6Var.B.o = (int) j;
                return;
            case yt7.I2 /* 179 */:
                if (lq6Var.C) {
                    return;
                }
                lq6Var.g(i);
                lq6Var.H = lq6Var.p(j);
                return;
            case yt7.P2 /* 186 */:
                lq6Var.h(i);
                lq6Var.B.p = (int) j;
                return;
            case yt7.r3 /* 215 */:
                lq6Var.h(i);
                lq6Var.B.d = (int) j;
                return;
            case 231:
                lq6Var.T = lq6Var.p(j);
                return;
            case 238:
                lq6Var.e0 = (int) j;
                return;
            case yt7.V3 /* 247 */:
                if (lq6Var.C) {
                    return;
                }
                lq6Var.g(i);
                lq6Var.I = (int) j;
                return;
            case yt7.Z3 /* 251 */:
                lq6Var.f0 = true;
                return;
            case 16871:
                lq6Var.h(i);
                lq6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw u48.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw u48.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw u48.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw u48.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw u48.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                lq6Var.E = j + lq6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                lq6Var.h(i);
                if (i3 == 0) {
                    lq6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    lq6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    lq6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        lq6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                lq6Var.h(i);
                lq6Var.B.r = (int) j;
                return;
            case 21682:
                lq6Var.h(i);
                lq6Var.B.t = (int) j;
                return;
            case 21690:
                lq6Var.h(i);
                lq6Var.B.s = (int) j;
                return;
            case 21930:
                lq6Var.h(i);
                lq6Var.B.a0 = j == 1;
                return;
            case 21938:
                lq6Var.h(i);
                lq6Var.B.q = (int) j;
                return;
            case 21998:
                lq6Var.h(i);
                lq6Var.B.h = (int) j;
                return;
            case 22186:
                lq6Var.h(i);
                lq6Var.B.U = j;
                return;
            case 22203:
                lq6Var.h(i);
                lq6Var.B.V = j;
                return;
            case 25188:
                lq6Var.h(i);
                lq6Var.B.R = (int) j;
                return;
            case 30114:
                lq6Var.g0 = j;
                return;
            case 30321:
                lq6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    lq6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    lq6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    lq6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        lq6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                lq6Var.h(i);
                lq6Var.B.g = (int) j;
                return;
            case 2807729:
                lq6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        lq6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            lq6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                lq6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        lq6Var.h(i);
                        int g = wn2.g((int) j);
                        if (g != -1) {
                            lq6Var.B.B = g;
                            return;
                        }
                        return;
                    case 21947:
                        lq6Var.h(i);
                        int f = wn2.f((int) j);
                        if (f != -1) {
                            lq6Var.B.A = f;
                            return;
                        }
                        return;
                    case 21948:
                        lq6Var.h(i);
                        lq6Var.B.D = (int) j;
                        return;
                    case 21949:
                        lq6Var.h(i);
                        lq6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    public final void Q(wl6 wl6Var) {
        hm6 hm6Var = (hm6) this.b;
        boolean z = true;
        hm6Var.O = true;
        im6 im6Var = hm6Var.h0;
        im6Var.K = false;
        im6Var.B1(0, false);
        if (ul.N1()) {
            boolean z2 = im6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = im6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || im6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || im6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            em6 em6Var = hm6Var.a;
            if (em6Var != null && "888".equals(em6Var.getText())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (im6Var.w) {
                im6Var.r.clear();
                if (!z2) {
                    im6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    im6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    im6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    im6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!im6Var.r.isEmpty()) {
                    SharedPreferences e1 = qh7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !im6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !im6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            im6Var.getParentActivity().requestPermissions((String[]) im6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            if4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(im6Var.getParentActivity());
                    alertDialog$Builder.j(fg6.M0(2131751729, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    wd wdVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        wdVar.U = fg6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        wdVar.U = fg6.M0(2131754260, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        wdVar.U = fg6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = svb.L5;
                    alertDialog$Builder.l(i2, 46, svb.x0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    im6Var.h = im6Var.showDialog(wdVar);
                    hm6Var.O = true;
                    return;
                }
            }
            z = true;
        }
        gm6 gm6Var = new gm6((byte) 0, this, wl6Var);
        int i4 = wl6.G;
        wl6Var.h.f(z, z);
        ul.f3(gm6Var, 400L);
    }

    @Override // wk2
    public final boolean Q0(float f, float f2) {
        yn6 yn6Var = (yn6) this.b;
        View view = null;
        yn6Var.P = null;
        int childCount = yn6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = yn6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || yn6Var.Q.contains(view)) ? false : true;
    }

    public final void R(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.R0) {
            return;
        }
        pVar.N0(true, false);
        pVar.J0(false);
        if ((exc instanceof f1) || (exc instanceof g1)) {
            xj.t0(fg6.M0(2131747079, null), pVar);
        } else {
            xj.t0(exc.getMessage(), pVar);
        }
    }

    public final void S(long j, int i, long j2) {
        lq6 lq6Var = (lq6) this.b;
        lq6Var.q0.getClass();
        if (i == 128) {
            lq6Var.k(i).h = null;
            lq6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            lq6Var.f0 = false;
            lq6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            kq6 kq6Var = new kq6();
            kq6Var.o = -1;
            kq6Var.p = -1;
            kq6Var.q = -1;
            kq6Var.r = -1;
            kq6Var.s = -1;
            kq6Var.t = 0;
            kq6Var.u = -1;
            kq6Var.v = 0.0f;
            kq6Var.w = 0.0f;
            kq6Var.x = 0.0f;
            kq6Var.y = null;
            kq6Var.z = -1;
            kq6Var.A = -1;
            kq6Var.B = -1;
            kq6Var.C = -1;
            kq6Var.D = 1000;
            kq6Var.E = yt7.d3;
            kq6Var.F = -1.0f;
            kq6Var.G = -1.0f;
            kq6Var.H = -1.0f;
            kq6Var.I = -1.0f;
            kq6Var.J = -1.0f;
            kq6Var.K = -1.0f;
            kq6Var.L = -1.0f;
            kq6Var.M = -1.0f;
            kq6Var.N = -1.0f;
            kq6Var.O = -1.0f;
            kq6Var.Q = 1;
            kq6Var.R = -1;
            kq6Var.S = -1;
            kq6Var.T = 8000;
            kq6Var.U = 0L;
            kq6Var.V = 0L;
            kq6Var.X = false;
            kq6Var.b0 = true;
            kq6Var.c0 = "eng";
            lq6Var.B = kq6Var;
            kq6Var.a = lq6Var.y;
            return;
        }
        if (i == 187) {
            if (lq6Var.C) {
                return;
            }
            lq6Var.g(i);
            lq6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            lq6Var.D = -1;
            lq6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            lq6Var.h(i);
            lq6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = lq6Var.u;
            if (j3 != -1 && j3 != j) {
                throw u48.a("Multiple Segment elements not supported", null);
            }
            lq6Var.u = j;
            lq6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (lq6Var.C) {
                return;
            }
            lq6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (lq6Var.P == -1 || lq6Var.S) {
                lq6Var.m();
                return;
            } else {
                lq6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            hq6 hq6Var = new hq6();
            hq6Var.b = -9223372036854775807L;
            hq6Var.c = -9223372036854775807L;
            lq6Var.A = hq6Var;
            return;
        }
        if (i != 183 || lq6Var.C) {
            return;
        }
        lq6Var.g(i);
        lq6Var.I = -1;
        lq6Var.J = -1L;
        lq6Var.K = -1L;
    }

    public final void T(int i, String str) {
        lq6 lq6Var = (lq6) this.b;
        if (i == 133) {
            lq6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            lq6Var.h(i);
            lq6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                lq6Var.y = str.equals("webm");
                return;
            }
            throw u48.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            lq6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            lq6Var.h(i);
            lq6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            lq6Var.h(i);
            lq6Var.B.c0 = str;
        }
    }

    @Override // wk2
    public final boolean T0(View view, float f, float f2) {
        yn6 yn6Var = (yn6) this.b;
        yn6.n(view, f, f2);
        ul.r(yn6Var.I);
        yn6Var.setSkipDrawSelector(true);
        yn6Var.m(true, false, f);
        yn6Var.invalidate();
        yn6Var.R.a(true, true);
        return true;
    }

    @Override // d2a
    public final boolean U(int i, View view) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0040, code lost:
    
        if (r2 == 1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0045, code lost:
    
        if (r2 == 3) goto L20;
     */
    @Override // qx7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(Object obj) {
        switch (this.a) {
            case 1:
                u76 u76Var = (u76) obj;
                xh3 xh3Var = (xh3) this.b;
                if (u76Var != null && xh3Var.s0) {
                    ql4.g(xh3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
                    break;
                }
                break;
            default:
                Integer num = (Integer) obj;
                gl4 gl4Var = (gl4) this.b;
                Handler handler = gl4Var.B0;
                lw3 lw3Var = gl4Var.C0;
                handler.removeCallbacks(lw3Var);
                int intValue = num.intValue();
                if (gl4Var.G0 != null) {
                    int i = gl4Var.D0.w;
                    Context n = gl4Var.n();
                    Drawable drawable = null;
                    if (n == null) {
                        Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
                    } else {
                        int i2 = R.drawable.fingerprint_dialog_fp_icon;
                        if (i != 0 || intValue != 1) {
                            if (i != 1 || intValue != 2) {
                                if (i == 2) {
                                }
                                if (i == 1) {
                                    break;
                                }
                            } else {
                                i2 = R.drawable.fingerprint_dialog_error;
                            }
                        }
                        drawable = n.getDrawable(i2);
                    }
                    if (drawable != null) {
                        gl4Var.G0.setImageDrawable(drawable);
                        if ((i != 0 || intValue != 1) && ((i == 1 && intValue == 2) || (i == 2 && intValue == 1))) {
                            el4.a(drawable);
                        }
                        gl4Var.D0.w = intValue;
                    }
                }
                int intValue2 = num.intValue();
                TextView textView = gl4Var.H0;
                if (textView != null) {
                    textView.setTextColor(intValue2 == 2 ? gl4Var.E0 : gl4Var.F0);
                }
                handler.postDelayed(lw3Var, 2000L);
                break;
        }
    }

    @Override // wk2
    public final boolean X1() {
        return true;
    }

    @Override // d2a
    public final void a(float f) {
        hg8 hg8Var = (hg8) this.b;
        gg8[] gg8VarArr = hg8Var.n;
        if (f != 1.0f || gg8VarArr[1].getVisibility() == 0) {
            if (hg8Var.w) {
                gg8VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                gg8VarArr[1].setTranslationX(gg8VarArr[0].getMeasuredWidth() - (f * gg8VarArr[0].getMeasuredWidth()));
            } else {
                gg8VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                gg8VarArr[1].setTranslationX((f * gg8VarArr[0].getMeasuredWidth()) - gg8VarArr[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                gg8 gg8Var = gg8VarArr[0];
                gg8VarArr[0] = gg8VarArr[1];
                gg8VarArr[1] = gg8Var;
                gg8Var.setVisibility(8);
            }
        }
    }

    @Override // d2a
    public final void c(int i, boolean z) {
        hg8 hg8Var = (hg8) this.b;
        gg8[] gg8VarArr = hg8Var.n;
        if (gg8VarArr[0].e == i) {
            return;
        }
        hg8Var.e = i == hg8Var.h.getFirstTabId();
        gg8 gg8Var = gg8VarArr[1];
        gg8Var.e = i;
        gg8Var.setVisibility(0);
        hg8Var.o0(true);
        hg8Var.w = z;
        t7 t7Var = hg8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(fg6.M0(2131745434, null));
        } else {
            t7Var.setSearchFieldHint(fg6.M0(2131745437, null));
        }
    }

    @Override // gv3
    public final char charAt(int i) {
        int[] iArr = (int[]) this.b;
        if (i < 0 || i >= iArr.length) {
            du3.g(String.valueOf(i));
            return (char) 0;
        }
        if (y(i)) {
            eg6.i(xg4.n(i, "value at ", " is not a character but an ECI"));
            return (char) 0;
        }
        if (i < 0 || i >= iArr.length) {
            du3.g(String.valueOf(i));
            return (char) 0;
        }
        int i2 = iArr[i];
        if (i2 == 1000) {
            return (char) 65535;
        }
        return (char) i2;
    }

    @Override // vq4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // wk2
    public final boolean d0() {
        return false;
    }

    @Override // xf8
    public final boolean e() {
        return true;
    }

    @Override // gv3
    public final int f(int i) {
        int[] iArr = (int[]) this.b;
        if (i < 0 || i >= iArr.length) {
            du3.g(String.valueOf(i));
            return 0;
        }
        if (y(i)) {
            return iArr[i] - 256;
        }
        eg6.i(xg4.n(i, "value at ", " is not an ECI but a character"));
        return 0;
    }

    @Override // xf8
    public final void g() {
        le8 le8Var = (le8) this.b;
        int size = le8Var.b.size();
        vb vbVar = le8Var.T;
        if (size != 0) {
            vbVar.invalidate();
            le8Var.b0(true);
        } else {
            vbVar.setPivotX(0.0f);
            le8Var.T.setPivotY(0.0f);
            le8Var.b0(false);
        }
    }

    @Override // s38
    public final float get() {
        zi8 zi8Var = (zi8) this.b;
        z11 currentBrush = zi8Var.w0.getCurrentBrush();
        int i = zi8Var.p1;
        return currentBrush == null ? pd8.e(i).i : pd8.e(i).f(String.valueOf(z11.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // bj4
    public final float getBlurAngle() {
        return ((et6) this.b).t;
    }

    @Override // bj4
    public final float getBlurExcludeBlurSize() {
        return ((et6) this.b).s;
    }

    @Override // bj4
    public final PointF getBlurExcludePoint() {
        return ((et6) this.b).r;
    }

    @Override // bj4
    public final float getBlurExcludeSize() {
        return ((et6) this.b).q;
    }

    @Override // bj4
    public final int getBlurType() {
        return ((et6) this.b).n;
    }

    @Override // w5a
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // bj4
    public final float getContrastValue() {
        return f10.B(((et6) this.b).d, 100.0f, 0.3f, 1.0f);
    }

    @Override // bj4
    public final float getEnhanceValue() {
        return ((et6) this.b).a / 100.0f;
    }

    @Override // bj4
    public final float getExposureValue() {
        return ((et6) this.b).c / 100.0f;
    }

    @Override // bj4
    public final float getFadeValue() {
        return ((et6) this.b).g / 100.0f;
    }

    @Override // bj4
    public final float getGrainValue() {
        return (((et6) this.b).m / 100.0f) * 0.04f;
    }

    @Override // bj4
    public final float getHighlightsValue() {
        return f10.z(((et6) this.b).j, 0.75f, 100.0f, 100.0f);
    }

    @Override // wk2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // bj4
    public final float getSaturationValue() {
        float f = ((et6) this.b).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override // bj4
    public final float getShadowsValue() {
        return f10.z(((et6) this.b).k, 0.55f, 100.0f, 100.0f);
    }

    @Override // bj4
    public final float getSharpenValue() {
        return f10.B(((et6) this.b).o, 100.0f, 0.6f, 0.11f);
    }

    @Override // bj4
    public final float getSoftenSkinValue() {
        return ((et6) this.b).b / 100.0f;
    }

    @Override // bj4
    public final int getTintHighlightsColor() {
        return ((et6) this.b).i;
    }

    @Override // bj4
    public final float getTintHighlightsIntensityValue() {
        return ((et6) this.b).i == 0 ? 0.0f : 0.5f;
    }

    @Override // bj4
    public final int getTintShadowsColor() {
        return ((et6) this.b).h;
    }

    @Override // bj4
    public final float getTintShadowsIntensityValue() {
        return ((et6) this.b).h == 0 ? 0.0f : 0.5f;
    }

    @Override // bj4
    public final float getVignetteValue() {
        return ((et6) this.b).l / 100.0f;
    }

    @Override // bj4
    public final float getWarmthValue() {
        return ((et6) this.b).e / 100.0f;
    }

    @Override // ke8
    public final void h(ArrayList arrayList) {
        ((is5) this.b).e(arrayList, false);
    }

    @Override // w5a
    public final int h0() {
        return 0;
    }

    @Override // wk2
    public final void i(View view, float f, float f2) {
        yn6 yn6Var = (yn6) this.b;
        yn6.n(view, f, f2);
        yn6Var.m(false, true, f);
        ul.f3(yn6Var.I, 450L);
        View view2 = yn6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        yn6Var.P = null;
        yn6Var.invalidate();
        yn6Var.R.a(false, true);
    }

    @Override // t9
    public final void j(Object obj) {
        s9 s9Var = (s9) obj;
        pt4 pt4Var = (pt4) this.b;
        lt4 lt4Var = (lt4) pt4Var.F.pollLast();
        if (lt4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = lt4Var.a;
        int i = lt4Var.b;
        ks4 n = pt4Var.c.n(str);
        if (n != null) {
            n.x(i, s9Var.a, s9Var.b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // xf8
    public final void k(Editable editable) {
        le8 le8Var = (le8) this.b;
        tw3 tw3Var = le8Var.P;
        le8Var.a = editable;
        tw3Var.setText(editable);
    }

    @Override // gv3
    public final int length() {
        return ((int[]) this.b).length;
    }

    @Override // w5a
    public final void n(boolean z, float f) {
        cd6 cd6Var = (cd6) this.b;
        ed6 ed6Var = cd6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != wc6.c()) {
            wc6.g = t1f.b(round, 0, 100);
            wc6.k();
            wc6.d(false);
            ed6Var.d0();
            ArrayList arrayList = ed6Var.s;
            if (arrayList.isEmpty()) {
                ed6Var.c0();
            } else if (arrayList.size() >= 2) {
                arrayList.set(1, new yc6(2, 0, 0, 0, wc6.c() <= 0 ? fg6.M0(2131748615, null) : wc6.c() >= 100 ? fg6.M0(2131748614, null) : fg6.a0(null, null, 2131748616, String.format("%d%%", Integer.valueOf(wc6.c())))));
                ed6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    cd6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // coc
    public final void onFirstFrameRendered() {
        sr6 sr6Var = (sr6) this.b;
        Surface surface = sr6Var.v1;
        if (surface != null) {
            sr6Var.c1.t(surface);
            sr6Var.y1 = true;
        }
    }

    @Override // oh9
    public final void p() {
        vb vbVar = ((oib) this.b).p0;
        if (vbVar != null) {
            vbVar.invalidate();
        }
    }

    @Override // xf8
    public final void q(int i, boolean z, boolean z2) {
        le8 le8Var = (le8) this.b;
        le8Var.removeSelfFromStack();
        if (z) {
            return;
        }
        le8Var.a0(le8Var.b, le8Var.c, z2, i);
    }

    @Override // wk2
    public final void r(View view, float f, float f2) {
        yn6 yn6Var = (yn6) this.b;
        yn6.n(view, f, f2);
        yn6Var.m(false, true, f);
        ul.f3(yn6Var.I, 450L);
        yn6Var.P = null;
        yn6Var.invalidate();
        yn6Var.R.a(false, true);
    }

    @Override // gv3
    public final CharSequence subSequence(int i, int i2) {
        if (i < 0 || i > i2 || i2 > ((int[]) this.b).length) {
            du3.g(String.valueOf(i));
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (i < i2) {
            if (y(i)) {
                eg6.i(xg4.n(i, "value at ", " is not a character but an ECI"));
                return null;
            }
            sb.append(charAt(i));
            i++;
        }
        return sb;
    }

    @Override // oh9
    public final void t() {
        oib oibVar = (oib) this.b;
        if (oibVar.C0) {
            oibVar.C0 = false;
        } else {
            oibVar.K0.b(1);
            oibVar.s((z11) z11.a.get(0));
        }
    }

    public final String toString() {
        switch (this.a) {
            case 24:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < ((int[]) this.b).length; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (y(i)) {
                        sb.append("ECI(");
                        sb.append(f(i));
                        sb.append(')');
                    } else if (charAt(i) < 128) {
                        sb.append('\'');
                        sb.append(charAt(i));
                        sb.append('\'');
                    } else {
                        sb.append((int) charAt(i));
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // bj4
    public final ByteBuffer u() {
        et6 et6Var = (et6) this.b;
        et6Var.p.c();
        return (ByteBuffer) et6Var.p.f;
    }

    @Override // oh9
    public final boolean v() {
        oib oibVar = (oib) this.b;
        boolean z = oibVar.j0 == null;
        if (!z) {
            oibVar.x0(null, true);
        }
        return z;
    }

    @Override // coc
    public final void w() {
        sr6 sr6Var = (sr6) this.b;
        if (sr6Var.v1 != null) {
            sr6Var.Y0(0, 1);
        }
    }

    @Override // gv3
    public final boolean y(int i) {
        if (i >= 0) {
            int[] iArr = (int[]) this.b;
            if (i < iArr.length) {
                int i2 = iArr[i];
                return i2 > 255 && i2 <= 999;
            }
        }
        du3.g(String.valueOf(i));
        return false;
    }

    @Override // vq4
    public final Cursor z(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e) {
            Log.w("FontsProvider", "Unable to query the content provider", e);
            return null;
        }
    }

    @Override // wk2
    public final void z1(View view, float f, float f2) {
        yn6 yn6Var = (yn6) this.b;
        yn6.n(view, f, f2);
        yn6Var.m(false, false, f);
        yn6Var.invalidate();
    }

    @Override // d2a
    public final void d() {
    }

    @Override // oh9
    public final void m() {
    }

    @Override // xf8
    public final void o() {
    }

    @Override // wk2
    public final void o0() {
    }

    @Override // gla
    public final void s() {
    }

    @Override // wk2
    public final void w0() {
    }

    @Override // w5a
    public final void x() {
    }

    @Override // coc
    public final void b(foc focVar) {
    }

    @Override // wk2
    public final void I(float f, float f2) {
    }

    @Override // wk2
    public final void l(float f, float f2) {
    }

    @Override // u39
    public final Object get() {
        switch (this.a) {
            case 4:
                return new d74((v39) ((u9) this.b).a);
            default:
                return this.b;
        }
    }

    public ad3(byte b) {
        this.a = b;
        switch (b) {
            case 12:
                break;
            default:
                this.b = new ArrayList();
                break;
        }
    }

    public /* synthetic */ ad3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ad3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 10;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public ad3(EditText editText) {
        this.a = (byte) 3;
        this.b = new e27(editText, (byte) 23);
    }

    public ad3(Context context, Uri uri) {
        this.a = (byte) 8;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }
}
