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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class sq3 implements m19, sh4, kv7, qp4, r9, vm5, zia, fc8, o18, o3a, ek2, klc, nz2, rz8, g54, pi8, g53, td8, xjc, k21, jxb {
    public Object a;

    public sq3(MediaMetadataCompat mediaMetadataCompat) {
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.a = bundle;
        u07.E(bundle);
    }

    @Override // qp4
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

    @Override // pi8
    public final TextureView B() {
        return null;
    }

    @Override // jxb
    public final void C(long j, boolean z) {
        er8 er8Var = (er8) this.a;
        if (!z) {
            er8Var.m(j);
            return;
        }
        rkc rkcVar = er8Var.e;
        if (rkcVar != null) {
            rkcVar.p0(j, true);
            return;
        }
        if (er8Var.i()) {
            er8Var.F.m(j, true);
            return;
        }
        rkc rkcVar2 = er8Var.E;
        if (rkcVar2 != null) {
            rkcVar2.p0(j, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
    
        if (r2 == 1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0040, code lost:
    
        if (r2 == 3) goto L18;
     */
    @Override // kv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(Object obj) {
        Integer num = (Integer) obj;
        ak4 ak4Var = (ak4) this.a;
        Handler handler = ak4Var.B0;
        lv3 lv3Var = ak4Var.C0;
        handler.removeCallbacks(lv3Var);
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
        handler.postDelayed(lv3Var, 2000L);
    }

    @Override // sh4
    public final boolean D() {
        return !((tr6) this.a).p.r();
    }

    @Override // g54
    public final o54 E() {
        return ((zfb) this.a).z0;
    }

    @Override // jxb
    public final void E0(float f, int i) {
        ArrayList arrayList;
        er8 er8Var = (er8) this.a;
        ddb ddbVar = er8Var.d;
        if (ddbVar == null || (arrayList = ddbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((ddb) er8Var.d.T.get(i)).P = f;
    }

    @Override // o18
    public final void F(float f) {
        ug8 ug8Var = (ug8) this.a;
        kb8.e(ug8Var.F1).k(String.valueOf(h11.a.indexOf(ug8Var.M0.getCurrentBrush())), f);
        llb llbVar = ug8Var.A1;
        llbVar.c = f;
        ug8Var.u0(llbVar, null);
    }

    @Override // zia
    public final boolean G() {
        if (!gl.D3()) {
            return true;
        }
        ((jc5) this.a).X0().k(0L, 33, null, null, null, null);
        return true;
    }

    @Override // ek2
    public final void G1(View view, float f, float f2) {
        nm6 nm6Var = (nm6) this.a;
        nm6.n(view, f, f2);
        nm6Var.m(false, false, f);
        nm6Var.invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026c, code lost:
    
        throw q28.a("EBML lacing sample size out of range.", null);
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
        ap6 ap6Var = (ap6) this.a;
        iic iicVar = ap6Var.b;
        SparseArray sparseArray = ap6Var.c;
        n28 n28Var = ap6Var.m;
        n28 n28Var2 = ap6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (ap6Var.V == 2) {
                    zo6 zo6Var = (zo6) sparseArray.get(ap6Var.b0);
                    int i12 = ap6Var.e0;
                    n28 n28Var3 = ap6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(zo6Var.c)) {
                        ic3Var.l(i2, false);
                        return;
                    }
                    n28Var3.K(i2);
                    ic3Var.c(n28Var3.a, 0, i2, false);
                    if (ap6Var.f) {
                        return;
                    }
                    byte[] bArr = n28Var3.a;
                    byte[] bArr2 = ul2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        n28Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                ap6Var.h(i);
                zo6 zo6Var2 = ap6Var.B;
                int i14 = zo6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    ic3Var.l(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                zo6Var2.P = bArr3;
                ic3Var.c(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                ap6Var.h(i);
                byte[] bArr4 = new byte[i2];
                ap6Var.B.k = bArr4;
                ic3Var.c(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                ic3Var.c(bArr5, 0, i2, false);
                ap6Var.h(i);
                ap6Var.B.l = new b7c(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(n28Var.a, (byte) 0);
                ic3Var.c(n28Var.a, 4 - i2, i2, false);
                n28Var.N(0);
                ap6Var.D = (int) n28Var.C();
                return;
            }
            if (i == 25506) {
                ap6Var.h(i);
                byte[] bArr6 = new byte[i2];
                ap6Var.B.m = bArr6;
                ic3Var.c(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw q28.a("Unexpected id: " + i, null);
            }
            ap6Var.h(i);
            byte[] bArr7 = new byte[i2];
            ap6Var.B.y = bArr7;
            ic3Var.c(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (ap6Var.V == 0) {
            ap6Var.b0 = (int) iicVar.d(ic3Var, false, true, 8);
            ap6Var.c0 = iicVar.b;
            ap6Var.X = -9223372036854775807L;
            ap6Var.V = (byte) 1;
            n28Var2.K(0);
        }
        zo6 zo6Var3 = (zo6) sparseArray.get(ap6Var.b0);
        if (zo6Var3 == null) {
            ic3Var.l(i2 - ap6Var.c0, false);
            ap6Var.V = (byte) 0;
            return;
        }
        zo6Var3.d0.getClass();
        if (ap6Var.V == 1) {
            ap6Var.n(ic3Var, 3);
            int i16 = (n28Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                ap6Var.Z = 1;
                int[] iArr2 = ap6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                ap6Var.a0 = iArr2;
                iArr2[0] = (i2 - ap6Var.c0) - 3;
            } else {
                ap6Var.n(ic3Var, 4);
                int i17 = (n28Var2.a[3] & or7.d4) + 1;
                ap6Var.Z = i17;
                int[] iArr3 = ap6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                ap6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - ap6Var.c0) - 4;
                    int i19 = ap6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = ap6Var.Z - 1;
                        iArr = ap6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            ap6Var.n(ic3Var, i9);
                            int i23 = n28Var2.a[i22] & 255;
                            int[] iArr4 = ap6Var.a0;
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
                    iArr[i8] = nf4.f(i2, ap6Var.c0, i22, i21);
                } else {
                    if (i16 != 3) {
                        throw q28.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = ap6Var.Z - 1;
                        int[] iArr5 = ap6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = nf4.f(i2, ap6Var.c0, i26, i25);
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        ap6Var.n(ic3Var, i28);
                        if (n28Var2.a[i26] == 0) {
                            throw q28.a("No valid varint length mask found", null);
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
                            if ((n28Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                ap6Var.n(ic3Var, i7);
                                b2 = b3;
                                j = n28Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (n28Var2.a[i28] & 255);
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
                        int[] iArr6 = ap6Var.a0;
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
            byte[] bArr8 = n28Var2.a;
            ap6Var.W = ap6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + ap6Var.T;
            ap6Var.d0 = (zo6Var3.f == 1 || (i == 163 && (n28Var2.a[b] & 128) == 128)) ? 1 : i4;
            ap6Var.V = b;
            ap6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = ap6Var.Y;
                if (i32 >= ap6Var.Z) {
                    ap6Var.V = (byte) 0;
                    return;
                } else {
                    ap6Var.i(zo6Var3, ((ap6Var.Y * zo6Var3.g) / 1000) + ap6Var.W, ap6Var.d0, ap6Var.r(ic3Var, zo6Var3, ap6Var.a0[i32], false), 0);
                    ap6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = ap6Var.Y;
                if (i33 >= ap6Var.Z) {
                    return;
                }
                int[] iArr7 = ap6Var.a0;
                iArr7[i33] = ap6Var.r(ic3Var, zo6Var3, iArr7[i33], true);
                ap6Var.Y++;
            }
        }
    }

    @Override // jxb
    public final void H1(float f) {
        er8 er8Var = (er8) this.a;
        ddb ddbVar = er8Var.d;
        if (ddbVar == null) {
            return;
        }
        ddbVar.E = f;
        ddbVar.j = true;
        er8Var.w(true);
    }

    public final k35 J() {
        r26 r26Var = (r26) this.a;
        x1f.j("no included points", !Double.isNaN(r26Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(r26Var.b, r26Var.d), new LatLng(r26Var.c, r26Var.e));
        k35 k35Var = new k35();
        k35Var.a = latLngBounds;
        return k35Var;
    }

    public final StringBuilder K() {
        y1 y1Var = (y1) this.a;
        if (!(y1Var instanceof k28)) {
            return null;
        }
        StringBuilder sb = ((k28) y1Var).b.b;
        if (sb.length() != 0) {
            return sb;
        }
        return null;
    }

    @Override // jxb
    public final void K0(float f) {
        er8 er8Var = (er8) this.a;
        ddb ddbVar = er8Var.d;
        if (ddbVar == null) {
            return;
        }
        ddbVar.P = f;
        er8Var.b();
    }

    public final sq3 L(an5 an5Var) {
        r26 r26Var = (r26) this.a;
        LatLng latLng = new LatLng(an5Var.a, an5Var.b);
        r26Var.getClass();
        double d = r26Var.b;
        double d2 = latLng.a;
        r26Var.b = Math.min(d, d2);
        r26Var.c = Math.max(r26Var.c, d2);
        boolean isNaN = Double.isNaN(r26Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            r26Var.d = d3;
            r26Var.e = d3;
            return this;
        }
        double d4 = r26Var.d;
        double d5 = r26Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                r26Var.d = d3;
                return this;
            }
            r26Var.e = d3;
        }
        return this;
    }

    public final void M(int i, long j) {
        ap6 ap6Var = (ap6) this.a;
        if (i == 136) {
            ap6Var.h(i);
            ap6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            ap6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            ap6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            ap6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (ap6Var.C) {
                return;
            }
            ap6Var.g(i);
            if (ap6Var.K == -1) {
                ap6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (ap6Var.C) {
                return;
            }
            ap6Var.g(i);
            if (ap6Var.J == -1) {
                ap6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw q28.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw q28.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            ap6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            ap6Var.h(i);
            ap6Var.B.e = j;
            return;
        }
        switch (i) {
            case or7.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    ap6Var.h(i);
                    ap6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    ap6Var.h(i);
                    ap6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    ap6Var.h(i);
                    ap6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    ap6Var.h(i);
                    ap6Var.B.f = -1;
                    return;
                } else {
                    ap6Var.h(i);
                    ap6Var.B.f = 5;
                    return;
                }
            case or7.h2 /* 152 */:
                ap6Var.k(i).d = j == 1;
                return;
            case or7.k2 /* 155 */:
                ap6Var.X = ap6Var.p(j);
                return;
            case or7.o2 /* 159 */:
                ap6Var.h(i);
                ap6Var.B.Q = (int) j;
                return;
            case or7.F2 /* 176 */:
                ap6Var.h(i);
                ap6Var.B.o = (int) j;
                return;
            case or7.I2 /* 179 */:
                if (ap6Var.C) {
                    return;
                }
                ap6Var.g(i);
                ap6Var.H = ap6Var.p(j);
                return;
            case or7.P2 /* 186 */:
                ap6Var.h(i);
                ap6Var.B.p = (int) j;
                return;
            case or7.r3 /* 215 */:
                ap6Var.h(i);
                ap6Var.B.d = (int) j;
                return;
            case or7.G3 /* 231 */:
                ap6Var.T = ap6Var.p(j);
                return;
            case or7.M3 /* 238 */:
                ap6Var.e0 = (int) j;
                return;
            case or7.V3 /* 247 */:
                if (ap6Var.C) {
                    return;
                }
                ap6Var.g(i);
                ap6Var.I = (int) j;
                return;
            case or7.Z3 /* 251 */:
                ap6Var.f0 = true;
                return;
            case 16871:
                ap6Var.h(i);
                ap6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw q28.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw q28.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw q28.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw q28.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw q28.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                ap6Var.E = j + ap6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                ap6Var.h(i);
                if (i3 == 0) {
                    ap6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    ap6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    ap6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        ap6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                ap6Var.h(i);
                ap6Var.B.r = (int) j;
                return;
            case 21682:
                ap6Var.h(i);
                ap6Var.B.t = (int) j;
                return;
            case 21690:
                ap6Var.h(i);
                ap6Var.B.s = (int) j;
                return;
            case 21930:
                ap6Var.h(i);
                ap6Var.B.a0 = j == 1;
                return;
            case 21938:
                ap6Var.h(i);
                ap6Var.B.q = (int) j;
                return;
            case 21998:
                ap6Var.h(i);
                ap6Var.B.h = (int) j;
                return;
            case 22186:
                ap6Var.h(i);
                ap6Var.B.U = j;
                return;
            case 22203:
                ap6Var.h(i);
                ap6Var.B.V = j;
                return;
            case 25188:
                ap6Var.h(i);
                ap6Var.B.R = (int) j;
                return;
            case 30114:
                ap6Var.g0 = j;
                return;
            case 30321:
                ap6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    ap6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    ap6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    ap6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        ap6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                ap6Var.h(i);
                ap6Var.B.g = (int) j;
                return;
            case 2807729:
                ap6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        ap6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            ap6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                ap6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        ap6Var.h(i);
                        int g = en2.g((int) j);
                        if (g != -1) {
                            ap6Var.B.B = g;
                            return;
                        }
                        return;
                    case 21947:
                        ap6Var.h(i);
                        int f = en2.f((int) j);
                        if (f != -1) {
                            ap6Var.B.A = f;
                            return;
                        }
                        return;
                    case 21948:
                        ap6Var.h(i);
                        ap6Var.B.D = (int) j;
                        return;
                    case 21949:
                        ap6Var.h(i);
                        ap6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    public final void N(kk6 kk6Var) {
        wk6 wk6Var = (wk6) this.a;
        boolean z = true;
        wk6Var.O = true;
        xk6 xk6Var = wk6Var.h0;
        xk6Var.K = false;
        xk6Var.B1(0, false);
        if (gl.M1()) {
            boolean z2 = xk6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = xk6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || xk6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || xk6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            tk6 tk6Var = wk6Var.a;
            if (tk6Var != null && "888".equals(tk6Var.getText())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (xk6Var.w) {
                xk6Var.r.clear();
                if (!z2) {
                    xk6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    xk6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    xk6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    xk6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!xk6Var.r.isEmpty()) {
                    SharedPreferences e1 = fg7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !xk6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !xk6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            xk6Var.getParentActivity().requestPermissions((String[]) xk6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            zd4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xk6Var.getParentActivity());
                    alertDialog$Builder.j(ue6.M0(2131751728, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    hd hdVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        hdVar.U = ue6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        hdVar.U = ue6.M0(2131754260, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        hdVar.U = ue6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = etb.L5;
                    alertDialog$Builder.l(i2, 46, etb.w0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    xk6Var.h = xk6Var.showDialog(hdVar);
                    wk6Var.O = true;
                    return;
                }
            }
            z = true;
        }
        vk6 vk6Var = new vk6((byte) 0, this, kk6Var);
        int i4 = kk6.G;
        kk6Var.h.f(z, z);
        gl.e3(vk6Var, 400L);
    }

    public final void O(String str, Bitmap bitmap) {
        os osVar = MediaMetadataCompat.d;
        if (!osVar.containsKey(str) || ((Integer) osVar.get(str)).intValue() == 2) {
            ((Bundle) this.a).putParcelable(str, bitmap);
        } else {
            te6.i(rw6.o("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    @Override // g53
    public final void P() {
        tc8 tc8Var = ((uc8) this.a).a;
        if (tc8Var != null) {
            ((gf8) tc8Var).a.f0.invalidate();
        }
    }

    public final void Q(long j) {
        os osVar = MediaMetadataCompat.d;
        if (!osVar.containsKey("android.media.metadata.DURATION") || ((Integer) osVar.get("android.media.metadata.DURATION")).intValue() == 0) {
            ((Bundle) this.a).putLong("android.media.metadata.DURATION", j);
        } else {
            te6.i("The android.media.metadata.DURATION key cannot be used to put a long");
        }
    }

    public final void R(String str, String str2) {
        os osVar = MediaMetadataCompat.d;
        if (!osVar.containsKey(str) || ((Integer) osVar.get(str)).intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, str2);
        } else {
            te6.i(rw6.o("The ", str, " key cannot be used to put a String"));
        }
    }

    @Override // jxb
    public final void R1(float f, int i) {
        ArrayList arrayList;
        er8 er8Var = (er8) this.a;
        ddb ddbVar = er8Var.d;
        if (ddbVar == null || (arrayList = ddbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((ddb) er8Var.d.T.get(i)).W = f;
    }

    public final void S(long j, int i, long j2) {
        ap6 ap6Var = (ap6) this.a;
        ap6Var.q0.getClass();
        if (i == 128) {
            ap6Var.k(i).h = null;
            ap6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            ap6Var.f0 = false;
            ap6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            zo6 zo6Var = new zo6();
            zo6Var.o = -1;
            zo6Var.p = -1;
            zo6Var.q = -1;
            zo6Var.r = -1;
            zo6Var.s = -1;
            zo6Var.t = 0;
            zo6Var.u = -1;
            zo6Var.v = 0.0f;
            zo6Var.w = 0.0f;
            zo6Var.x = 0.0f;
            zo6Var.y = null;
            zo6Var.z = -1;
            zo6Var.A = -1;
            zo6Var.B = -1;
            zo6Var.C = -1;
            zo6Var.D = 1000;
            zo6Var.E = or7.d3;
            zo6Var.F = -1.0f;
            zo6Var.G = -1.0f;
            zo6Var.H = -1.0f;
            zo6Var.I = -1.0f;
            zo6Var.J = -1.0f;
            zo6Var.K = -1.0f;
            zo6Var.L = -1.0f;
            zo6Var.M = -1.0f;
            zo6Var.N = -1.0f;
            zo6Var.O = -1.0f;
            zo6Var.Q = 1;
            zo6Var.R = -1;
            zo6Var.S = -1;
            zo6Var.T = 8000;
            zo6Var.U = 0L;
            zo6Var.V = 0L;
            zo6Var.X = false;
            zo6Var.b0 = true;
            zo6Var.c0 = "eng";
            ap6Var.B = zo6Var;
            zo6Var.a = ap6Var.y;
            return;
        }
        if (i == 187) {
            if (ap6Var.C) {
                return;
            }
            ap6Var.g(i);
            ap6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            ap6Var.D = -1;
            ap6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            ap6Var.h(i);
            ap6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = ap6Var.u;
            if (j3 != -1 && j3 != j) {
                throw q28.a("Multiple Segment elements not supported", null);
            }
            ap6Var.u = j;
            ap6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (ap6Var.C) {
                return;
            }
            ap6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (ap6Var.P == -1 || ap6Var.S) {
                ap6Var.m();
                return;
            } else {
                ap6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            wo6 wo6Var = new wo6();
            wo6Var.b = -9223372036854775807L;
            wo6Var.c = -9223372036854775807L;
            ap6Var.A = wo6Var;
            return;
        }
        if (i != 183 || ap6Var.C) {
            return;
        }
        ap6Var.g(i);
        ap6Var.I = -1;
        ap6Var.J = -1L;
        ap6Var.K = -1L;
    }

    @Override // jxb
    public final void S1(float f) {
        ddb ddbVar = ((er8) this.a).d;
        if (ddbVar == null) {
            return;
        }
        ddbVar.a0 = f;
        ddbVar.j = true;
    }

    public final void T(int i, String str) {
        ap6 ap6Var = (ap6) this.a;
        if (i == 133) {
            ap6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            ap6Var.h(i);
            ap6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                ap6Var.y = str.equals("webm");
                return;
            }
            throw q28.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            ap6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            ap6Var.h(i);
            ap6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            ap6Var.h(i);
            ap6Var.B.c0 = str;
        }
    }

    @Override // jxb
    public final void V() {
        er8 er8Var = (er8) this.a;
        er8Var.s(null, null, true);
        vgb vgbVar = ((kgb) er8Var).D0;
        kgb kgbVar = vgbVar.Y0;
        if (kgbVar != null) {
            kgbVar.s(null, null, true);
        }
        zfb zfbVar = vgbVar.w1;
        if (zfbVar != null) {
            zfbVar.n0();
        }
        lgb lgbVar = vgbVar.d1;
        if (lgbVar != null) {
            lgbVar.setHasRoundVideo(false);
        }
        ddb ddbVar = vgbVar.L1;
        if (ddbVar != null) {
            File file = ddbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                ddbVar = vgbVar.L1;
                ddbVar.o0 = null;
            }
            if (ddbVar.p0 != null) {
                try {
                    new File(vgbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                vgbVar.L1.p0 = null;
            }
        }
    }

    @Override // jxb
    public final void V1() {
        ((er8) this.a).p(null);
    }

    @Override // jxb
    public final void X(boolean z, float f) {
        er8 er8Var = (er8) this.a;
        ddb ddbVar = er8Var.d;
        if (ddbVar != null) {
            ddbVar.Z = f;
            ddbVar.j = true;
            rkc rkcVar = er8Var.e;
            if (rkcVar == null || rkcVar.U() == -9223372036854775807L) {
                return;
            }
            er8Var.m((long) (f * er8Var.e.U()));
        }
    }

    @Override // g53
    public final void a0(boolean z) {
        ((uc8) this.a).c.setAspectLock(z);
    }

    @Override // ek2
    public final boolean a1(float f, float f2) {
        nm6 nm6Var = (nm6) this.a;
        View view = null;
        nm6Var.P = null;
        int childCount = nm6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = nm6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || nm6Var.Q.contains(view)) ? false : true;
    }

    @Override // td8
    public final void b() {
        ce8 ce8Var = (ce8) this.a;
        ce8Var.a.c0();
        ce8Var.b.c0();
    }

    @Override // ek2
    public final boolean b2() {
        return true;
    }

    @Override // k21
    public final void c(l21 l21Var, v11 v11Var, gs0 gs0Var, w52 w52Var) {
        ((li8) this.a).g(true, v11Var, gs0Var, w52Var);
    }

    @Override // pi8
    public final void c0(z77 z77Var) {
        ((fhb) ((ya8) this.a).G1).f(false);
    }

    @Override // ek2
    public final boolean c1(View view, float f, float f2) {
        nm6 nm6Var = (nm6) this.a;
        nm6.n(view, f, f2);
        gl.r(nm6Var.I);
        nm6Var.setSkipDrawSelector(true);
        nm6Var.m(true, false, f);
        nm6Var.invalidate();
        nm6Var.R.a(true, true);
        return true;
    }

    @Override // jxb
    public final void c2(float f) {
        er8 er8Var = (er8) this.a;
        ddb ddbVar = er8Var.d;
        if (ddbVar == null) {
            return;
        }
        ddbVar.t0 = f;
        ddbVar.j = true;
        er8Var.y(true);
    }

    @Override // qp4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.a;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // fc8
    public final void d(ArrayList arrayList) {
        ((yq5) this.a).e(arrayList, false);
    }

    @Override // jxb
    public final void e2(int i, long j) {
        ArrayList arrayList;
        er8 er8Var = (er8) this.a;
        ddb ddbVar = er8Var.d;
        if (ddbVar == null || (arrayList = ddbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((ddb) er8Var.d.T.get(i)).X = j;
    }

    @Override // jxb
    public final void f(int i) {
        nm2 nm2Var = ((er8) this.a).F;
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

    @Override // jxb
    public final void f1(long j) {
        er8 er8Var = (er8) this.a;
        ddb ddbVar = er8Var.d;
        if (ddbVar == null) {
            return;
        }
        ddbVar.r0 = j;
        ddbVar.j = true;
        er8Var.y(true);
    }

    @Override // sh4
    public final ByteBuffer g() {
        tr6 tr6Var = (tr6) this.a;
        tr6Var.p.c();
        return (ByteBuffer) tr6Var.p.f;
    }

    @Override // o18
    public final float get() {
        ug8 ug8Var = (ug8) this.a;
        h11 currentBrush = ug8Var.M0.getCurrentBrush();
        int i = ug8Var.F1;
        return currentBrush == null ? kb8.e(i).i : kb8.e(i).f(String.valueOf(h11.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // sh4
    public final float getBlurAngle() {
        return ((tr6) this.a).t;
    }

    @Override // sh4
    public final float getBlurExcludeBlurSize() {
        return ((tr6) this.a).s;
    }

    @Override // sh4
    public final PointF getBlurExcludePoint() {
        return ((tr6) this.a).r;
    }

    @Override // sh4
    public final float getBlurExcludeSize() {
        return ((tr6) this.a).q;
    }

    @Override // sh4
    public final int getBlurType() {
        return ((tr6) this.a).n;
    }

    @Override // o3a
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // sh4
    public final float getContrastValue() {
        return m00.B(((tr6) this.a).d, 100.0f, 0.3f, 1.0f);
    }

    @Override // sh4
    public final float getEnhanceValue() {
        return ((tr6) this.a).a / 100.0f;
    }

    @Override // sh4
    public final float getExposureValue() {
        return ((tr6) this.a).c / 100.0f;
    }

    @Override // sh4
    public final float getFadeValue() {
        return ((tr6) this.a).g / 100.0f;
    }

    @Override // sh4
    public final float getGrainValue() {
        return (((tr6) this.a).m / 100.0f) * 0.04f;
    }

    @Override // sh4
    public final float getHighlightsValue() {
        return m00.z(((tr6) this.a).j, 0.75f, 100.0f, 100.0f);
    }

    @Override // ek2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // sh4
    public final float getSaturationValue() {
        float f = ((tr6) this.a).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override // sh4
    public final float getShadowsValue() {
        return m00.z(((tr6) this.a).k, 0.55f, 100.0f, 100.0f);
    }

    @Override // sh4
    public final float getSharpenValue() {
        return m00.B(((tr6) this.a).o, 100.0f, 0.6f, 0.11f);
    }

    @Override // sh4
    public final float getSoftenSkinValue() {
        return ((tr6) this.a).b / 100.0f;
    }

    @Override // sh4
    public final int getTintHighlightsColor() {
        return ((tr6) this.a).i;
    }

    @Override // sh4
    public final float getTintHighlightsIntensityValue() {
        return ((tr6) this.a).i == 0 ? 0.0f : 0.5f;
    }

    @Override // sh4
    public final int getTintShadowsColor() {
        return ((tr6) this.a).h;
    }

    @Override // sh4
    public final float getTintShadowsIntensityValue() {
        return ((tr6) this.a).h == 0 ? 0.0f : 0.5f;
    }

    @Override // sh4
    public final float getVignetteValue() {
        return ((tr6) this.a).l / 100.0f;
    }

    @Override // sh4
    public final float getWarmthValue() {
        return ((tr6) this.a).e / 100.0f;
    }

    @Override // g54
    public final void h() {
        zfb zfbVar = (zfb) this.a;
        zfbVar.C0(null, true);
        if (zfbVar.C0) {
            vgb vgbVar = zfbVar.u2;
            vgbVar.d1.f.l();
            vgbVar.l0(-1, false, true);
            zfbVar.C0 = false;
        }
        zfbVar.N0(false);
    }

    @Override // jxb
    public final void h1(boolean z) {
        ju9 ju9Var;
        vgb vgbVar = ((kgb) ((er8) this.a)).D0;
        zfb zfbVar = vgbVar.w1;
        if (zfbVar != null) {
            ju9 ju9Var2 = null;
            if (!z) {
                if (zfbVar.getSelectedEntity() instanceof ju9) {
                    vgbVar.w1.C0(null, true);
                    return;
                }
                return;
            }
            if (zfbVar.getSelectedEntity() instanceof ju9) {
                return;
            }
            h18 h18Var = vgbVar.w1.H0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= h18Var.getChildCount()) {
                    ju9Var = null;
                    break;
                }
                View childAt = h18Var.getChildAt(i2);
                if (childAt instanceof ju9) {
                    ju9Var = (ju9) childAt;
                    break;
                }
                i2++;
            }
            if (ju9Var != null) {
                zfb zfbVar2 = vgbVar.w1;
                h18 h18Var2 = zfbVar2.H0;
                while (true) {
                    if (i >= h18Var2.getChildCount()) {
                        break;
                    }
                    View childAt2 = h18Var2.getChildAt(i);
                    if (childAt2 instanceof ju9) {
                        ju9Var2 = (ju9) childAt2;
                        break;
                    }
                    i++;
                }
                zfbVar2.C0(ju9Var2, true);
            }
        }
    }

    @Override // ek2
    public final void i(View view, float f, float f2) {
        nm6 nm6Var = (nm6) this.a;
        nm6.n(view, f, f2);
        nm6Var.m(false, true, f);
        gl.e3(nm6Var.I, 450L);
        View view2 = nm6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        nm6Var.P = null;
        nm6Var.invalidate();
        nm6Var.R.a(false, true);
    }

    @Override // xjc
    public final void invalidate() {
        ((PhotoViewer) this.a).f0.invalidate();
    }

    @Override // o3a
    public final int j0() {
        return 0;
    }

    @Override // r9
    public final void k(Object obj) {
        q9 q9Var = (q9) obj;
        is4 is4Var = (is4) this.a;
        es4 es4Var = (es4) is4Var.F.pollLast();
        if (es4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = es4Var.a;
        int i = es4Var.b;
        fr4 n = is4Var.c.n(str);
        if (n != null) {
            n.x(i, q9Var.a, q9Var.b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // jxb
    public final void k2(long j) {
        er8 er8Var = (er8) this.a;
        ddb ddbVar = er8Var.d;
        if (ddbVar == null) {
            return;
        }
        ddbVar.D = j;
        ddbVar.j = true;
        er8Var.w(true);
    }

    @Override // nz2
    public final void l(kz2 kz2Var) {
        ep7 ep7Var = (ep7) this.a;
        ep7Var.t1 = true;
        String str = kz2Var.c;
        ep7Var.D1.setText(str);
        ep7Var.B0(str, kz2Var);
        ep7Var.t1 = false;
        gl.e3(new ja7(this, (byte) 9), 300L);
        ep7Var.F1.requestFocus();
        dp7 dp7Var = ep7Var.F1;
        dp7Var.setSelection(dp7Var.length());
    }

    @Override // rz8
    public final void m() {
        ((ut7) this.a).a();
    }

    @Override // o3a
    public final void n(boolean z, float f) {
        sb6 sb6Var = (sb6) this.a;
        ub6 ub6Var = sb6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != mb6.c()) {
            mb6.g = bze.b(round, 0, 100);
            mb6.k();
            mb6.d(false);
            ub6Var.d0();
            ArrayList arrayList = ub6Var.s;
            if (arrayList.isEmpty()) {
                ub6Var.c0();
            } else if (arrayList.size() >= 2) {
                arrayList.set(1, new ob6(2, 0, 0, 0, mb6.c() <= 0 ? ue6.M0(2131748617, null) : mb6.c() >= 100 ? ue6.M0(2131748616, null) : ue6.a0(null, null, 2131748618, String.format("%d%%", Integer.valueOf(mb6.c())))));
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

    @Override // jxb
    public final void n0(float f) {
        er8 er8Var = (er8) this.a;
        ddb ddbVar = er8Var.d;
        if (ddbVar == null) {
            return;
        }
        ddbVar.s0 = f;
        ddbVar.j = true;
        er8Var.y(true);
    }

    @Override // pi8
    public final void o(z77 z77Var) {
        ((fhb) ((ya8) this.a).G1).f(true);
    }

    @Override // klc
    public final void onFirstFrameRendered() {
        gq6 gq6Var = (gq6) this.a;
        Surface surface = gq6Var.v1;
        if (surface != null) {
            gq6Var.c1.q(surface);
            gq6Var.y1 = true;
        }
    }

    @Override // fc8
    public final void p() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((yq5) this.a).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // klc
    public final void q() {
        gq6 gq6Var = (gq6) this.a;
        if (gq6Var.v1 != null) {
            gq6Var.Y0(0, 1);
        }
    }

    @Override // ek2
    public final void r(View view, float f, float f2) {
        nm6 nm6Var = (nm6) this.a;
        nm6.n(view, f, f2);
        nm6Var.m(false, true, f);
        gl.e3(nm6Var.I, 450L);
        nm6Var.P = null;
        nm6Var.invalidate();
        nm6Var.R.a(false, true);
    }

    @Override // g53
    public final void r0(boolean z) {
        tc8 tc8Var = ((uc8) this.a).a;
        if (tc8Var != null) {
            ((gf8) tc8Var).b(z);
        }
    }

    @Override // jxb
    public final void s(float f) {
        er8 er8Var = (er8) this.a;
        ddb ddbVar = er8Var.d;
        if (ddbVar == null) {
            return;
        }
        ddbVar.u0 = f;
        ddbVar.j = true;
        er8Var.b();
    }

    @Override // jxb
    public final void s1(float f, int i) {
        ArrayList arrayList;
        er8 er8Var = (er8) this.a;
        ddb ddbVar = er8Var.d;
        if (ddbVar == null || (arrayList = ddbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((ddb) er8Var.d.T.get(i)).V = f;
    }

    @Override // klc
    public final void t() {
        c84 c84Var = ((gq6) this.a).Y;
        if (c84Var != null) {
            c84Var.a();
        }
    }

    @Override // td8
    public final void u(String str) {
        ((ce8) this.a).m0(str);
    }

    @Override // k21
    public final void v(l21 l21Var, v11 v11Var, w11 w11Var, fw fwVar) {
        ((li8) this.a).g(false, v11Var, w11Var, fwVar);
    }

    @Override // jxb
    public final void v1(float f) {
        er8 er8Var = (er8) this.a;
        ddb ddbVar = er8Var.d;
        if (ddbVar == null) {
            return;
        }
        ddbVar.F = f;
        ddbVar.j = true;
        er8Var.w(true);
    }

    @Override // jxb
    public final void w0(boolean z) {
        er8 er8Var = (er8) this.a;
        if (er8Var.i()) {
            er8Var.F.getClass();
        }
        er8Var.x(-4, z);
    }

    @Override // g53
    public final void x0() {
        tc8 tc8Var = ((uc8) this.a).a;
        if (tc8Var != null) {
            PhotoViewer photoViewer = ((gf8) tc8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    @Override // jxb
    public final void y(float f) {
        er8 er8Var = (er8) this.a;
        ddb ddbVar = er8Var.d;
        if (ddbVar == null) {
            return;
        }
        ddbVar.G = f;
        ddbVar.j = true;
        er8Var.b();
    }

    @Override // sh4
    public final boolean z() {
        return false;
    }

    public sq3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = new GestureDetector(context, onGestureListener, null);
    }

    public sq3() {
        this.a = new Bundle();
    }

    public /* synthetic */ sq3(Object obj) {
        this.a = obj;
    }

    @Override // ek2
    public final void q0() {
    }

    @Override // zia
    public final void w() {
    }

    @Override // o3a
    public final void x() {
    }

    @Override // ek2
    public final void y0() {
    }

    @Override // klc
    public final void a(nlc nlcVar) {
    }

    @Override // rz8
    public final void e(du7 du7Var) {
    }

    @Override // ek2
    public final void I(float f, float f2) {
    }

    @Override // ek2
    public final void j(float f, float f2) {
    }

    @Override // n19
    public final Object get() {
        return new e64((o19) ((eo3) this.a).b);
    }
}
