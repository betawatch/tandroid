// default package

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import j$.util.DesugarCollections;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class en4 implements v79, u9, sq5, jpa, di8, n78, p9a, ml2, ytc, aw3, x03, ll9, pj8, v5a, l18, atc, no8, ku5 {
    public final /* synthetic */ byte a;
    public Object b;

    public en4(String str, Charset charset) {
        int i;
        this.a = (byte) 16;
        zv3 zv3Var = new zv3(str, charset);
        CharsetEncoder[] charsetEncoderArr = zv3Var.a;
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
        zn7[][] zn7VarArr = (zn7[][]) Array.newInstance((Class<?>) zn7.class, length + 1, charsetEncoderArr.length);
        y(str, zv3Var, zn7VarArr, 0, null);
        for (int i4 = 1; i4 <= length; i4++) {
            for (int i5 = 0; i5 < charsetEncoderArr.length; i5++) {
                zn7 zn7Var = zn7VarArr[i4][i5];
                if (zn7Var != null && i4 < length) {
                    y(str, zv3Var, zn7VarArr, i4, zn7Var);
                }
            }
            for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                zn7VarArr[i4 - 1][i6] = null;
            }
        }
        int i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            zn7 zn7Var2 = zn7VarArr[length][i8];
            if (zn7Var2 != null && (i = zn7Var2.d) < i7) {
                i3 = i8;
                i7 = i;
            }
        }
        if (i3 < 0) {
            cub.b(ho4.x("Failed to encode \"", str, "\""));
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        zn7 zn7Var3 = zn7VarArr[length][i3];
        while (zn7Var3 != null) {
            zn7 zn7Var4 = zn7Var3.c;
            int i9 = zn7Var3.b;
            char c = zn7Var3.a;
            if (c == 1000) {
                arrayList.add(0, 1000);
            } else {
                byte[] bytes = String.valueOf(c).getBytes(charsetEncoderArr[i9].charset());
                for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                    arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                }
            }
            if ((zn7Var4 == null ? 0 : zn7Var4.b) != i9) {
                arrayList.add(0, Integer.valueOf(sl1.a(charsetEncoderArr[i9].charset()).a[0] + 256));
            }
            zn7Var3 = zn7Var4;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        while (i2 < size) {
            iArr2[i2] = ((Integer) arrayList.get(i2)).intValue();
            i2++;
        }
        this.b = iArr2;
    }

    public static void y(String str, zv3 zv3Var, zn7[][] zn7VarArr, int i, zn7 zn7Var) {
        char charAt = str.charAt(i);
        CharsetEncoder[] charsetEncoderArr = zv3Var.a;
        int length = charsetEncoderArr.length;
        int i2 = zv3Var.b;
        if (i2 < 0 || !(charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt)))) {
            i2 = 0;
        } else {
            length = i2 + 1;
        }
        while (i2 < length) {
            if (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt))) {
                zn7 zn7Var2 = new zn7(charAt, zv3Var, i2, zn7Var);
                zn7[] zn7VarArr2 = zn7VarArr[i + 1];
                zn7 zn7Var3 = zn7VarArr2[i2];
                if (zn7Var3 == null || zn7Var3.d > zn7Var2.d) {
                    zn7VarArr2[i2] = zn7Var2;
                }
            }
            i2++;
        }
    }

    @Override // ll9
    public final void B() {
        bnb bnbVar = (bnb) this.b;
        if (bnbVar.D0) {
            bnbVar.D0 = false;
        } else {
            bnbVar.L0.b(1);
            bnbVar.s((b21) b21.a.get(0));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026b, code lost:
    
        throw p88.a("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(int i, int i2, sd3 sd3Var) {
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
        tt6 tt6Var = (tt6) this.b;
        pqc pqcVar = tt6Var.b;
        SparseArray sparseArray = tt6Var.c;
        m88 m88Var = tt6Var.m;
        m88 m88Var2 = tt6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (tt6Var.V == 2) {
                    st6 st6Var = (st6) sparseArray.get(tt6Var.b0);
                    int i12 = tt6Var.e0;
                    m88 m88Var3 = tt6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(st6Var.c)) {
                        sd3Var.m(i2, false);
                        return;
                    }
                    m88Var3.K(i2);
                    sd3Var.c(m88Var3.a, 0, i2, false);
                    if (tt6Var.f) {
                        return;
                    }
                    byte[] bArr = m88Var3.a;
                    byte[] bArr2 = bn2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        m88Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                tt6Var.h(i);
                st6 st6Var2 = tt6Var.B;
                int i14 = st6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    sd3Var.m(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                st6Var2.P = bArr3;
                sd3Var.c(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                tt6Var.h(i);
                byte[] bArr4 = new byte[i2];
                tt6Var.B.k = bArr4;
                sd3Var.c(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                sd3Var.c(bArr5, 0, i2, false);
                tt6Var.h(i);
                tt6Var.B.l = new vec(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(m88Var.a, (byte) 0);
                sd3Var.c(m88Var.a, 4 - i2, i2, false);
                m88Var.N(0);
                tt6Var.D = (int) m88Var.C();
                return;
            }
            if (i == 25506) {
                tt6Var.h(i);
                byte[] bArr6 = new byte[i2];
                tt6Var.B.m = bArr6;
                sd3Var.c(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw p88.a("Unexpected id: " + i, null);
            }
            tt6Var.h(i);
            byte[] bArr7 = new byte[i2];
            tt6Var.B.y = bArr7;
            sd3Var.c(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (tt6Var.V == 0) {
            tt6Var.b0 = (int) pqcVar.e(sd3Var, false, true, 8);
            tt6Var.c0 = pqcVar.b;
            tt6Var.X = -9223372036854775807L;
            tt6Var.V = (byte) 1;
            m88Var2.K(0);
        }
        st6 st6Var3 = (st6) sparseArray.get(tt6Var.b0);
        if (st6Var3 == null) {
            sd3Var.m(i2 - tt6Var.c0, false);
            tt6Var.V = (byte) 0;
            return;
        }
        st6Var3.d0.getClass();
        if (tt6Var.V == 1) {
            tt6Var.n(sd3Var, 3);
            int i16 = (m88Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                tt6Var.Z = 1;
                int[] iArr2 = tt6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                tt6Var.a0 = iArr2;
                iArr2[0] = (i2 - tt6Var.c0) - 3;
            } else {
                tt6Var.n(sd3Var, 4);
                int i17 = (m88Var2.a[3] & xw7.d4) + 1;
                tt6Var.Z = i17;
                int[] iArr3 = tt6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                tt6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - tt6Var.c0) - 4;
                    int i19 = tt6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = tt6Var.Z - 1;
                        iArr = tt6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            tt6Var.n(sd3Var, i9);
                            int i23 = m88Var2.a[i22] & 255;
                            int[] iArr4 = tt6Var.a0;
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
                    iArr[i8] = ((i2 - tt6Var.c0) - i22) - i21;
                } else {
                    if (i16 != 3) {
                        throw p88.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = tt6Var.Z - 1;
                        int[] iArr5 = tt6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = ((i2 - tt6Var.c0) - i26) - i25;
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        tt6Var.n(sd3Var, i28);
                        if (m88Var2.a[i26] == 0) {
                            throw p88.a("No valid varint length mask found", null);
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
                            if ((m88Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                tt6Var.n(sd3Var, i7);
                                b2 = b3;
                                j = m88Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (m88Var2.a[i28] & 255);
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
                        int[] iArr6 = tt6Var.a0;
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
            byte[] bArr8 = m88Var2.a;
            tt6Var.W = tt6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + tt6Var.T;
            tt6Var.d0 = (st6Var3.f == 1 || (i == 163 && (m88Var2.a[b] & 128) == 128)) ? 1 : i4;
            tt6Var.V = b;
            tt6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = tt6Var.Y;
                if (i32 >= tt6Var.Z) {
                    tt6Var.V = (byte) 0;
                    return;
                } else {
                    tt6Var.i(st6Var3, ((tt6Var.Y * st6Var3.g) / 1000) + tt6Var.W, tt6Var.d0, tt6Var.r(sd3Var, st6Var3, tt6Var.a0[i32], false), 0);
                    tt6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = tt6Var.Y;
                if (i33 >= tt6Var.Z) {
                    return;
                }
                int[] iArr7 = tt6Var.a0;
                iArr7[i33] = tt6Var.r(sd3Var, st6Var3, iArr7[i33], true);
                tt6Var.Y++;
            }
        }
    }

    @Override // no8
    public final TextureView D() {
        return null;
    }

    public final b75 E() {
        r66 r66Var = (r66) this.b;
        saf.j("no included points", !Double.isNaN(r66Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(r66Var.b, r66Var.d), new LatLng(r66Var.c, r66Var.e));
        b75 b75Var = new b75();
        b75Var.a = latLngBounds;
        return b75Var;
    }

    public final int F(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        iz4 iz4Var = (iz4) this.b;
        if (iArr.length == 0) {
            ze8.h();
            return 0;
        }
        int length = iArr.length;
        if (length <= 1 || iArr[0] != 0) {
            iArr2 = iArr;
        } else {
            int i4 = 1;
            while (i4 < length && iArr[i4] == 0) {
                i4++;
            }
            if (i4 == length) {
                iArr2 = new int[]{0};
            } else {
                int i5 = length - i4;
                int[] iArr4 = new int[i5];
                System.arraycopy(iArr, i4, iArr4, 0, i5);
                iArr2 = iArr4;
            }
        }
        int[] iArr5 = new int[i];
        int i6 = 0;
        boolean z = true;
        while (i6 < i) {
            int i7 = iz4Var.a[(iz4Var.g ? 1 : 0) + i6];
            if (i7 == 0) {
                i3 = iArr2[iArr2.length - 1];
            } else {
                if (i7 == 1) {
                    i2 = 0;
                    for (int i8 : iArr2) {
                        iz4 iz4Var2 = iz4.h;
                        i2 ^= i8;
                    }
                } else {
                    i2 = iArr2[0];
                    int length2 = iArr2.length;
                    for (int i9 = 1; i9 < length2; i9++) {
                        i2 = iz4Var.c(i7, i2) ^ iArr2[i9];
                    }
                }
                i3 = i2;
            }
            iArr5[(i - 1) - i6] = i3;
            if (i3 != 0) {
                z = false;
            }
            i6++;
            z = z;
        }
        if (z) {
            return 0;
        }
        jz4 jz4Var = new jz4(iz4Var, iArr5);
        jz4 a = iz4Var.a(i, 1);
        jz4 jz4Var2 = iz4Var.c;
        if (a.d() >= jz4Var.d()) {
            a = jz4Var;
            jz4Var = a;
        }
        jz4 jz4Var3 = iz4Var.d;
        jz4 jz4Var4 = a;
        jz4 jz4Var5 = jz4Var;
        jz4 jz4Var6 = jz4Var4;
        jz4 jz4Var7 = jz4Var2;
        while ((jz4Var6.d() << 1) >= i) {
            if (jz4Var6.e()) {
                throw new ij9("r_{i-1} was zero");
            }
            int b = iz4Var.b(jz4Var6.c(jz4Var6.d()));
            jz4 jz4Var8 = jz4Var2;
            while (jz4Var5.d() >= jz4Var6.d() && !jz4Var5.e()) {
                int d = jz4Var5.d() - jz4Var6.d();
                int c = iz4Var.c(jz4Var5.c(jz4Var5.d()), b);
                jz4Var8 = jz4Var8.a(iz4Var.a(d, c));
                jz4Var5 = jz4Var5.a(jz4Var6.h(d, c));
            }
            jz4 a2 = jz4Var8.g(jz4Var3).a(jz4Var7);
            if (jz4Var5.d() >= jz4Var6.d()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + jz4Var5 + ", rLast: " + jz4Var6);
            }
            jz4 jz4Var9 = jz4Var5;
            jz4Var5 = jz4Var6;
            jz4Var6 = jz4Var9;
            jz4Var7 = jz4Var3;
            jz4Var3 = a2;
        }
        int c2 = jz4Var3.c(0);
        if (c2 == 0) {
            throw new ij9("sigmaTilde(0) was zero");
        }
        int b2 = iz4Var.b(c2);
        jz4[] jz4VarArr = {jz4Var3.f(b2), jz4Var6.f(b2)};
        jz4 jz4Var10 = jz4VarArr[0];
        jz4 jz4Var11 = jz4VarArr[1];
        int d2 = jz4Var10.d();
        if (d2 == 1) {
            iArr3 = new int[]{jz4Var10.c(1)};
        } else {
            int[] iArr6 = new int[d2];
            int i10 = 0;
            for (int i11 = 1; i11 < iz4Var.e && i10 < d2; i11++) {
                if (jz4Var10.b(i11) == 0) {
                    iArr6[i10] = iz4Var.b(i11);
                    i10++;
                }
            }
            if (i10 != d2) {
                throw new ij9("Error locator degree does not match number of roots");
            }
            iArr3 = iArr6;
        }
        int length3 = iArr3.length;
        int[] iArr7 = new int[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            int b3 = iz4Var.b(iArr3[i12]);
            int i13 = 1;
            for (int i14 = 0; i14 < length3; i14++) {
                if (i12 != i14) {
                    int c3 = iz4Var.c(iArr3[i14], b3);
                    i13 = iz4Var.c(i13, (c3 & 1) == 0 ? c3 | 1 : c3 & (-2));
                }
            }
            int c4 = iz4Var.c(jz4Var11.b(b3), iz4Var.b(i13));
            iArr7[i12] = c4;
            if (iz4Var.g) {
                iArr7[i12] = iz4Var.c(c4, b3);
            }
        }
        for (int i15 = 0; i15 < iArr3.length; i15++) {
            int length4 = iArr.length - 1;
            int i16 = iArr3[i15];
            if (i16 == 0) {
                ze8.h();
                return 0;
            }
            int i17 = length4 - iz4Var.b[i16];
            if (i17 < 0) {
                throw new ij9("Bad error location");
            }
            iArr[i17] = iArr[i17] ^ iArr7[i15];
        }
        return iArr3.length;
    }

    public final void H(ka kaVar) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        byte b = kaVar.a;
        if (b == 1) {
            recyclerView.y.U(recyclerView, kaVar.b, kaVar.d);
            return;
        }
        if (b == 2) {
            recyclerView.y.X(recyclerView, kaVar.b, kaVar.d);
        } else if (b == 4) {
            recyclerView.y.Z(recyclerView, kaVar.b, kaVar.d, kaVar.c);
        } else {
            if (b != 8) {
                return;
            }
            recyclerView.y.W(recyclerView, kaVar.b, kaVar.d);
        }
    }

    @Override // v5a
    public final boolean H0(int i, View view) {
        return false;
    }

    public final xv6 I(sx4 sx4Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        ly4 ly4Var = (ly4) sparseArray.get(sx4Var.a);
        if (ly4Var == null) {
            int i = sx4Var.b;
            int i2 = sx4Var.a;
            long j = sx4Var.d;
            String str = sx4Var.e;
            ly4Var = new ly4(sx4Var, new xv6(i, i2, sx4Var.f, sx4Var.g, sx4Var.h, sx4Var.i, j, sx4Var.j, str, sx4Var.c));
            sparseArray.put(i2, ly4Var);
        }
        return ly4Var.b;
    }

    public final en4 J(xq5 xq5Var) {
        r66 r66Var = (r66) this.b;
        LatLng latLng = new LatLng(xq5Var.a, xq5Var.b);
        r66Var.getClass();
        double d = r66Var.b;
        double d2 = latLng.a;
        r66Var.b = Math.min(d, d2);
        r66Var.c = Math.max(r66Var.c, d2);
        boolean isNaN = Double.isNaN(r66Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            r66Var.d = d3;
            r66Var.e = d3;
            return this;
        }
        double d4 = r66Var.d;
        double d5 = r66Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                r66Var.d = d3;
                return this;
            }
            r66Var.e = d3;
        }
        return this;
    }

    public final void K(int i, long j) {
        tt6 tt6Var = (tt6) this.b;
        if (i == 136) {
            tt6Var.h(i);
            tt6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            tt6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            tt6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            tt6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (tt6Var.C) {
                return;
            }
            tt6Var.g(i);
            if (tt6Var.K == -1) {
                tt6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (tt6Var.C) {
                return;
            }
            tt6Var.g(i);
            if (tt6Var.J == -1) {
                tt6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw p88.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw p88.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            tt6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            tt6Var.h(i);
            tt6Var.B.e = j;
            return;
        }
        switch (i) {
            case xw7.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    tt6Var.h(i);
                    tt6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    tt6Var.h(i);
                    tt6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    tt6Var.h(i);
                    tt6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    tt6Var.h(i);
                    tt6Var.B.f = -1;
                    return;
                } else {
                    tt6Var.h(i);
                    tt6Var.B.f = 5;
                    return;
                }
            case xw7.h2 /* 152 */:
                tt6Var.k(i).d = j == 1;
                return;
            case xw7.k2 /* 155 */:
                tt6Var.X = tt6Var.p(j);
                return;
            case xw7.o2 /* 159 */:
                tt6Var.h(i);
                tt6Var.B.Q = (int) j;
                return;
            case xw7.F2 /* 176 */:
                tt6Var.h(i);
                tt6Var.B.o = (int) j;
                return;
            case xw7.I2 /* 179 */:
                if (tt6Var.C) {
                    return;
                }
                tt6Var.g(i);
                tt6Var.H = tt6Var.p(j);
                return;
            case xw7.P2 /* 186 */:
                tt6Var.h(i);
                tt6Var.B.p = (int) j;
                return;
            case 215:
                tt6Var.h(i);
                tt6Var.B.d = (int) j;
                return;
            case xw7.H3 /* 231 */:
                tt6Var.T = tt6Var.p(j);
                return;
            case xw7.N3 /* 238 */:
                tt6Var.e0 = (int) j;
                return;
            case xw7.V3 /* 247 */:
                if (tt6Var.C) {
                    return;
                }
                tt6Var.g(i);
                tt6Var.I = (int) j;
                return;
            case xw7.Z3 /* 251 */:
                tt6Var.f0 = true;
                return;
            case 16871:
                tt6Var.h(i);
                tt6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw p88.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw p88.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw p88.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw p88.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw p88.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                tt6Var.E = j + tt6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                tt6Var.h(i);
                if (i3 == 0) {
                    tt6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    tt6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    tt6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        tt6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                tt6Var.h(i);
                tt6Var.B.r = (int) j;
                return;
            case 21682:
                tt6Var.h(i);
                tt6Var.B.t = (int) j;
                return;
            case 21690:
                tt6Var.h(i);
                tt6Var.B.s = (int) j;
                return;
            case 21930:
                tt6Var.h(i);
                tt6Var.B.a0 = j == 1;
                return;
            case 21938:
                tt6Var.h(i);
                tt6Var.B.q = (int) j;
                return;
            case 21998:
                tt6Var.h(i);
                tt6Var.B.h = (int) j;
                return;
            case 22186:
                tt6Var.h(i);
                tt6Var.B.U = j;
                return;
            case 22203:
                tt6Var.h(i);
                tt6Var.B.V = j;
                return;
            case 25188:
                tt6Var.h(i);
                tt6Var.B.R = (int) j;
                return;
            case 30114:
                tt6Var.g0 = j;
                return;
            case 30321:
                tt6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    tt6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    tt6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    tt6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        tt6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                tt6Var.h(i);
                tt6Var.B.g = (int) j;
                return;
            case 2807729:
                tt6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        tt6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            tt6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                tt6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        tt6Var.h(i);
                        int g = lo2.g((int) j);
                        if (g != -1) {
                            tt6Var.B.B = g;
                            return;
                        }
                        return;
                    case 21947:
                        tt6Var.h(i);
                        int f = lo2.f((int) j);
                        if (f != -1) {
                            tt6Var.B.A = f;
                            return;
                        }
                        return;
                    case 21948:
                        tt6Var.h(i);
                        tt6Var.B.D = (int) j;
                        return;
                    case 21949:
                        tt6Var.h(i);
                        tt6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    public final sx4 L(xv6 xv6Var) {
        ly4 ly4Var = (ly4) ((SparseArray) this.b).get(xv6Var.C);
        if (ly4Var == null || ly4Var.b != xv6Var) {
            return null;
        }
        return ly4Var.a;
    }

    @Override // ll9
    public final boolean N() {
        bnb bnbVar = (bnb) this.b;
        boolean z = bnbVar.k0 == null;
        if (!z) {
            bnbVar.x0(null, true);
        }
        return z;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        ws8 ws8Var = (ws8) this.b;
        hx5 g = bhdVar.a.g(519);
        ws8Var.r = g;
        ws8Var.d.setPadding(g.a, g.b, g.c, g.d);
        ws8Var.c.requestLayout();
        return bhd.b;
    }

    public final void O(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int V = recyclerView.e.V();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < V; i6++) {
            View U = recyclerView.e.U(i6);
            cj9 X = RecyclerView.X(U);
            if (X != null && !X.r() && (i4 = X.c) >= i && i4 < i5) {
                X.a(2);
                if (obj == null) {
                    X.a(1024);
                } else if ((X.l & 1024) == 0) {
                    if (X.m == null) {
                        ArrayList arrayList = new ArrayList();
                        X.m = arrayList;
                        X.n = DesugarCollections.unmodifiableList(arrayList);
                    }
                    X.m.add(obj);
                }
                ((oi9) U.getLayoutParams()).c = true;
            }
        }
        yj2 yj2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) yj2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            cj9 cj9Var = (cj9) arrayList2.get(size);
            if (cj9Var != null && (i3 = cj9Var.c) >= i && i3 < i5) {
                cj9Var.a(2);
                yj2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    @Override // ml2
    public final void O1(View view, float f, float f2) {
        tq6 tq6Var = (tq6) this.b;
        tq6.n(view, f, f2);
        tq6Var.m(false, false, f);
        tq6Var.invalidate();
    }

    public final void P(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int V = recyclerView.e.V();
        for (int i3 = 0; i3 < V; i3++) {
            cj9 X = RecyclerView.X(recyclerView.e.U(i3));
            if (X != null && !X.r() && X.c >= i) {
                X.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            cj9 cj9Var = (cj9) arrayList.get(i4);
            if (cj9Var != null && cj9Var.c >= i) {
                cj9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override // no8
    public final void R(fc7 fc7Var) {
        p39 p39Var = ((ProfileActivity) this.b).n0;
        if (p39Var == null || !p39Var.a) {
            return;
        }
        p39Var.L.f(true, 0.0f);
        p39Var.invalidate();
    }

    public final void S(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int V = recyclerView.e.V();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < V; i11++) {
            cj9 X = RecyclerView.X(recyclerView.e.U(i11));
            if (X != null && (i9 = X.c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    X.n(i2 - i, false);
                } else {
                    X.n(i5, false);
                }
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            cj9 cj9Var = (cj9) arrayList.get(i12);
            if (cj9Var != null && (i8 = cj9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    cj9Var.n(i2 - i, false);
                } else {
                    cj9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    public final void T(po6 po6Var) {
        bp6 bp6Var = (bp6) this.b;
        boolean z = true;
        bp6Var.O = true;
        cp6 cp6Var = bp6Var.j0;
        cp6Var.K = false;
        cp6Var.K1(0, false);
        if (bm.P1()) {
            boolean z2 = cp6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = cp6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || cp6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || cp6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            zo6 zo6Var = bp6Var.a;
            if (zo6Var != null && "888".equals(zo6Var.getText())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (cp6Var.w) {
                cp6Var.r.clear();
                if (!z2) {
                    cp6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    cp6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    cp6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    cp6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!cp6Var.r.isEmpty()) {
                    SharedPreferences e1 = pk7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !cp6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !cp6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            cp6Var.getParentActivity().requestPermissions((String[]) cp6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cp6Var.getParentActivity());
                    alertDialog$Builder.j(wi6.M0(2131751727, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    de deVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        deVar.U = wi6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        deVar.U = wi6.M0(2131754260, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        deVar.U = wi6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = p0c.F5;
                    alertDialog$Builder.l(i2, 46, p0c.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    cp6Var.h = cp6Var.showDialog(deVar);
                    bp6Var.O = true;
                    return;
                }
            }
            z = true;
        }
        ap6 ap6Var = new ap6((byte) 0, this, po6Var);
        int i4 = po6.G;
        po6Var.h.b.a(z, z);
        bm.h3(ap6Var, 400L);
    }

    public final void U(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.R0) {
            return;
        }
        pVar.O0(true, false);
        pVar.K0(false);
        if ((exc instanceof f1) || (exc instanceof g1)) {
            dk.t0(wi6.M0(2131746997, null), pVar);
        } else {
            dk.t0(exc.getMessage(), pVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V(int i) {
        TLRPC.TL_exportedNoPaidMessagesToken c;
        wa9 wa9Var = ((sa9) this.b).e;
        if (wa9Var == null || wa9Var.d == i) {
            return;
        }
        byte b = i;
        b = i;
        if (wa9Var.c.d && i == 2) {
            b = 1;
        }
        wa9Var.d = b;
        wa9Var.f().edit().putBoolean("qrNoPaidPermanent", wa9Var.d == 2).apply();
        byte b2 = wa9Var.d;
        if (b2 == 0) {
            if (wa9Var.n != 0) {
                ConnectionsManager.getInstance(wa9Var.a).cancelRequest(wa9Var.n, true);
                wa9Var.n = 0;
                return;
            }
            return;
        }
        if (b2 == 2 && (c = wa9Var.c()) != null) {
            wa9Var.f = c;
            wa9Var.b.setFreeLink(wa9Var.d(c));
        }
        wa9Var.n(false, wa9Var.d == 1);
    }

    public final void W(long j, int i, long j2) {
        tt6 tt6Var = (tt6) this.b;
        tt6Var.q0.getClass();
        if (i == 128) {
            tt6Var.k(i).h = null;
            tt6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            tt6Var.f0 = false;
            tt6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            st6 st6Var = new st6();
            st6Var.o = -1;
            st6Var.p = -1;
            st6Var.q = -1;
            st6Var.r = -1;
            st6Var.s = -1;
            st6Var.t = 0;
            st6Var.u = -1;
            st6Var.v = 0.0f;
            st6Var.w = 0.0f;
            st6Var.x = 0.0f;
            st6Var.y = null;
            st6Var.z = -1;
            st6Var.A = -1;
            st6Var.B = -1;
            st6Var.C = -1;
            st6Var.D = 1000;
            st6Var.E = xw7.d3;
            st6Var.F = -1.0f;
            st6Var.G = -1.0f;
            st6Var.H = -1.0f;
            st6Var.I = -1.0f;
            st6Var.J = -1.0f;
            st6Var.K = -1.0f;
            st6Var.L = -1.0f;
            st6Var.M = -1.0f;
            st6Var.N = -1.0f;
            st6Var.O = -1.0f;
            st6Var.Q = 1;
            st6Var.R = -1;
            st6Var.S = -1;
            st6Var.T = 8000;
            st6Var.U = 0L;
            st6Var.V = 0L;
            st6Var.X = false;
            st6Var.b0 = true;
            st6Var.c0 = "eng";
            tt6Var.B = st6Var;
            st6Var.a = tt6Var.y;
            return;
        }
        if (i == 187) {
            if (tt6Var.C) {
                return;
            }
            tt6Var.g(i);
            tt6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            tt6Var.D = -1;
            tt6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            tt6Var.h(i);
            tt6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = tt6Var.u;
            if (j3 != -1 && j3 != j) {
                throw p88.a("Multiple Segment elements not supported", null);
            }
            tt6Var.u = j;
            tt6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (tt6Var.C) {
                return;
            }
            tt6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (tt6Var.P == -1 || tt6Var.S) {
                tt6Var.m();
                return;
            } else {
                tt6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            pt6 pt6Var = new pt6();
            pt6Var.b = -9223372036854775807L;
            pt6Var.c = -9223372036854775807L;
            tt6Var.A = pt6Var;
            return;
        }
        if (i != 183 || tt6Var.C) {
            return;
        }
        tt6Var.g(i);
        tt6Var.I = -1;
        tt6Var.J = -1L;
        tt6Var.K = -1L;
    }

    public final void X(int i, String str) {
        tt6 tt6Var = (tt6) this.b;
        if (i == 133) {
            tt6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            tt6Var.h(i);
            tt6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                tt6Var.y = str.equals("webm");
                return;
            }
            throw p88.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            tt6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            tt6Var.h(i);
            tt6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            tt6Var.h(i);
            tt6Var.B.c0 = str;
        }
    }

    public final void Y(sy4 sy4Var, ky4 ky4Var) {
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            ly4 ly4Var = (ly4) ((SparseArray) this.b).valueAt(size);
            sx4 sx4Var = ly4Var.a;
            sx4 c = sy4Var.c(sx4Var.a, sx4Var.c);
            if (c == null) {
                c = sy4Var.c(ly4Var.a.a, !r3.c);
            }
            if (c == null) {
                if (!ky4Var.f(ly4Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c != ly4Var.a) {
                xv6 xv6Var = ly4Var.b;
                boolean z = (TextUtils.equals(xv6Var.I, c.e) && xv6Var.H == c.j && xv6Var.D == c.d) ? false : true;
                xv6Var.B = c.b;
                xv6Var.D = c.d;
                xv6Var.I = c.e;
                xv6Var.J = c.f;
                xv6Var.E = c.g;
                xv6Var.F = c.h;
                xv6Var.G = c.i;
                xv6Var.H = c.j;
                if (z) {
                    synchronized (xv6Var) {
                        xv6Var.V = false;
                        xv6Var.W = false;
                        xv6Var.m = 0L;
                        xv6Var.P = 0L;
                        xv6Var.b = c.c;
                    }
                }
                ly4Var.a = c;
            } else {
                continue;
            }
        }
    }

    @Override // n78
    public final void Y1(float f) {
        sm8 sm8Var = (sm8) this.b;
        hh8.e(sm8Var.r1).k(String.valueOf(b21.a.indexOf(sm8Var.x0.getCurrentBrush())), f);
        vsb vsbVar = sm8Var.m1;
        vsbVar.c = f;
        sm8Var.p0(vsbVar, null);
    }

    @Override // v5a
    public final void a(float f) {
        zj8 zj8Var = (zj8) this.b;
        yj8[] yj8VarArr = zj8Var.n;
        if (f != 1.0f || yj8VarArr[1].getVisibility() == 0) {
            if (zj8Var.w) {
                yj8VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                yj8VarArr[1].setTranslationX(yj8VarArr[0].getMeasuredWidth() - (f * yj8VarArr[0].getMeasuredWidth()));
            } else {
                yj8VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                yj8VarArr[1].setTranslationX((f * yj8VarArr[0].getMeasuredWidth()) - yj8VarArr[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                yj8 yj8Var = yj8VarArr[0];
                yj8VarArr[0] = yj8VarArr[1];
                yj8VarArr[1] = yj8Var;
                yj8Var.setVisibility(8);
            }
        }
    }

    @Override // v5a
    public final void c(int i, boolean z) {
        zj8 zj8Var = (zj8) this.b;
        yj8[] yj8VarArr = zj8Var.n;
        if (yj8VarArr[0].e == i) {
            return;
        }
        zj8Var.e = i == zj8Var.h.getFirstTabId();
        yj8 yj8Var = yj8VarArr[1];
        yj8Var.e = i;
        yj8Var.setVisibility(0);
        zj8Var.p0(true);
        zj8Var.w = z;
        t7 t7Var = zj8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(wi6.M0(2131745351, null));
        } else {
            t7Var.setSearchFieldHint(wi6.M0(2131745354, null));
        }
    }

    @Override // aw3
    public final char charAt(int i) {
        int[] iArr = (int[]) this.b;
        if (i < 0 || i >= iArr.length) {
            xu3.e(String.valueOf(i));
            return (char) 0;
        }
        if (s(i)) {
            vi6.i(ho4.n(i, "value at ", " is not a character but an ECI"));
            return (char) 0;
        }
        if (i < 0 || i >= iArr.length) {
            xu3.e(String.valueOf(i));
            return (char) 0;
        }
        int i2 = iArr[i];
        if (i2 == 1000) {
            return (char) 65535;
        }
        return (char) i2;
    }

    @Override // pj8
    public final boolean d() {
        return true;
    }

    @Override // aw3
    public final int f(int i) {
        int[] iArr = (int[]) this.b;
        if (i < 0 || i >= iArr.length) {
            xu3.e(String.valueOf(i));
            return 0;
        }
        if (s(i)) {
            return iArr[i] - 256;
        }
        vi6.i(ho4.n(i, "value at ", " is not an ECI but a character"));
        return 0;
    }

    @Override // di8
    public final void f0() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((vu5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // no8
    public final void g(fc7 fc7Var) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        profileActivity.a.P0(true);
        o09 o09Var = profileActivity.O;
        if (o09Var != null && o09Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().P0(true);
        }
        profileActivity.d1.setBackgroundColor(fp2.f(0.1f, profileActivity.d2(profileActivity.Z4.f), p0c.u0(p0c.U6, profileActivity.A0)));
    }

    @Override // n78
    public final float get() {
        sm8 sm8Var = (sm8) this.b;
        b21 currentBrush = sm8Var.x0.getCurrentBrush();
        int i = sm8Var.r1;
        return currentBrush == null ? hh8.e(i).i : hh8.e(i).f(String.valueOf(b21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // p9a
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // ml2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // pj8
    public final void h() {
        ei8 ei8Var = (ei8) this.b;
        int size = ei8Var.b.size();
        wb wbVar = ei8Var.T;
        if (size != 0) {
            wbVar.invalidate();
            ei8Var.b0(true);
        } else {
            wbVar.setPivotX(0.0f);
            ei8Var.T.setPivotY(0.0f);
            ei8Var.b0(false);
        }
    }

    @Override // ml2
    public final boolean h1(float f, float f2) {
        tq6 tq6Var = (tq6) this.b;
        View view = null;
        tq6Var.P = null;
        int childCount = tq6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = tq6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || tq6Var.Q.contains(view)) ? false : true;
    }

    @Override // u9
    public final void i(Object obj) {
        Map map = (Map) obj;
        hu4 hu4Var = (hu4) this.b;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        du4 du4Var = (du4) hu4Var.F.pollFirst();
        if (du4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = du4Var.a;
            if (hu4Var.c.v(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    @Override // di8
    public final void j(ArrayList arrayList) {
        ((vu5) this.b).e(arrayList, false);
    }

    @Override // ml2
    public final boolean j0() {
        return false;
    }

    @Override // pj8
    public final void k(Editable editable) {
        ei8 ei8Var = (ei8) this.b;
        nx3 nx3Var = ei8Var.P;
        ei8Var.a = editable;
        nx3Var.setText(editable);
    }

    @Override // ml2
    public final boolean k1(View view, float f, float f2) {
        tq6 tq6Var = (tq6) this.b;
        tq6.n(view, f, f2);
        bm.r(tq6Var.I);
        tq6Var.setSkipDrawSelector(true);
        tq6Var.m(true, false, f);
        tq6Var.invalidate();
        tq6Var.R.a(true, true);
        return true;
    }

    @Override // p9a
    public final void l(boolean z, float f) {
        tf6 tf6Var = (tf6) this.b;
        vf6 vf6Var = tf6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != nf6.c()) {
            nf6.g = u7f.b(round, 0, 100);
            nf6.k();
            nf6.d(false);
            vf6Var.d0();
            ArrayList arrayList = vf6Var.s;
            if (arrayList.isEmpty()) {
                vf6Var.c0();
            } else if (arrayList.size() >= 2) {
                arrayList.set(1, new pf6(2, 0, 0, 0, nf6.c() <= 0 ? wi6.M0(2131748540, null) : nf6.c() >= 100 ? wi6.M0(2131748539, null) : wi6.a0(null, null, 2131748541, String.format("%d%%", Integer.valueOf(nf6.c())))));
                vf6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    tf6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // aw3
    public final int length() {
        return ((int[]) this.b).length;
    }

    @Override // p9a
    public final int m0() {
        return 0;
    }

    @Override // ml2
    public final void n(View view, float f, float f2) {
        tq6 tq6Var = (tq6) this.b;
        tq6.n(view, f, f2);
        tq6Var.m(false, true, f);
        bm.h3(tq6Var.I, 450L);
        View view2 = tq6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        tq6Var.P = null;
        tq6Var.invalidate();
        tq6Var.R.a(false, true);
    }

    @Override // ku5
    public final void o(ImageReceiver imageReceiver) {
        u39 u39Var = ((x39) this.b).h.H0;
        if (u39Var != null) {
            u39Var.d();
        }
    }

    @Override // ml2
    public final boolean o2() {
        return true;
    }

    @Override // ytc
    public final void onFirstFrameRendered() {
        xu6 xu6Var = (xu6) this.b;
        Surface surface = xu6Var.v1;
        if (surface != null) {
            xu6Var.c1.x(surface);
            xu6Var.y1 = true;
        }
    }

    @Override // atc
    public final void onStateChanged(boolean z, int i) {
        cx8 cx8Var = (cx8) this.b;
        ctc ctcVar = cx8Var.y;
        if (ctcVar == null) {
            return;
        }
        boolean c0 = ctcVar.c0();
        bx8 bx8Var = cx8Var.N;
        if (c0) {
            bm.g3(bx8Var);
        } else {
            bm.r(bx8Var);
        }
    }

    @Override // atc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // atc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        k0a k0aVar = ((cx8) this.b).x;
        if (k0aVar != null) {
            float f2 = i / i2;
            if (Math.abs(k0aVar.A0 - f2) >= 1.0E-4f) {
                k0aVar.A0 = f2;
                k0aVar.requestLayout();
            }
        }
    }

    @Override // ll9
    public final void p0() {
        bnb bnbVar = (bnb) this.b;
        bnbVar.e0.a.l();
        bnbVar.E0.setViewHidden(false);
    }

    @Override // pj8
    public final void q(int i, boolean z, boolean z2) {
        ei8 ei8Var = (ei8) this.b;
        ei8Var.removeSelfFromStack();
        if (z) {
            return;
        }
        ei8Var.a0(ei8Var.b, ei8Var.c, z2, i);
    }

    @Override // ytc
    public final void r() {
        xu6 xu6Var = (xu6) this.b;
        if (xu6Var.v1 != null) {
            xu6Var.Y0(0, 1);
        }
    }

    @Override // aw3
    public final boolean s(int i) {
        if (i >= 0) {
            int[] iArr = (int[]) this.b;
            if (i < iArr.length) {
                int i2 = iArr[i];
                return i2 > 255 && i2 <= 999;
            }
        }
        xu3.e(String.valueOf(i));
        return false;
    }

    @Override // aw3
    public final CharSequence subSequence(int i, int i2) {
        if (i < 0 || i > i2 || i2 > ((int[]) this.b).length) {
            xu3.e(String.valueOf(i));
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (i < i2) {
            if (s(i)) {
                vi6.i(ho4.n(i, "value at ", " is not a character but an ECI"));
                return null;
            }
            sb.append(charAt(i));
            i++;
        }
        return sb;
    }

    @Override // x03
    public final void t(u03 u03Var) {
        jt7 jt7Var = (jt7) this.b;
        jt7Var.t1 = true;
        String str = u03Var.c;
        jt7Var.D1.setText(str);
        jt7Var.C0(str, u03Var);
        jt7Var.t1 = false;
        bm.h3(new hb7(this, (byte) 12), 300L);
        jt7Var.F1.requestFocus();
        it7 it7Var = jt7Var.F1;
        it7Var.setSelection(it7Var.length());
    }

    public final String toString() {
        switch (this.a) {
            case 16:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < ((int[]) this.b).length; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (s(i)) {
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

    @Override // ml2
    public final void u(View view, float f, float f2) {
        tq6 tq6Var = (tq6) this.b;
        tq6.n(view, f, f2);
        tq6Var.m(false, true, f);
        bm.h3(tq6Var.I, 450L);
        tq6Var.P = null;
        tq6Var.invalidate();
        tq6Var.R.a(false, true);
    }

    @Override // ytc
    public final void v() {
        s94 s94Var = ((xu6) this.b).Y;
        if (s94Var != null) {
            s94Var.a();
        }
    }

    @Override // ll9
    public final void v0() {
        bnb bnbVar = (bnb) this.b;
        if (bnbVar.k0 != null) {
            bnbVar.x0(null, true);
        }
        bnbVar.E0.setViewHidden(true);
    }

    @Override // jpa
    public final boolean y0() {
        if (!bm.G3()) {
            return true;
        }
        ((jg5) this.b).Y0().k(0L, 33, null, null, null, null);
        return true;
    }

    @Override // ll9
    public final void z() {
        wb wbVar = ((bnb) this.b).q0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override // atc
    public final void onRenderedFirstFrame() {
    }

    @Override // p9a
    public final void A() {
    }

    @Override // ml2
    public final void C0() {
    }

    @Override // jpa
    public final void Q() {
    }

    @Override // v5a
    public final void e() {
    }

    @Override // pj8
    public final void m() {
    }

    @Override // ml2
    public final void u0() {
    }

    @Override // ll9
    public final void x() {
    }

    @Override // ytc
    public final void b(buc bucVar) {
    }

    @Override // atc
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override // atc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // atc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // atc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // ku5
    public final void G(int i, Drawable drawable) {
    }

    @Override // ml2
    public final void M(float f, float f2) {
    }

    @Override // atc
    public final void onError(ctc ctcVar, Exception exc) {
    }

    @Override // ml2
    public final void p(float f, float f2) {
    }

    @Override // w79
    public final Object get() {
        dm4 dm4Var = (dm4) ((kx5) this.b).a;
        dm4Var.getClass();
        zka zkaVar = zka.a;
        return zka.a(dm4Var);
    }

    @Override // ku5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    public /* synthetic */ en4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public en4(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                break;
            default:
                this.b = new SparseArray();
                break;
        }
    }

    public /* synthetic */ en4(wh8 wh8Var) {
        this.a = (byte) 27;
        this.b = (jyd) wh8Var.b;
    }
}
