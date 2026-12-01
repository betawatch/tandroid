// default package

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.util.Log;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.TextView;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class tq3 implements l19, th4, jv7, rp4, r9, wm5, yia, ec8, n18, n3a, ek2, hlc, nz2, qz8, h54, oi8, g53, sd8, ujc, k21, gxb {
    public Object a;

    public tq3(MediaMetadataCompat mediaMetadataCompat) {
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.a = bundle;
        v07.E(bundle);
    }

    @Override // rp4
    public final Cursor A(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.a;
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

    @Override // oi8
    public final TextureView B() {
        return null;
    }

    @Override // gxb
    public final void C(long j, boolean z) {
        dr8 dr8Var = (dr8) this.a;
        if (!z) {
            dr8Var.m(j);
            return;
        }
        okc okcVar = dr8Var.e;
        if (okcVar != null) {
            okcVar.p0(j, true);
            return;
        }
        if (dr8Var.i()) {
            dr8Var.F.m(j, true);
            return;
        }
        okc okcVar2 = dr8Var.E;
        if (okcVar2 != null) {
            okcVar2.p0(j, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
    
        if (r2 == 1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0040, code lost:
    
        if (r2 == 3) goto L18;
     */
    @Override // jv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(Object obj) {
        Integer num = (Integer) obj;
        ak4 ak4Var = (ak4) this.a;
        Handler handler = ak4Var.B0;
        mv3 mv3Var = ak4Var.C0;
        handler.removeCallbacks(mv3Var);
        int intValue = num.intValue();
        if (ak4Var.G0 != null) {
            int i = ak4Var.D0.w;
            Context n = ak4Var.n();
            Drawable drawable = null;
            if (n == null) {
                Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
            } else {
                int i2 = R.drawable.fingerprint_dialog_fp_icon;
                if (i != 0 || intValue != 1) {
                    if (i == 1 && intValue == 2) {
                        i2 = R.drawable.fingerprint_dialog_error;
                    } else {
                        if (i == 2) {
                        }
                        if (i == 1) {
                        }
                    }
                }
                drawable = n.getDrawable(i2);
            }
            if (drawable != null) {
                ak4Var.G0.setImageDrawable(drawable);
                if ((i != 0 || intValue != 1) && ((i == 1 && intValue == 2) || (i == 2 && intValue == 1))) {
                    yj4.a(drawable);
                }
                ak4Var.D0.w = intValue;
            }
        }
        int intValue2 = num.intValue();
        TextView textView = ak4Var.H0;
        if (textView != null) {
            textView.setTextColor(intValue2 == 2 ? ak4Var.E0 : ak4Var.F0);
        }
        handler.postDelayed(mv3Var, 2000L);
    }

    @Override // th4
    public final boolean D() {
        return !((ur6) this.a).p.r();
    }

    @Override // h54
    public final p54 E() {
        return ((yfb) this.a).z0;
    }

    @Override // gxb
    public final void E0(float f, int i) {
        ArrayList arrayList;
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null || (arrayList = cdbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((cdb) dr8Var.d.T.get(i)).P = f;
    }

    @Override // n18
    public final void F(float f) {
        tg8 tg8Var = (tg8) this.a;
        jb8.e(tg8Var.F1).k(String.valueOf(h11.a.indexOf(tg8Var.M0.getCurrentBrush())), f);
        klb klbVar = tg8Var.A1;
        klbVar.c = f;
        tg8Var.v0(klbVar, null);
    }

    @Override // yia
    public final boolean G() {
        if (!gl.D3()) {
            return true;
        }
        ((jc5) this.a).X0().k(0L, 33, null, null, null, null);
        return true;
    }

    @Override // ek2
    public final void G1(View view, float f, float f2) {
        om6 om6Var = (om6) this.a;
        om6.n(view, f, f2);
        om6Var.m(false, false, f);
        om6Var.invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026c, code lost:
    
        throw p28.a("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(int i, int i2, ic3 ic3Var) {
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
        bp6 bp6Var = (bp6) this.a;
        fic ficVar = bp6Var.b;
        SparseArray sparseArray = bp6Var.c;
        m28 m28Var = bp6Var.m;
        m28 m28Var2 = bp6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (bp6Var.V == 2) {
                    ap6 ap6Var = (ap6) sparseArray.get(bp6Var.b0);
                    int i12 = bp6Var.e0;
                    m28 m28Var3 = bp6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(ap6Var.c)) {
                        ic3Var.l(i2, false);
                        return;
                    }
                    m28Var3.K(i2);
                    ic3Var.c(m28Var3.a, 0, i2, false);
                    if (bp6Var.f) {
                        return;
                    }
                    byte[] bArr = m28Var3.a;
                    byte[] bArr2 = ul2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        m28Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                bp6Var.h(i);
                ap6 ap6Var2 = bp6Var.B;
                int i14 = ap6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    ic3Var.l(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                ap6Var2.P = bArr3;
                ic3Var.c(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                bp6Var.h(i);
                byte[] bArr4 = new byte[i2];
                bp6Var.B.k = bArr4;
                ic3Var.c(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                ic3Var.c(bArr5, 0, i2, false);
                bp6Var.h(i);
                bp6Var.B.l = new z6c(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(m28Var.a, (byte) 0);
                ic3Var.c(m28Var.a, 4 - i2, i2, false);
                m28Var.N(0);
                bp6Var.D = (int) m28Var.C();
                return;
            }
            if (i == 25506) {
                bp6Var.h(i);
                byte[] bArr6 = new byte[i2];
                bp6Var.B.m = bArr6;
                ic3Var.c(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw p28.a("Unexpected id: " + i, null);
            }
            bp6Var.h(i);
            byte[] bArr7 = new byte[i2];
            bp6Var.B.y = bArr7;
            ic3Var.c(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (bp6Var.V == 0) {
            bp6Var.b0 = (int) ficVar.d(ic3Var, false, true, 8);
            bp6Var.c0 = ficVar.b;
            bp6Var.X = -9223372036854775807L;
            bp6Var.V = (byte) 1;
            m28Var2.K(0);
        }
        ap6 ap6Var3 = (ap6) sparseArray.get(bp6Var.b0);
        if (ap6Var3 == null) {
            ic3Var.l(i2 - bp6Var.c0, false);
            bp6Var.V = (byte) 0;
            return;
        }
        ap6Var3.d0.getClass();
        if (bp6Var.V == 1) {
            bp6Var.n(ic3Var, 3);
            int i16 = (m28Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                bp6Var.Z = 1;
                int[] iArr2 = bp6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                bp6Var.a0 = iArr2;
                iArr2[0] = (i2 - bp6Var.c0) - 3;
            } else {
                bp6Var.n(ic3Var, 4);
                int i17 = (m28Var2.a[3] & nr7.d4) + 1;
                bp6Var.Z = i17;
                int[] iArr3 = bp6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                bp6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - bp6Var.c0) - 4;
                    int i19 = bp6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = bp6Var.Z - 1;
                        iArr = bp6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            bp6Var.n(ic3Var, i9);
                            int i23 = m28Var2.a[i22] & 255;
                            int[] iArr4 = bp6Var.a0;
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
                    iArr[i8] = of4.f(i2, bp6Var.c0, i22, i21);
                } else {
                    if (i16 != 3) {
                        throw p28.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = bp6Var.Z - 1;
                        int[] iArr5 = bp6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = of4.f(i2, bp6Var.c0, i26, i25);
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        bp6Var.n(ic3Var, i28);
                        if (m28Var2.a[i26] == 0) {
                            throw p28.a("No valid varint length mask found", null);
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
                            if ((m28Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                bp6Var.n(ic3Var, i7);
                                b2 = b3;
                                j = m28Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (m28Var2.a[i28] & 255);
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
                        int[] iArr6 = bp6Var.a0;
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
            byte[] bArr8 = m28Var2.a;
            bp6Var.W = bp6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + bp6Var.T;
            bp6Var.d0 = (ap6Var3.f == 1 || (i == 163 && (m28Var2.a[b] & 128) == 128)) ? 1 : i4;
            bp6Var.V = b;
            bp6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = bp6Var.Y;
                if (i32 >= bp6Var.Z) {
                    bp6Var.V = (byte) 0;
                    return;
                } else {
                    bp6Var.i(ap6Var3, ((bp6Var.Y * ap6Var3.g) / 1000) + bp6Var.W, bp6Var.d0, bp6Var.r(ic3Var, ap6Var3, bp6Var.a0[i32], false), 0);
                    bp6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = bp6Var.Y;
                if (i33 >= bp6Var.Z) {
                    return;
                }
                int[] iArr7 = bp6Var.a0;
                iArr7[i33] = bp6Var.r(ic3Var, ap6Var3, iArr7[i33], true);
                bp6Var.Y++;
            }
        }
    }

    @Override // gxb
    public final void H1(float f) {
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null) {
            return;
        }
        cdbVar.E = f;
        cdbVar.j = true;
        dr8Var.w(true);
    }

    public final l35 J() {
        s26 s26Var = (s26) this.a;
        w1f.j("no included points", !Double.isNaN(s26Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(s26Var.b, s26Var.d), new LatLng(s26Var.c, s26Var.e));
        l35 l35Var = new l35();
        l35Var.a = latLngBounds;
        return l35Var;
    }

    public final StringBuilder K() {
        y1 y1Var = (y1) this.a;
        if (!(y1Var instanceof j28)) {
            return null;
        }
        StringBuilder sb = ((j28) y1Var).b.b;
        if (sb.length() != 0) {
            return sb;
        }
        return null;
    }

    @Override // gxb
    public final void K0(float f) {
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null) {
            return;
        }
        cdbVar.P = f;
        dr8Var.b();
    }

    public final tq3 L(bn5 bn5Var) {
        s26 s26Var = (s26) this.a;
        LatLng latLng = new LatLng(bn5Var.a, bn5Var.b);
        s26Var.getClass();
        double d = s26Var.b;
        double d2 = latLng.a;
        s26Var.b = Math.min(d, d2);
        s26Var.c = Math.max(s26Var.c, d2);
        boolean isNaN = Double.isNaN(s26Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            s26Var.d = d3;
            s26Var.e = d3;
            return this;
        }
        double d4 = s26Var.d;
        double d5 = s26Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                s26Var.d = d3;
                return this;
            }
            s26Var.e = d3;
        }
        return this;
    }

    public final void M(int i, long j) {
        bp6 bp6Var = (bp6) this.a;
        if (i == 136) {
            bp6Var.h(i);
            bp6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            bp6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            bp6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            bp6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (bp6Var.C) {
                return;
            }
            bp6Var.g(i);
            if (bp6Var.K == -1) {
                bp6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (bp6Var.C) {
                return;
            }
            bp6Var.g(i);
            if (bp6Var.J == -1) {
                bp6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw p28.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw p28.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            bp6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            bp6Var.h(i);
            bp6Var.B.e = j;
            return;
        }
        switch (i) {
            case nr7.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    bp6Var.h(i);
                    bp6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    bp6Var.h(i);
                    bp6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    bp6Var.h(i);
                    bp6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    bp6Var.h(i);
                    bp6Var.B.f = -1;
                    return;
                } else {
                    bp6Var.h(i);
                    bp6Var.B.f = 5;
                    return;
                }
            case nr7.h2 /* 152 */:
                bp6Var.k(i).d = j == 1;
                return;
            case nr7.k2 /* 155 */:
                bp6Var.X = bp6Var.p(j);
                return;
            case nr7.o2 /* 159 */:
                bp6Var.h(i);
                bp6Var.B.Q = (int) j;
                return;
            case nr7.F2 /* 176 */:
                bp6Var.h(i);
                bp6Var.B.o = (int) j;
                return;
            case nr7.I2 /* 179 */:
                if (bp6Var.C) {
                    return;
                }
                bp6Var.g(i);
                bp6Var.H = bp6Var.p(j);
                return;
            case nr7.P2 /* 186 */:
                bp6Var.h(i);
                bp6Var.B.p = (int) j;
                return;
            case nr7.r3 /* 215 */:
                bp6Var.h(i);
                bp6Var.B.d = (int) j;
                return;
            case nr7.G3 /* 231 */:
                bp6Var.T = bp6Var.p(j);
                return;
            case nr7.M3 /* 238 */:
                bp6Var.e0 = (int) j;
                return;
            case nr7.V3 /* 247 */:
                if (bp6Var.C) {
                    return;
                }
                bp6Var.g(i);
                bp6Var.I = (int) j;
                return;
            case nr7.Z3 /* 251 */:
                bp6Var.f0 = true;
                return;
            case 16871:
                bp6Var.h(i);
                bp6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw p28.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw p28.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw p28.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw p28.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw p28.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                bp6Var.E = j + bp6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                bp6Var.h(i);
                if (i3 == 0) {
                    bp6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    bp6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    bp6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        bp6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                bp6Var.h(i);
                bp6Var.B.r = (int) j;
                return;
            case 21682:
                bp6Var.h(i);
                bp6Var.B.t = (int) j;
                return;
            case 21690:
                bp6Var.h(i);
                bp6Var.B.s = (int) j;
                return;
            case 21930:
                bp6Var.h(i);
                bp6Var.B.a0 = j == 1;
                return;
            case 21938:
                bp6Var.h(i);
                bp6Var.B.q = (int) j;
                return;
            case 21998:
                bp6Var.h(i);
                bp6Var.B.h = (int) j;
                return;
            case 22186:
                bp6Var.h(i);
                bp6Var.B.U = j;
                return;
            case 22203:
                bp6Var.h(i);
                bp6Var.B.V = j;
                return;
            case 25188:
                bp6Var.h(i);
                bp6Var.B.R = (int) j;
                return;
            case 30114:
                bp6Var.g0 = j;
                return;
            case 30321:
                bp6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    bp6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    bp6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    bp6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        bp6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                bp6Var.h(i);
                bp6Var.B.g = (int) j;
                return;
            case 2807729:
                bp6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        bp6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            bp6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                bp6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        bp6Var.h(i);
                        int g = en2.g((int) j);
                        if (g != -1) {
                            bp6Var.B.B = g;
                            return;
                        }
                        return;
                    case 21947:
                        bp6Var.h(i);
                        int f = en2.f((int) j);
                        if (f != -1) {
                            bp6Var.B.A = f;
                            return;
                        }
                        return;
                    case 21948:
                        bp6Var.h(i);
                        bp6Var.B.D = (int) j;
                        return;
                    case 21949:
                        bp6Var.h(i);
                        bp6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    public final void N(lk6 lk6Var) {
        xk6 xk6Var = (xk6) this.a;
        boolean z = true;
        xk6Var.O = true;
        yk6 yk6Var = xk6Var.h0;
        yk6Var.K = false;
        yk6Var.A1(0, false);
        if (gl.M1()) {
            boolean z2 = yk6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = yk6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || yk6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || yk6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            uk6 uk6Var = xk6Var.a;
            if (uk6Var != null && "888".equals(uk6Var.getText())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (yk6Var.w) {
                yk6Var.r.clear();
                if (!z2) {
                    yk6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    yk6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    yk6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    yk6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!yk6Var.r.isEmpty()) {
                    SharedPreferences e1 = fg7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !yk6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !yk6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            yk6Var.getParentActivity().requestPermissions((String[]) yk6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            ae4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yk6Var.getParentActivity());
                    alertDialog$Builder.j(ve6.M0(2131751728, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    hd hdVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        hdVar.U = ve6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        hdVar.U = ve6.M0(2131754260, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        hdVar.U = ve6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = ctb.L5;
                    alertDialog$Builder.l(i2, 46, ctb.w0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    yk6Var.h = yk6Var.showDialog(hdVar);
                    xk6Var.O = true;
                    return;
                }
            }
            z = true;
        }
        wk6 wk6Var = new wk6((byte) 0, this, lk6Var);
        int i4 = lk6.G;
        lk6Var.h.f(z, z);
        gl.e3(wk6Var, 400L);
    }

    public final void O(String str, Bitmap bitmap) {
        os osVar = MediaMetadataCompat.d;
        if (!osVar.containsKey(str) || ((Integer) osVar.get(str)).intValue() == 2) {
            ((Bundle) this.a).putParcelable(str, bitmap);
        } else {
            ue6.j(sw6.o("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    @Override // g53
    public final void P() {
        sc8 sc8Var = ((tc8) this.a).a;
        if (sc8Var != null) {
            ((ff8) sc8Var).a.f0.invalidate();
        }
    }

    public final void Q(long j) {
        os osVar = MediaMetadataCompat.d;
        if (!osVar.containsKey("android.media.metadata.DURATION") || ((Integer) osVar.get("android.media.metadata.DURATION")).intValue() == 0) {
            ((Bundle) this.a).putLong("android.media.metadata.DURATION", j);
        } else {
            ue6.j("The android.media.metadata.DURATION key cannot be used to put a long");
        }
    }

    public final void R(String str, String str2) {
        os osVar = MediaMetadataCompat.d;
        if (!osVar.containsKey(str) || ((Integer) osVar.get(str)).intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, str2);
        } else {
            ue6.j(sw6.o("The ", str, " key cannot be used to put a String"));
        }
    }

    @Override // gxb
    public final void R1(float f, int i) {
        ArrayList arrayList;
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null || (arrayList = cdbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((cdb) dr8Var.d.T.get(i)).W = f;
    }

    public final void S(long j, int i, long j2) {
        bp6 bp6Var = (bp6) this.a;
        bp6Var.q0.getClass();
        if (i == 128) {
            bp6Var.k(i).h = null;
            bp6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            bp6Var.f0 = false;
            bp6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            ap6 ap6Var = new ap6();
            ap6Var.o = -1;
            ap6Var.p = -1;
            ap6Var.q = -1;
            ap6Var.r = -1;
            ap6Var.s = -1;
            ap6Var.t = 0;
            ap6Var.u = -1;
            ap6Var.v = 0.0f;
            ap6Var.w = 0.0f;
            ap6Var.x = 0.0f;
            ap6Var.y = null;
            ap6Var.z = -1;
            ap6Var.A = -1;
            ap6Var.B = -1;
            ap6Var.C = -1;
            ap6Var.D = 1000;
            ap6Var.E = nr7.d3;
            ap6Var.F = -1.0f;
            ap6Var.G = -1.0f;
            ap6Var.H = -1.0f;
            ap6Var.I = -1.0f;
            ap6Var.J = -1.0f;
            ap6Var.K = -1.0f;
            ap6Var.L = -1.0f;
            ap6Var.M = -1.0f;
            ap6Var.N = -1.0f;
            ap6Var.O = -1.0f;
            ap6Var.Q = 1;
            ap6Var.R = -1;
            ap6Var.S = -1;
            ap6Var.T = 8000;
            ap6Var.U = 0L;
            ap6Var.V = 0L;
            ap6Var.X = false;
            ap6Var.b0 = true;
            ap6Var.c0 = "eng";
            bp6Var.B = ap6Var;
            ap6Var.a = bp6Var.y;
            return;
        }
        if (i == 187) {
            if (bp6Var.C) {
                return;
            }
            bp6Var.g(i);
            bp6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            bp6Var.D = -1;
            bp6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            bp6Var.h(i);
            bp6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = bp6Var.u;
            if (j3 != -1 && j3 != j) {
                throw p28.a("Multiple Segment elements not supported", null);
            }
            bp6Var.u = j;
            bp6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (bp6Var.C) {
                return;
            }
            bp6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (bp6Var.P == -1 || bp6Var.S) {
                bp6Var.m();
                return;
            } else {
                bp6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            xo6 xo6Var = new xo6();
            xo6Var.b = -9223372036854775807L;
            xo6Var.c = -9223372036854775807L;
            bp6Var.A = xo6Var;
            return;
        }
        if (i != 183 || bp6Var.C) {
            return;
        }
        bp6Var.g(i);
        bp6Var.I = -1;
        bp6Var.J = -1L;
        bp6Var.K = -1L;
    }

    @Override // gxb
    public final void S1(float f) {
        cdb cdbVar = ((dr8) this.a).d;
        if (cdbVar == null) {
            return;
        }
        cdbVar.a0 = f;
        cdbVar.j = true;
    }

    public final void T(int i, String str) {
        bp6 bp6Var = (bp6) this.a;
        if (i == 133) {
            bp6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            bp6Var.h(i);
            bp6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                bp6Var.y = str.equals("webm");
                return;
            }
            throw p28.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            bp6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            bp6Var.h(i);
            bp6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            bp6Var.h(i);
            bp6Var.B.c0 = str;
        }
    }

    @Override // gxb
    public final void V() {
        dr8 dr8Var = (dr8) this.a;
        dr8Var.s(null, null, true);
        ugb ugbVar = ((jgb) dr8Var).D0;
        jgb jgbVar = ugbVar.Y0;
        if (jgbVar != null) {
            jgbVar.s(null, null, true);
        }
        yfb yfbVar = ugbVar.w1;
        if (yfbVar != null) {
            yfbVar.n0();
        }
        kgb kgbVar = ugbVar.d1;
        if (kgbVar != null) {
            kgbVar.setHasRoundVideo(false);
        }
        cdb cdbVar = ugbVar.L1;
        if (cdbVar != null) {
            File file = cdbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                cdbVar = ugbVar.L1;
                cdbVar.o0 = null;
            }
            if (cdbVar.p0 != null) {
                try {
                    new File(ugbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                ugbVar.L1.p0 = null;
            }
        }
    }

    @Override // gxb
    public final void V1() {
        ((dr8) this.a).p(null);
    }

    @Override // gxb
    public final void X(boolean z, float f) {
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar != null) {
            cdbVar.Z = f;
            cdbVar.j = true;
            okc okcVar = dr8Var.e;
            if (okcVar == null || okcVar.U() == -9223372036854775807L) {
                return;
            }
            dr8Var.m((long) (f * dr8Var.e.U()));
        }
    }

    @Override // g53
    public final void a0(boolean z) {
        ((tc8) this.a).c.setAspectLock(z);
    }

    @Override // ek2
    public final boolean a1(float f, float f2) {
        om6 om6Var = (om6) this.a;
        View view = null;
        om6Var.P = null;
        int childCount = om6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = om6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || om6Var.Q.contains(view)) ? false : true;
    }

    @Override // sd8
    public final void b() {
        be8 be8Var = (be8) this.a;
        be8Var.a.b0();
        be8Var.b.b0();
    }

    @Override // ek2
    public final boolean b2() {
        return true;
    }

    @Override // k21
    public final void c(l21 l21Var, v11 v11Var, gs0 gs0Var, w52 w52Var) {
        ((ki8) this.a).g(true, v11Var, gs0Var, w52Var);
    }

    @Override // oi8
    public final void c0(a87 a87Var) {
        ((ehb) ((xa8) this.a).G1).f(false);
    }

    @Override // ek2
    public final boolean c1(View view, float f, float f2) {
        om6 om6Var = (om6) this.a;
        om6.n(view, f, f2);
        gl.r(om6Var.I);
        om6Var.setSkipDrawSelector(true);
        om6Var.m(true, false, f);
        om6Var.invalidate();
        om6Var.R.a(true, true);
        return true;
    }

    @Override // gxb
    public final void c2(float f) {
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null) {
            return;
        }
        cdbVar.t0 = f;
        cdbVar.j = true;
        dr8Var.y(true);
    }

    @Override // rp4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.a;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // ec8
    public final void d(ArrayList arrayList) {
        ((zq5) this.a).e(arrayList, false);
    }

    @Override // gxb
    public final void e2(int i, long j) {
        ArrayList arrayList;
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null || (arrayList = cdbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((cdb) dr8Var.d.T.get(i)).X = j;
    }

    @Override // gxb
    public final void f(int i) {
        nm2 nm2Var = ((dr8) this.a).F;
        if (nm2Var != null) {
            ArrayList arrayList = nm2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                mm2 mm2Var = (mm2) obj;
                if (mm2Var.a == i) {
                    mm2Var.b.e(true, 1.0f);
                    nm2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override // ek2
    public final boolean f0() {
        return false;
    }

    @Override // gxb
    public final void f1(long j) {
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null) {
            return;
        }
        cdbVar.r0 = j;
        cdbVar.j = true;
        dr8Var.y(true);
    }

    @Override // th4
    public final ByteBuffer g() {
        ur6 ur6Var = (ur6) this.a;
        ur6Var.p.c();
        return (ByteBuffer) ur6Var.p.f;
    }

    @Override // n18
    public final float get() {
        tg8 tg8Var = (tg8) this.a;
        h11 currentBrush = tg8Var.M0.getCurrentBrush();
        int i = tg8Var.F1;
        return currentBrush == null ? jb8.e(i).i : jb8.e(i).f(String.valueOf(h11.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // th4
    public final float getBlurAngle() {
        return ((ur6) this.a).t;
    }

    @Override // th4
    public final float getBlurExcludeBlurSize() {
        return ((ur6) this.a).s;
    }

    @Override // th4
    public final PointF getBlurExcludePoint() {
        return ((ur6) this.a).r;
    }

    @Override // th4
    public final float getBlurExcludeSize() {
        return ((ur6) this.a).q;
    }

    @Override // th4
    public final int getBlurType() {
        return ((ur6) this.a).n;
    }

    @Override // n3a
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // th4
    public final float getContrastValue() {
        return m00.B(((ur6) this.a).d, 100.0f, 0.3f, 1.0f);
    }

    @Override // th4
    public final float getEnhanceValue() {
        return ((ur6) this.a).a / 100.0f;
    }

    @Override // th4
    public final float getExposureValue() {
        return ((ur6) this.a).c / 100.0f;
    }

    @Override // th4
    public final float getFadeValue() {
        return ((ur6) this.a).g / 100.0f;
    }

    @Override // th4
    public final float getGrainValue() {
        return (((ur6) this.a).m / 100.0f) * 0.04f;
    }

    @Override // th4
    public final float getHighlightsValue() {
        return m00.z(((ur6) this.a).j, 0.75f, 100.0f, 100.0f);
    }

    @Override // ek2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // th4
    public final float getSaturationValue() {
        float f = ((ur6) this.a).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override // th4
    public final float getShadowsValue() {
        return m00.z(((ur6) this.a).k, 0.55f, 100.0f, 100.0f);
    }

    @Override // th4
    public final float getSharpenValue() {
        return m00.B(((ur6) this.a).o, 100.0f, 0.6f, 0.11f);
    }

    @Override // th4
    public final float getSoftenSkinValue() {
        return ((ur6) this.a).b / 100.0f;
    }

    @Override // th4
    public final int getTintHighlightsColor() {
        return ((ur6) this.a).i;
    }

    @Override // th4
    public final float getTintHighlightsIntensityValue() {
        return ((ur6) this.a).i == 0 ? 0.0f : 0.5f;
    }

    @Override // th4
    public final int getTintShadowsColor() {
        return ((ur6) this.a).h;
    }

    @Override // th4
    public final float getTintShadowsIntensityValue() {
        return ((ur6) this.a).h == 0 ? 0.0f : 0.5f;
    }

    @Override // th4
    public final float getVignetteValue() {
        return ((ur6) this.a).l / 100.0f;
    }

    @Override // th4
    public final float getWarmthValue() {
        return ((ur6) this.a).e / 100.0f;
    }

    @Override // h54
    public final void h() {
        yfb yfbVar = (yfb) this.a;
        yfbVar.C0(null, true);
        if (yfbVar.C0) {
            ugb ugbVar = yfbVar.u2;
            ugbVar.d1.f.l();
            ugbVar.l0(-1, false, true);
            yfbVar.C0 = false;
        }
        yfbVar.N0(false);
    }

    @Override // gxb
    public final void h1(boolean z) {
        iu9 iu9Var;
        ugb ugbVar = ((jgb) ((dr8) this.a)).D0;
        yfb yfbVar = ugbVar.w1;
        if (yfbVar != null) {
            iu9 iu9Var2 = null;
            if (!z) {
                if (yfbVar.getSelectedEntity() instanceof iu9) {
                    ugbVar.w1.C0(null, true);
                    return;
                }
                return;
            }
            if (yfbVar.getSelectedEntity() instanceof iu9) {
                return;
            }
            g18 g18Var = ugbVar.w1.H0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= g18Var.getChildCount()) {
                    iu9Var = null;
                    break;
                }
                View childAt = g18Var.getChildAt(i2);
                if (childAt instanceof iu9) {
                    iu9Var = (iu9) childAt;
                    break;
                }
                i2++;
            }
            if (iu9Var != null) {
                yfb yfbVar2 = ugbVar.w1;
                g18 g18Var2 = yfbVar2.H0;
                while (true) {
                    if (i >= g18Var2.getChildCount()) {
                        break;
                    }
                    View childAt2 = g18Var2.getChildAt(i);
                    if (childAt2 instanceof iu9) {
                        iu9Var2 = (iu9) childAt2;
                        break;
                    }
                    i++;
                }
                yfbVar2.C0(iu9Var2, true);
            }
        }
    }

    @Override // ek2
    public final void i(View view, float f, float f2) {
        om6 om6Var = (om6) this.a;
        om6.n(view, f, f2);
        om6Var.m(false, true, f);
        gl.e3(om6Var.I, 450L);
        View view2 = om6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        om6Var.P = null;
        om6Var.invalidate();
        om6Var.R.a(false, true);
    }

    @Override // ujc
    public final void invalidate() {
        ((PhotoViewer) this.a).f0.invalidate();
    }

    @Override // n3a
    public final int j0() {
        return 0;
    }

    @Override // r9
    public final void k(Object obj) {
        q9 q9Var = (q9) obj;
        js4 js4Var = (js4) this.a;
        fs4 fs4Var = (fs4) js4Var.F.pollLast();
        if (fs4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = fs4Var.a;
        int i = fs4Var.b;
        gr4 n = js4Var.c.n(str);
        if (n != null) {
            n.x(i, q9Var.a, q9Var.b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // gxb
    public final void k2(long j) {
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null) {
            return;
        }
        cdbVar.D = j;
        cdbVar.j = true;
        dr8Var.w(true);
    }

    @Override // nz2
    public final void l(kz2 kz2Var) {
        ep7 ep7Var = (ep7) this.a;
        ep7Var.t1 = true;
        String str = kz2Var.c;
        ep7Var.D1.setText(str);
        ep7Var.B0(str, kz2Var);
        ep7Var.t1 = false;
        gl.e3(new gg7(this, (byte) 7), 300L);
        ep7Var.F1.requestFocus();
        dp7 dp7Var = ep7Var.F1;
        dp7Var.setSelection(dp7Var.length());
    }

    @Override // qz8
    public final void m() {
        ((tt7) this.a).a();
    }

    @Override // n3a
    public final void n(boolean z, float f) {
        sb6 sb6Var = (sb6) this.a;
        ub6 ub6Var = sb6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != mb6.c()) {
            mb6.g = aze.b(round, 0, 100);
            mb6.k();
            mb6.d(false);
            ub6Var.c0();
            ArrayList arrayList = ub6Var.s;
            if (arrayList.isEmpty()) {
                ub6Var.b0();
            } else if (arrayList.size() >= 2) {
                arrayList.set(1, new ob6(2, 0, 0, 0, mb6.c() <= 0 ? ve6.M0(2131748617, null) : mb6.c() >= 100 ? ve6.M0(2131748616, null) : ve6.a0(null, null, 2131748618, String.format("%d%%", Integer.valueOf(mb6.c())))));
                ub6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    sb6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // gxb
    public final void n0(float f) {
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null) {
            return;
        }
        cdbVar.s0 = f;
        cdbVar.j = true;
        dr8Var.y(true);
    }

    @Override // oi8
    public final void o(a87 a87Var) {
        ((ehb) ((xa8) this.a).G1).f(true);
    }

    @Override // hlc
    public final void onFirstFrameRendered() {
        hq6 hq6Var = (hq6) this.a;
        Surface surface = hq6Var.v1;
        if (surface != null) {
            hq6Var.c1.q(surface);
            hq6Var.y1 = true;
        }
    }

    @Override // ec8
    public final void p() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((zq5) this.a).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // hlc
    public final void q() {
        hq6 hq6Var = (hq6) this.a;
        if (hq6Var.v1 != null) {
            hq6Var.Y0(0, 1);
        }
    }

    @Override // ek2
    public final void r(View view, float f, float f2) {
        om6 om6Var = (om6) this.a;
        om6.n(view, f, f2);
        om6Var.m(false, true, f);
        gl.e3(om6Var.I, 450L);
        om6Var.P = null;
        om6Var.invalidate();
        om6Var.R.a(false, true);
    }

    @Override // g53
    public final void r0(boolean z) {
        sc8 sc8Var = ((tc8) this.a).a;
        if (sc8Var != null) {
            ((ff8) sc8Var).b(z);
        }
    }

    @Override // gxb
    public final void s(float f) {
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null) {
            return;
        }
        cdbVar.u0 = f;
        cdbVar.j = true;
        dr8Var.b();
    }

    @Override // gxb
    public final void s1(float f, int i) {
        ArrayList arrayList;
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null || (arrayList = cdbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((cdb) dr8Var.d.T.get(i)).V = f;
    }

    @Override // hlc
    public final void t() {
        d84 d84Var = ((hq6) this.a).Y;
        if (d84Var != null) {
            d84Var.a();
        }
    }

    @Override // sd8
    public final void u(String str) {
        ((be8) this.a).l0(str);
    }

    @Override // k21
    public final void v(l21 l21Var, v11 v11Var, w11 w11Var, fw fwVar) {
        ((ki8) this.a).g(false, v11Var, w11Var, fwVar);
    }

    @Override // gxb
    public final void v1(float f) {
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null) {
            return;
        }
        cdbVar.F = f;
        cdbVar.j = true;
        dr8Var.w(true);
    }

    @Override // gxb
    public final void w0(boolean z) {
        dr8 dr8Var = (dr8) this.a;
        if (dr8Var.i()) {
            dr8Var.F.getClass();
        }
        dr8Var.x(-4, z);
    }

    @Override // g53
    public final void x0() {
        sc8 sc8Var = ((tc8) this.a).a;
        if (sc8Var != null) {
            PhotoViewer photoViewer = ((ff8) sc8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    @Override // gxb
    public final void y(float f) {
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null) {
            return;
        }
        cdbVar.G = f;
        cdbVar.j = true;
        dr8Var.b();
    }

    @Override // th4
    public final boolean z() {
        return false;
    }

    public tq3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = new GestureDetector(context, onGestureListener, null);
    }

    public tq3() {
        this.a = new Bundle();
    }

    public /* synthetic */ tq3(Object obj) {
        this.a = obj;
    }

    @Override // ek2
    public final void q0() {
    }

    @Override // yia
    public final void w() {
    }

    @Override // n3a
    public final void x() {
    }

    @Override // ek2
    public final void y0() {
    }

    @Override // hlc
    public final void a(klc klcVar) {
    }

    @Override // qz8
    public final void e(cu7 cu7Var) {
    }

    @Override // ek2
    public final void I(float f, float f2) {
    }

    @Override // ek2
    public final void j(float f, float f2) {
    }

    @Override // m19
    public final Object get() {
        return new f64((n19) ((fo3) this.a).b);
    }
}
