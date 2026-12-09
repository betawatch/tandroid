// default package

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class tm4 implements e59, t9, ip5, cma, pf8, a58, q6a, al2, woc, kv3, q03, ri9, ch8, y2a, gz7, boc, vkb, mpc {
    public static tm4 c;
    public static tm4 d;
    public final /* synthetic */ byte a;
    public Object b;

    public tm4(String str, Charset charset) {
        int i;
        this.a = (byte) 17;
        jv3 jv3Var = new jv3(str, charset);
        CharsetEncoder[] charsetEncoderArr = jv3Var.a;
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
        hm7[][] hm7VarArr = (hm7[][]) Array.newInstance((Class<?>) hm7.class, length + 1, charsetEncoderArr.length);
        J(str, jv3Var, hm7VarArr, 0, null);
        for (int i4 = 1; i4 <= length; i4++) {
            for (int i5 = 0; i5 < charsetEncoderArr.length; i5++) {
                hm7 hm7Var = hm7VarArr[i4][i5];
                if (hm7Var != null && i4 < length) {
                    J(str, jv3Var, hm7VarArr, i4, hm7Var);
                }
            }
            for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                hm7VarArr[i4 - 1][i6] = null;
            }
        }
        int i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            hm7 hm7Var2 = hm7VarArr[length][i8];
            if (hm7Var2 != null && (i = hm7Var2.d) < i7) {
                i3 = i8;
                i7 = i;
            }
        }
        if (i3 < 0) {
            bqb.d(bh4.y("Failed to encode \"", str, "\""));
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        hm7 hm7Var3 = hm7VarArr[length][i3];
        while (hm7Var3 != null) {
            hm7 hm7Var4 = hm7Var3.c;
            int i9 = hm7Var3.b;
            char c2 = hm7Var3.a;
            if (c2 == 1000) {
                arrayList.add(0, 1000);
            } else {
                byte[] bytes = String.valueOf(c2).getBytes(charsetEncoderArr[i9].charset());
                for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                    arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                }
            }
            if ((hm7Var4 == null ? 0 : hm7Var4.b) != i9) {
                arrayList.add(0, Integer.valueOf(vl1.a(charsetEncoderArr[i9].charset()).a[0] + 256));
            }
            hm7Var3 = hm7Var4;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        while (i2 < size) {
            iArr2[i2] = ((Integer) arrayList.get(i2)).intValue();
            i2++;
        }
        this.b = iArr2;
    }

    public static void J(String str, jv3 jv3Var, hm7[][] hm7VarArr, int i, hm7 hm7Var) {
        char charAt = str.charAt(i);
        CharsetEncoder[] charsetEncoderArr = jv3Var.a;
        int length = charsetEncoderArr.length;
        int i2 = jv3Var.b;
        if (i2 < 0 || !(charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt)))) {
            i2 = 0;
        } else {
            length = i2 + 1;
        }
        while (i2 < length) {
            if (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt))) {
                hm7 hm7Var2 = new hm7(charAt, jv3Var, i2, hm7Var);
                hm7[] hm7VarArr2 = hm7VarArr[i + 1];
                hm7 hm7Var3 = hm7VarArr2[i2];
                if (hm7Var3 == null || hm7Var3.d > hm7Var2.d) {
                    hm7VarArr2[i2] = hm7Var2;
                }
            }
            i2++;
        }
    }

    public static tm4 P(boolean z) {
        if (z) {
            tm4 tm4Var = d;
            if (tm4Var != null) {
                return tm4Var;
            }
            Point point = bm.q;
            tm4 tm4Var2 = new tm4("pip_round_", point.x, point.y);
            d = tm4Var2;
            return tm4Var2;
        }
        tm4 tm4Var3 = c;
        if (tm4Var3 != null) {
            return tm4Var3;
        }
        Point point2 = bm.q;
        tm4 tm4Var4 = new tm4("pip_floating_", point2.x, point2.y);
        c = tm4Var4;
        return tm4Var4;
    }

    @Override // kv3
    public final int A(int i) {
        int[] iArr = (int[]) this.b;
        if (i < 0 || i >= iArr.length) {
            hu3.g(String.valueOf(i));
            return 0;
        }
        if (C(i)) {
            return iArr[i] - 256;
        }
        jh6.j(bh4.n(i, "value at ", " is not an ECI but a character"));
        return 0;
    }

    @Override // mpc
    public final int B() {
        tf9 tf9Var = (tf9) this.b;
        return tf9Var.m - tf9Var.D();
    }

    @Override // kv3
    public final boolean C(int i) {
        if (i >= 0) {
            int[] iArr = (int[]) this.b;
            if (i < iArr.length) {
                int i2 = iArr[i];
                return i2 > 255 && i2 <= 999;
            }
        }
        hu3.g(String.valueOf(i));
        return false;
    }

    @Override // woc
    public final void D() {
        xs6 xs6Var = (xs6) this.b;
        if (xs6Var.v1 != null) {
            xs6Var.Y0(0, 1);
        }
    }

    @Override // woc
    public final void E() {
        f94 f94Var = ((xs6) this.b).Y;
        if (f94Var != null) {
            f94Var.a();
        }
    }

    @Override // al2
    public final void E1(View view, float f, float f2) {
        fp6 fp6Var = (fp6) this.b;
        fp6.n(view, f, f2);
        fp6Var.m(false, false, f);
        fp6Var.invalidate();
    }

    @Override // cma
    public final boolean F() {
        if (!bm.F3()) {
            return true;
        }
        ((xe5) this.b).X0().k(0L, 33, null, null, null, null);
        return true;
    }

    @Override // q03
    public final void G(n03 n03Var) {
        sr7 sr7Var = (sr7) this.b;
        sr7Var.t1 = true;
        String str = n03Var.c;
        sr7Var.D1.setText(str);
        sr7Var.B0(str, n03Var);
        sr7Var.t1 = false;
        bm.g3(new o97(this, (byte) 13), 300L);
        sr7Var.F1.requestFocus();
        rr7 rr7Var = sr7Var.F1;
        rr7Var.setSelection(rr7Var.length());
    }

    @Override // mpc
    public final View I(int i) {
        return ((tf9) this.b).q(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026c, code lost:
    
        throw c68.a("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K(int i, int i2, md3 md3Var) {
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
        sr6 sr6Var = (sr6) this.b;
        tlc tlcVar = sr6Var.b;
        SparseArray sparseArray = sr6Var.c;
        z58 z58Var = sr6Var.m;
        z58 z58Var2 = sr6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (sr6Var.V == 2) {
                    rr6 rr6Var = (rr6) sparseArray.get(sr6Var.b0);
                    int i12 = sr6Var.e0;
                    z58 z58Var3 = sr6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(rr6Var.c)) {
                        md3Var.l(i2, false);
                        return;
                    }
                    z58Var3.K(i2);
                    md3Var.c(z58Var3.a, 0, i2, false);
                    if (sr6Var.f) {
                        return;
                    }
                    byte[] bArr = z58Var3.a;
                    byte[] bArr2 = rm2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        z58Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                sr6Var.h(i);
                rr6 rr6Var2 = sr6Var.B;
                int i14 = rr6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    md3Var.l(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                rr6Var2.P = bArr3;
                md3Var.c(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                sr6Var.h(i);
                byte[] bArr4 = new byte[i2];
                sr6Var.B.k = bArr4;
                md3Var.c(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                md3Var.c(bArr5, 0, i2, false);
                sr6Var.h(i);
                sr6Var.B.l = new iac(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(z58Var.a, (byte) 0);
                md3Var.c(z58Var.a, 4 - i2, i2, false);
                z58Var.N(0);
                sr6Var.D = (int) z58Var.C();
                return;
            }
            if (i == 25506) {
                sr6Var.h(i);
                byte[] bArr6 = new byte[i2];
                sr6Var.B.m = bArr6;
                md3Var.c(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw c68.a("Unexpected id: " + i, null);
            }
            sr6Var.h(i);
            byte[] bArr7 = new byte[i2];
            sr6Var.B.y = bArr7;
            md3Var.c(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (sr6Var.V == 0) {
            sr6Var.b0 = (int) tlcVar.e(md3Var, false, true, 8);
            sr6Var.c0 = tlcVar.b;
            sr6Var.X = -9223372036854775807L;
            sr6Var.V = (byte) 1;
            z58Var2.K(0);
        }
        rr6 rr6Var3 = (rr6) sparseArray.get(sr6Var.b0);
        if (rr6Var3 == null) {
            md3Var.l(i2 - sr6Var.c0, false);
            sr6Var.V = (byte) 0;
            return;
        }
        rr6Var3.d0.getClass();
        if (sr6Var.V == 1) {
            sr6Var.n(md3Var, 3);
            int i16 = (z58Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                sr6Var.Z = 1;
                int[] iArr2 = sr6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                sr6Var.a0 = iArr2;
                iArr2[0] = (i2 - sr6Var.c0) - 3;
            } else {
                sr6Var.n(md3Var, 4);
                int i17 = (z58Var2.a[3] & dv7.d4) + 1;
                sr6Var.Z = i17;
                int[] iArr3 = sr6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                sr6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - sr6Var.c0) - 4;
                    int i19 = sr6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = sr6Var.Z - 1;
                        iArr = sr6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            sr6Var.n(md3Var, i9);
                            int i23 = z58Var2.a[i22] & 255;
                            int[] iArr4 = sr6Var.a0;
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
                    iArr[i8] = bh4.f(i2, sr6Var.c0, i22, i21);
                } else {
                    if (i16 != 3) {
                        throw c68.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = sr6Var.Z - 1;
                        int[] iArr5 = sr6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = bh4.f(i2, sr6Var.c0, i26, i25);
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        sr6Var.n(md3Var, i28);
                        if (z58Var2.a[i26] == 0) {
                            throw c68.a("No valid varint length mask found", null);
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
                            if ((z58Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                sr6Var.n(md3Var, i7);
                                b2 = b3;
                                j = z58Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (z58Var2.a[i28] & 255);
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
                        int[] iArr6 = sr6Var.a0;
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
            byte[] bArr8 = z58Var2.a;
            sr6Var.W = sr6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + sr6Var.T;
            sr6Var.d0 = (rr6Var3.f == 1 || (i == 163 && (z58Var2.a[b] & 128) == 128)) ? 1 : i4;
            sr6Var.V = b;
            sr6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = sr6Var.Y;
                if (i32 >= sr6Var.Z) {
                    sr6Var.V = (byte) 0;
                    return;
                } else {
                    sr6Var.i(rr6Var3, ((sr6Var.Y * rr6Var3.g) / 1000) + sr6Var.W, sr6Var.d0, sr6Var.r(md3Var, rr6Var3, sr6Var.a0[i32], false), 0);
                    sr6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = sr6Var.Y;
                if (i33 >= sr6Var.Z) {
                    return;
                }
                int[] iArr7 = sr6Var.a0;
                iArr7[i33] = sr6Var.r(md3Var, rr6Var3, iArr7[i33], true);
                sr6Var.Y++;
            }
        }
    }

    public final y55 L() {
        h56 h56Var = (h56) this.b;
        o5f.j("no included points", !Double.isNaN(h56Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(h56Var.b, h56Var.d), new LatLng(h56Var.c, h56Var.e));
        y55 y55Var = new y55();
        y55Var.a = latLngBounds;
        return y55Var;
    }

    @Override // mpc
    public final int M(View view) {
        return tf9.x(view) + ((ViewGroup.MarginLayoutParams) ((uf9) view.getLayoutParams())).rightMargin;
    }

    @Override // pf8
    public final void N() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((mt5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void O() {
        qi9 qi9Var = ((si9) this.b).d;
        if (qi9Var != null) {
            pi9 pi9Var = qi9Var.s;
            if (pi9Var != null) {
                qi9Var.cancelRunnable(pi9Var);
                qi9Var.s = null;
            }
            pi9 pi9Var2 = new pi9(qi9Var, (byte) 2);
            qi9Var.s = pi9Var2;
            qi9Var.postRunnable(pi9Var2, 1L);
        }
    }

    @Override // a58
    public final void Q(float f) {
        ek8 ek8Var = (ek8) this.b;
        ue8.e(ek8Var.p1).k(String.valueOf(e21.a.indexOf(ek8Var.w0.getCurrentBrush())), f);
        vob vobVar = ek8Var.k1;
        vobVar.c = f;
        ek8Var.o0(vobVar, null);
    }

    @Override // ri9
    public final void R() {
        kjb kjbVar = (kjb) this.b;
        kjbVar.d0.a.h();
        kjbVar.D0.setViewHidden(false);
    }

    public final hu6 S(xw4 xw4Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        qx4 qx4Var = (qx4) sparseArray.get(xw4Var.a);
        if (qx4Var == null) {
            int i = xw4Var.b;
            int i2 = xw4Var.a;
            long j = xw4Var.d;
            String str = xw4Var.e;
            qx4Var = new qx4(xw4Var, new hu6(i, i2, xw4Var.f, xw4Var.g, xw4Var.h, xw4Var.i, j, xw4Var.j, str, xw4Var.c));
            sparseArray.put(i2, qx4Var);
        }
        return qx4Var.b;
    }

    public final tm4 T(np5 np5Var) {
        h56 h56Var = (h56) this.b;
        LatLng latLng = new LatLng(np5Var.a, np5Var.b);
        h56Var.getClass();
        double d2 = h56Var.b;
        double d3 = latLng.a;
        h56Var.b = Math.min(d2, d3);
        h56Var.c = Math.max(h56Var.c, d3);
        boolean isNaN = Double.isNaN(h56Var.d);
        double d4 = latLng.b;
        if (isNaN) {
            h56Var.d = d4;
            h56Var.e = d4;
            return this;
        }
        double d5 = h56Var.d;
        double d6 = h56Var.e;
        if (d5 > d6 ? !(d5 <= d4 || d4 <= d6) : !(d5 <= d4 && d4 <= d6)) {
            if (((d5 - d4) + 360.0d) % 360.0d < ((d4 - d6) + 360.0d) % 360.0d) {
                h56Var.d = d4;
                return this;
            }
            h56Var.e = d4;
        }
        return this;
    }

    @Override // y2a
    public final boolean U(int i, View view) {
        return false;
    }

    @Override // al2
    public final boolean U0(float f, float f2) {
        fp6 fp6Var = (fp6) this.b;
        View view = null;
        fp6Var.P = null;
        int childCount = fp6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = fp6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || fp6Var.Q.contains(view)) ? false : true;
    }

    public final void V(int i, long j) {
        sr6 sr6Var = (sr6) this.b;
        if (i == 136) {
            sr6Var.h(i);
            sr6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            sr6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            sr6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            sr6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (sr6Var.C) {
                return;
            }
            sr6Var.g(i);
            if (sr6Var.K == -1) {
                sr6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (sr6Var.C) {
                return;
            }
            sr6Var.g(i);
            if (sr6Var.J == -1) {
                sr6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw c68.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw c68.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            sr6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            sr6Var.h(i);
            sr6Var.B.e = j;
            return;
        }
        switch (i) {
            case dv7.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    sr6Var.h(i);
                    sr6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    sr6Var.h(i);
                    sr6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    sr6Var.h(i);
                    sr6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    sr6Var.h(i);
                    sr6Var.B.f = -1;
                    return;
                } else {
                    sr6Var.h(i);
                    sr6Var.B.f = 5;
                    return;
                }
            case dv7.h2 /* 152 */:
                sr6Var.k(i).d = j == 1;
                return;
            case dv7.k2 /* 155 */:
                sr6Var.X = sr6Var.p(j);
                return;
            case dv7.o2 /* 159 */:
                sr6Var.h(i);
                sr6Var.B.Q = (int) j;
                return;
            case dv7.F2 /* 176 */:
                sr6Var.h(i);
                sr6Var.B.o = (int) j;
                return;
            case dv7.I2 /* 179 */:
                if (sr6Var.C) {
                    return;
                }
                sr6Var.g(i);
                sr6Var.H = sr6Var.p(j);
                return;
            case dv7.P2 /* 186 */:
                sr6Var.h(i);
                sr6Var.B.p = (int) j;
                return;
            case dv7.r3 /* 215 */:
                sr6Var.h(i);
                sr6Var.B.d = (int) j;
                return;
            case 231:
                sr6Var.T = sr6Var.p(j);
                return;
            case 238:
                sr6Var.e0 = (int) j;
                return;
            case dv7.V3 /* 247 */:
                if (sr6Var.C) {
                    return;
                }
                sr6Var.g(i);
                sr6Var.I = (int) j;
                return;
            case dv7.Z3 /* 251 */:
                sr6Var.f0 = true;
                return;
            case 16871:
                sr6Var.h(i);
                sr6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw c68.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw c68.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw c68.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw c68.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw c68.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                sr6Var.E = j + sr6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                sr6Var.h(i);
                if (i3 == 0) {
                    sr6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    sr6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    sr6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        sr6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                sr6Var.h(i);
                sr6Var.B.r = (int) j;
                return;
            case 21682:
                sr6Var.h(i);
                sr6Var.B.t = (int) j;
                return;
            case 21690:
                sr6Var.h(i);
                sr6Var.B.s = (int) j;
                return;
            case 21930:
                sr6Var.h(i);
                sr6Var.B.a0 = j == 1;
                return;
            case 21938:
                sr6Var.h(i);
                sr6Var.B.q = (int) j;
                return;
            case 21998:
                sr6Var.h(i);
                sr6Var.B.h = (int) j;
                return;
            case 22186:
                sr6Var.h(i);
                sr6Var.B.U = j;
                return;
            case 22203:
                sr6Var.h(i);
                sr6Var.B.V = j;
                return;
            case 25188:
                sr6Var.h(i);
                sr6Var.B.R = (int) j;
                return;
            case 30114:
                sr6Var.g0 = j;
                return;
            case 30321:
                sr6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    sr6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    sr6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    sr6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        sr6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                sr6Var.h(i);
                sr6Var.B.g = (int) j;
                return;
            case 2807729:
                sr6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        sr6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            sr6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                sr6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        sr6Var.h(i);
                        int g = bo2.g((int) j);
                        if (g != -1) {
                            sr6Var.B.B = g;
                            return;
                        }
                        return;
                    case 21947:
                        sr6Var.h(i);
                        int f = bo2.f((int) j);
                        if (f != -1) {
                            sr6Var.B.A = f;
                            return;
                        }
                        return;
                    case 21948:
                        sr6Var.h(i);
                        sr6Var.B.D = (int) j;
                        return;
                    case 21949:
                        sr6Var.h(i);
                        sr6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @Override // al2
    public final boolean V0(View view, float f, float f2) {
        fp6 fp6Var = (fp6) this.b;
        fp6.n(view, f, f2);
        bm.r(fp6Var.I);
        fp6Var.setSkipDrawSelector(true);
        fp6Var.m(true, false, f);
        fp6Var.invalidate();
        fp6Var.R.a(true, true);
        return true;
    }

    public final xw4 W(hu6 hu6Var) {
        qx4 qx4Var = (qx4) ((SparseArray) this.b).get(hu6Var.C);
        if (qx4Var == null || qx4Var.b != hu6Var) {
            return null;
        }
        return qx4Var.a;
    }

    @Override // ri9
    public final void X() {
        kjb kjbVar = (kjb) this.b;
        if (kjbVar.j0 != null) {
            kjbVar.x0(null, true);
        }
        kjbVar.D0.setViewHidden(true);
    }

    public final void Y(bn6 bn6Var) {
        mn6 mn6Var = (mn6) this.b;
        boolean z = true;
        mn6Var.O = true;
        nn6 nn6Var = mn6Var.h0;
        nn6Var.K = false;
        nn6Var.B1(0, false);
        if (bm.O1()) {
            boolean z2 = nn6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = nn6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || nn6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || nn6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            kn6 kn6Var = mn6Var.a;
            if (kn6Var != null && "888".equals(kn6Var.getText())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (nn6Var.w) {
                nn6Var.r.clear();
                if (!z2) {
                    nn6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    nn6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    nn6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    nn6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!nn6Var.r.isEmpty()) {
                    SharedPreferences e1 = xi7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !nn6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !nn6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            nn6Var.getParentActivity().requestPermissions((String[]) nn6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            mf4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nn6Var.getParentActivity());
                    alertDialog$Builder.j(kh6.M0(2131751729, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    de deVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        deVar.U = kh6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        deVar.U = kh6.M0(2131754260, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        deVar.U = kh6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = nwb.L5;
                    alertDialog$Builder.l(i2, 46, nwb.x0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    nn6Var.h = nn6Var.showDialog(deVar);
                    mn6Var.O = true;
                    return;
                }
            }
            z = true;
        }
        ln6 ln6Var = new ln6((byte) 0, this, bn6Var);
        int i4 = bn6.G;
        bn6Var.h.f(z, z);
        bm.g3(ln6Var, 400L);
    }

    public final void Z(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.R0) {
            return;
        }
        pVar.N0(true, false);
        pVar.J0(false);
        if ((exc instanceof f1) || (exc instanceof g1)) {
            dk.t0(kh6.M0(2131747070, null), pVar);
        } else {
            dk.t0(exc.getMessage(), pVar);
        }
    }

    @Override // al2
    public final boolean Z1() {
        return true;
    }

    @Override // y2a
    public final void a(float f) {
        mh8 mh8Var = (mh8) this.b;
        lh8[] lh8VarArr = mh8Var.n;
        if (f != 1.0f || lh8VarArr[1].getVisibility() == 0) {
            if (mh8Var.w) {
                lh8VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                lh8VarArr[1].setTranslationX(lh8VarArr[0].getMeasuredWidth() - (f * lh8VarArr[0].getMeasuredWidth()));
            } else {
                lh8VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                lh8VarArr[1].setTranslationX((f * lh8VarArr[0].getMeasuredWidth()) - lh8VarArr[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                lh8 lh8Var = lh8VarArr[0];
                lh8VarArr[0] = lh8VarArr[1];
                lh8VarArr[1] = lh8Var;
                lh8Var.setVisibility(8);
            }
        }
    }

    public final void a0(ig9 ig9Var, t89 t89Var, t89 t89Var2) {
        int i;
        int i2;
        boolean z;
        ig9 U;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(ig9Var);
        recyclerView.h(ig9Var);
        ig9Var.q(false);
        oua ouaVar = (oua) recyclerView.d0;
        ouaVar.getClass();
        int i4 = t89Var.b;
        int i5 = t89Var.c;
        View view = ig9Var.a;
        if (t89Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = t89Var2.b;
            i = t89Var2.c;
            i2 = i6;
        }
        if (ig9Var.j() || (i4 == i2 && i5 == i)) {
            int i7 = ig9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (U = recyclerView.U(childAt)) != null && !U.j() && (i3 = U.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            ig9Var.i = (ig9Var.h - i8) + (i8 * 1000);
            ouaVar.s(ig9Var, t89Var);
            z = true;
        } else {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = ouaVar.r(ig9Var, t89Var, i4, i5, i2, i);
        }
        if (z) {
            recyclerView.p0();
        }
    }

    public final void b0(long j, int i, long j2) {
        sr6 sr6Var = (sr6) this.b;
        sr6Var.q0.getClass();
        if (i == 128) {
            sr6Var.k(i).h = null;
            sr6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            sr6Var.f0 = false;
            sr6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            rr6 rr6Var = new rr6();
            rr6Var.o = -1;
            rr6Var.p = -1;
            rr6Var.q = -1;
            rr6Var.r = -1;
            rr6Var.s = -1;
            rr6Var.t = 0;
            rr6Var.u = -1;
            rr6Var.v = 0.0f;
            rr6Var.w = 0.0f;
            rr6Var.x = 0.0f;
            rr6Var.y = null;
            rr6Var.z = -1;
            rr6Var.A = -1;
            rr6Var.B = -1;
            rr6Var.C = -1;
            rr6Var.D = 1000;
            rr6Var.E = dv7.d3;
            rr6Var.F = -1.0f;
            rr6Var.G = -1.0f;
            rr6Var.H = -1.0f;
            rr6Var.I = -1.0f;
            rr6Var.J = -1.0f;
            rr6Var.K = -1.0f;
            rr6Var.L = -1.0f;
            rr6Var.M = -1.0f;
            rr6Var.N = -1.0f;
            rr6Var.O = -1.0f;
            rr6Var.Q = 1;
            rr6Var.R = -1;
            rr6Var.S = -1;
            rr6Var.T = 8000;
            rr6Var.U = 0L;
            rr6Var.V = 0L;
            rr6Var.X = false;
            rr6Var.b0 = true;
            rr6Var.c0 = "eng";
            sr6Var.B = rr6Var;
            rr6Var.a = sr6Var.y;
            return;
        }
        if (i == 187) {
            if (sr6Var.C) {
                return;
            }
            sr6Var.g(i);
            sr6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            sr6Var.D = -1;
            sr6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            sr6Var.h(i);
            sr6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = sr6Var.u;
            if (j3 != -1 && j3 != j) {
                throw c68.a("Multiple Segment elements not supported", null);
            }
            sr6Var.u = j;
            sr6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (sr6Var.C) {
                return;
            }
            sr6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (sr6Var.P == -1 || sr6Var.S) {
                sr6Var.m();
                return;
            } else {
                sr6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            or6 or6Var = new or6();
            or6Var.b = -9223372036854775807L;
            or6Var.c = -9223372036854775807L;
            sr6Var.A = or6Var;
            return;
        }
        if (i != 183 || sr6Var.C) {
            return;
        }
        sr6Var.g(i);
        sr6Var.I = -1;
        sr6Var.J = -1L;
        sr6Var.K = -1L;
    }

    @Override // y2a
    public final void c(int i, boolean z) {
        mh8 mh8Var = (mh8) this.b;
        lh8[] lh8VarArr = mh8Var.n;
        if (lh8VarArr[0].e == i) {
            return;
        }
        mh8Var.e = i == mh8Var.h.getFirstTabId();
        lh8 lh8Var = lh8VarArr[1];
        lh8Var.e = i;
        lh8Var.setVisibility(0);
        mh8Var.o0(true);
        mh8Var.w = z;
        t7 t7Var = mh8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(kh6.M0(2131745425, null));
        } else {
            t7Var.setSearchFieldHint(kh6.M0(2131745428, null));
        }
    }

    public final void c0(int i, String str) {
        sr6 sr6Var = (sr6) this.b;
        if (i == 133) {
            sr6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            sr6Var.h(i);
            sr6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                sr6Var.y = str.equals("webm");
                return;
            }
            throw c68.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            sr6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            sr6Var.h(i);
            sr6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            sr6Var.h(i);
            sr6Var.B.c0 = str;
        }
    }

    @Override // kv3
    public final char charAt(int i) {
        int[] iArr = (int[]) this.b;
        if (i < 0 || i >= iArr.length) {
            hu3.g(String.valueOf(i));
            return (char) 0;
        }
        if (C(i)) {
            jh6.j(bh4.n(i, "value at ", " is not a character but an ECI"));
            return (char) 0;
        }
        if (i < 0 || i >= iArr.length) {
            hu3.g(String.valueOf(i));
            return (char) 0;
        }
        int i2 = iArr[i];
        if (i2 == 1000) {
            return (char) 65535;
        }
        return (char) i2;
    }

    public final void d0(xx4 xx4Var, px4 px4Var) {
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            qx4 qx4Var = (qx4) ((SparseArray) this.b).valueAt(size);
            xw4 xw4Var = qx4Var.a;
            xw4 c2 = xx4Var.c(xw4Var.a, xw4Var.c);
            if (c2 == null) {
                c2 = xx4Var.c(qx4Var.a.a, !r3.c);
            }
            if (c2 == null) {
                if (!px4Var.d(qx4Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c2 != qx4Var.a) {
                hu6 hu6Var = qx4Var.b;
                boolean z = (TextUtils.equals(hu6Var.I, c2.e) && hu6Var.H == c2.j && hu6Var.D == c2.d) ? false : true;
                hu6Var.B = c2.b;
                hu6Var.D = c2.d;
                hu6Var.I = c2.e;
                hu6Var.J = c2.f;
                hu6Var.E = c2.g;
                hu6Var.F = c2.h;
                hu6Var.G = c2.i;
                hu6Var.H = c2.j;
                if (z) {
                    synchronized (hu6Var) {
                        hu6Var.V = false;
                        hu6Var.W = false;
                        hu6Var.m = 0L;
                        hu6Var.P = 0L;
                        hu6Var.b = c2.c;
                    }
                }
                qx4Var.a = c2;
            } else {
                continue;
            }
        }
    }

    @Override // ch8
    public final boolean e() {
        return true;
    }

    @Override // al2
    public final boolean e0() {
        return false;
    }

    @Override // mpc
    public final int f(View view) {
        return tf9.w(view) - ((ViewGroup.MarginLayoutParams) ((uf9) view.getLayoutParams())).leftMargin;
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        kq8 kq8Var = (kq8) this.b;
        yv5 g = sbdVar.a.g(519);
        kq8Var.r = g;
        kq8Var.d.setPadding(g.a, g.b, g.c, g.d);
        kq8Var.c.requestLayout();
        return sbd.b;
    }

    @Override // ch8
    public final void g() {
        qf8 qf8Var = (qf8) this.b;
        int size = qf8Var.b.size();
        wb wbVar = qf8Var.T;
        if (size != 0) {
            wbVar.invalidate();
            qf8Var.b0(true);
        } else {
            wbVar.setPivotX(0.0f);
            qf8Var.T.setPivotY(0.0f);
            qf8Var.b0(false);
        }
    }

    public final void g0(ig9 ig9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        tf9 tf9Var = recyclerView.y;
        View view = ig9Var.a;
        mj2 mj2Var = recyclerView.b;
        j37 j37Var = tf9Var.a;
        wl8 wl8Var = (wl8) j37Var.b;
        int indexOfChild = ((RecyclerView) wl8Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((xi2) j37Var.c).z(indexOfChild)) {
                j37Var.C0(view);
            }
            wl8Var.R(indexOfChild);
        }
        mj2Var.h(view);
    }

    @Override // a58
    public final float get() {
        ek8 ek8Var = (ek8) this.b;
        e21 currentBrush = ek8Var.w0.getCurrentBrush();
        int i = ek8Var.p1;
        return currentBrush == null ? ue8.e(i).i : ue8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // q6a
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // al2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // pf8
    public final void i(ArrayList arrayList) {
        ((mt5) this.b).e(arrayList, false);
    }

    @Override // q6a
    public final int i0() {
        return 0;
    }

    @Override // al2
    public final void j(View view, float f, float f2) {
        fp6 fp6Var = (fp6) this.b;
        fp6.n(view, f, f2);
        fp6Var.m(false, true, f);
        bm.g3(fp6Var.I, 450L);
        View view2 = fp6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        fp6Var.P = null;
        fp6Var.invalidate();
        fp6Var.R.a(false, true);
    }

    @Override // ch8
    public final void k(Editable editable) {
        qf8 qf8Var = (qf8) this.b;
        xw3 xw3Var = qf8Var.P;
        qf8Var.a = editable;
        xw3Var.setText(editable);
    }

    @Override // kv3
    public final int length() {
        return ((int[]) this.b).length;
    }

    @Override // q6a
    public final void n(boolean z, float f) {
        he6 he6Var = (he6) this.b;
        je6 je6Var = he6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != be6.c()) {
            be6.g = r2f.b(round, 0, 100);
            be6.k();
            be6.d(false);
            je6Var.d0();
            ArrayList arrayList = je6Var.s;
            if (arrayList.isEmpty()) {
                je6Var.c0();
            } else if (arrayList.size() >= 2) {
                arrayList.set(1, new de6(2, 0, 0, 0, be6.c() <= 0 ? kh6.M0(2131748606, null) : be6.c() >= 100 ? kh6.M0(2131748605, null) : kh6.a0(null, null, 2131748607, String.format("%d%%", Integer.valueOf(be6.c())))));
                je6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    he6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // vkb
    public final boolean o(long j, int i, int i2, int i3, wkb wkbVar) {
        ImageReceiver imageReceiver;
        t39 t39Var;
        t39 t39Var2;
        wkbVar.b = null;
        wkbVar.c = null;
        py8 py8Var = (py8) this.b;
        my8 my8Var = py8Var.h;
        ArrayList arrayList = py8Var.x;
        if (py8Var.O < 0.2f) {
            wkbVar.b = my8Var.getImageReceiver();
            wkbVar.c = null;
            wkbVar.a = my8Var;
            wkbVar.h = 0.0f;
            wkbVar.i = bm.q.y;
            wkbVar.g = (View) py8Var.getParent();
            wkbVar.d = py8Var.E;
            wkbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                imageReceiver = null;
                t39Var = null;
                t39Var2 = null;
                break;
            }
            t39 t39Var3 = (t39) arrayList.get(i4);
            if (t39Var3.e < 1.0f || t39Var3.a != i2) {
                i4++;
            } else {
                int i5 = i4 - 1;
                int i6 = i4 - 2;
                t39 d2 = ProfileStoriesView.d(i5 >= 0 ? (t39) arrayList.get(i5) : null, i6 >= 0 ? (t39) arrayList.get(i6) : null, t39Var3);
                imageReceiver = t39Var3.b;
                t39Var2 = d2;
                t39Var = t39Var3;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        wkbVar.c = imageReceiver;
        wkbVar.b = null;
        wkbVar.a = py8Var;
        wkbVar.h = 0.0f;
        wkbVar.i = bm.q.y;
        wkbVar.g = (View) py8Var.getParent();
        if (t39Var == null || t39Var2 == null) {
            wkbVar.f = null;
            return true;
        }
        wkbVar.f = new rh(this, new RectF(t39Var.m), t39Var, new RectF(t39Var2.m), t39Var2);
        return true;
    }

    @Override // woc
    public final void onFirstFrameRendered() {
        xs6 xs6Var = (xs6) this.b;
        Surface surface = xs6Var.v1;
        if (surface != null) {
            xs6Var.c1.u(surface);
            xs6Var.y1 = true;
        }
    }

    @Override // boc
    public final void onStateChanged(boolean z, int i) {
        pu8 pu8Var = (pu8) this.b;
        doc docVar = pu8Var.y;
        if (docVar == null) {
            return;
        }
        boolean c0 = docVar.c0();
        ou8 ou8Var = pu8Var.N;
        if (c0) {
            bm.f3(ou8Var);
        } else {
            bm.r(ou8Var);
        }
    }

    @Override // boc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // boc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        nx9 nx9Var = ((pu8) this.b).x;
        if (nx9Var != null) {
            float f2 = i / i2;
            if (Math.abs(nx9Var.A0 - f2) >= 1.0E-4f) {
                nx9Var.A0 = f2;
                nx9Var.requestLayout();
            }
        }
    }

    @Override // vkb
    public final void p(long j, int i, rd8 rd8Var) {
        py8 py8Var = (py8) this.b;
        int i2 = ProfileStoriesView.t0;
        py8Var.f(true, false);
        rd8Var.run();
    }

    @Override // t9
    public final void q(Object obj) {
        Map map = (Map) obj;
        ut4 ut4Var = (ut4) this.b;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        qt4 qt4Var = (qt4) ut4Var.F.pollFirst();
        if (qt4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = qt4Var.a;
            if (ut4Var.c.x(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    @Override // al2
    public final void r(View view, float f, float f2) {
        fp6 fp6Var = (fp6) this.b;
        fp6.n(view, f, f2);
        fp6Var.m(false, true, f);
        bm.g3(fp6Var.I, 450L);
        fp6Var.P = null;
        fp6Var.invalidate();
        fp6Var.R.a(false, true);
    }

    @Override // kv3
    public final CharSequence subSequence(int i, int i2) {
        if (i < 0 || i > i2 || i2 > ((int[]) this.b).length) {
            hu3.g(String.valueOf(i));
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (i < i2) {
            if (C(i)) {
                jh6.j(bh4.n(i, "value at ", " is not a character but an ECI"));
                return null;
            }
            sb.append(charAt(i));
            i++;
        }
        return sb;
    }

    @Override // ri9
    public final void t() {
        wb wbVar = ((kjb) this.b).p0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 17:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < ((int[]) this.b).length; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (C(i)) {
                        sb.append("ECI(");
                        sb.append(A(i));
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

    @Override // ri9
    public final void u() {
        kjb kjbVar = (kjb) this.b;
        if (kjbVar.C0) {
            kjbVar.C0 = false;
        } else {
            kjbVar.K0.b(1);
            kjbVar.s((e21) e21.a.get(0));
        }
    }

    @Override // mpc
    public final int x() {
        return ((tf9) this.b).C();
    }

    @Override // ri9
    public final boolean y() {
        kjb kjbVar = (kjb) this.b;
        boolean z = kjbVar.j0 == null;
        if (!z) {
            kjbVar.x0(null, true);
        }
        return z;
    }

    @Override // ch8
    public final void z(int i, boolean z, boolean z2) {
        qf8 qf8Var = (qf8) this.b;
        qf8Var.removeSelfFromStack();
        if (z) {
            return;
        }
        qf8Var.a0(qf8Var.b, qf8Var.c, z2, i);
    }

    @Override // boc
    public final void onRenderedFirstFrame() {
    }

    @Override // y2a
    public final void d() {
    }

    @Override // ri9
    public final void m() {
    }

    @Override // al2
    public final void p0() {
    }

    @Override // cma
    public final void s() {
    }

    @Override // ch8
    public final void v() {
    }

    @Override // q6a
    public final void w() {
    }

    @Override // al2
    public final void x0() {
    }

    @Override // woc
    public final void b(zoc zocVar) {
    }

    @Override // vkb
    public final void h(boolean z) {
    }

    @Override // boc
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override // boc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // boc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // boc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // al2
    public final void H(float f, float f2) {
    }

    @Override // al2
    public final void l(float f, float f2) {
    }

    @Override // boc
    public final void onError(doc docVar, Exception exc) {
    }

    @Override // f59
    public final Object get() {
        sl4 sl4Var = (sl4) ((bw5) this.b).a;
        sl4Var.getClass();
        vha vhaVar = vha.a;
        return vha.a(sl4Var);
    }

    public tm4(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                break;
            default:
                this.b = new SparseArray();
                break;
        }
    }

    public /* synthetic */ tm4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public tm4(String str, int i, int i2) {
        this.a = (byte) 1;
        this.b = a.b.getSharedPreferences(k10.h(i, i2, str, "_"), 0);
    }
}
