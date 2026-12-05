// default package

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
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
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class or3 implements k39, xi4, jx7, tq4, s9, yn5, vka, de8, l38, m5a, rk2, vnc, g03, dh9, qf8, s1a, ux7, zmc, nk8, e19, c69 {
    public Object a;

    public or3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = new GestureDetector(context, onGestureListener, null);
    }

    @Override // dh9
    public final boolean A() {
        fib fibVar = (fib) this.a;
        boolean z = fibVar.D0 == null;
        if (!z) {
            fibVar.E0(null, true);
        }
        return z;
    }

    @Override // ux7
    public final tad A0(View view, tad tadVar) {
        xo8 xo8Var = (xo8) this.a;
        nu5 g = tadVar.a.g(519);
        xo8Var.r = g;
        xo8Var.d.setPadding(g.a, g.b, g.c, g.d);
        xo8Var.c.requestLayout();
        return tad.b;
    }

    @Override // vnc
    public final void B() {
        mr6 mr6Var = (mr6) this.a;
        if (mr6Var.v1 != null) {
            mr6Var.Y0(0, 1);
        }
    }

    @Override // vnc
    public final void C() {
        x84 x84Var = ((mr6) this.a).Y;
        if (x84Var != null) {
            x84Var.a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
    
        if (r2 == 1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0040, code lost:
    
        if (r2 == 3) goto L18;
     */
    @Override // jx7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(Object obj) {
        Integer num = (Integer) obj;
        el4 el4Var = (el4) this.a;
        Handler handler = el4Var.B0;
        hw3 hw3Var = el4Var.C0;
        handler.removeCallbacks(hw3Var);
        int intValue = num.intValue();
        if (el4Var.G0 != null) {
            int i = el4Var.D0.w;
            Context n = el4Var.n();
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
                el4Var.G0.setImageDrawable(drawable);
                if ((i != 0 || intValue != 1) && ((i == 1 && intValue == 2) || (i == 2 && intValue == 1))) {
                    cl4.a(drawable);
                }
                el4Var.D0.w = intValue;
            }
        }
        int intValue2 = num.intValue();
        TextView textView = el4Var.H0;
        if (textView != null) {
            textView.setTextColor(intValue2 == 2 ? el4Var.E0 : el4Var.F0);
        }
        handler.postDelayed(hw3Var, 2000L);
    }

    @Override // e19
    public final void D() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // vka
    public final boolean E() {
        if (!pl.E3()) {
            return true;
        }
        ((nd5) this.a).X0().k(0L, 33, null, null, null, null);
        return true;
    }

    @Override // rk2
    public final void E1(View view, float f, float f2) {
        sn6 sn6Var = (sn6) this.a;
        sn6.n(view, f, f2);
        sn6Var.m(false, false, f);
        sn6Var.invalidate();
    }

    @Override // g03
    public final void F(d03 d03Var) {
        eq7 eq7Var = (eq7) this.a;
        eq7Var.t1 = true;
        String str = d03Var.c;
        eq7Var.D1.setText(str);
        eq7Var.B0(str, d03Var);
        eq7Var.t1 = false;
        pl.f3(new ob7(this, (byte) 9), 300L);
        eq7Var.F1.requestFocus();
        dq7 dq7Var = eq7Var.F1;
        dq7Var.setSelection(dq7Var.length());
    }

    @Override // de8
    public final void G() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((bs5) this.a).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // c69
    public final void H(d69 d69Var) {
        l69 l69Var = (l69) this.a;
        FrameLayout frameLayout = l69Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(d69Var);
        }
        if (l69Var.G == d69Var) {
            l69Var.G = null;
        }
        z69 z69Var = l69Var.d;
        if (z69Var != null) {
            z69Var.setScanHidden(false);
        }
    }

    @Override // nk8
    public final void J(e97 e97Var) {
        oz8 oz8Var = ((ProfileActivity) this.a).n0;
        if (oz8Var == null || !oz8Var.a) {
            return;
        }
        oz8Var.L.e(true, 0.0f);
        oz8Var.invalidate();
    }

    @Override // dh9
    public final void K() {
        fib fibVar = (fib) this.a;
        fibVar.x0.a.k();
        fibVar.X0.setViewHidden(false);
    }

    @Override // xi4
    public final boolean L() {
        return false;
    }

    @Override // xi4
    public final boolean M() {
        return !((ys6) this.a).p.r();
    }

    @Override // l38
    public final void N(float f) {
        ri8 ri8Var = (ri8) this.a;
        id8.e(ri8Var.J1).k(String.valueOf(u11.a.indexOf(ri8Var.Q0.getCurrentBrush())), f);
        rnb rnbVar = ri8Var.E1;
        rnbVar.c = f;
        ri8Var.w0(rnbVar, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026c, code lost:
    
        throw o48.a("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O(int i, int i2, bd3 bd3Var) {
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
        fq6 fq6Var = (fq6) this.a;
        skc skcVar = fq6Var.b;
        SparseArray sparseArray = fq6Var.c;
        l48 l48Var = fq6Var.m;
        l48 l48Var2 = fq6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (fq6Var.V == 2) {
                    eq6 eq6Var = (eq6) sparseArray.get(fq6Var.b0);
                    int i12 = fq6Var.e0;
                    l48 l48Var3 = fq6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(eq6Var.c)) {
                        bd3Var.l(i2, false);
                        return;
                    }
                    l48Var3.K(i2);
                    bd3Var.c(l48Var3.a, 0, i2, false);
                    if (fq6Var.f) {
                        return;
                    }
                    byte[] bArr = l48Var3.a;
                    byte[] bArr2 = im2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        l48Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                fq6Var.h(i);
                eq6 eq6Var2 = fq6Var.B;
                int i14 = eq6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    bd3Var.l(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                eq6Var2.P = bArr3;
                bd3Var.c(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                fq6Var.h(i);
                byte[] bArr4 = new byte[i2];
                fq6Var.B.k = bArr4;
                bd3Var.c(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                bd3Var.c(bArr5, 0, i2, false);
                fq6Var.h(i);
                fq6Var.B.l = new i9c(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(l48Var.a, (byte) 0);
                bd3Var.c(l48Var.a, 4 - i2, i2, false);
                l48Var.N(0);
                fq6Var.D = (int) l48Var.C();
                return;
            }
            if (i == 25506) {
                fq6Var.h(i);
                byte[] bArr6 = new byte[i2];
                fq6Var.B.m = bArr6;
                bd3Var.c(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw o48.a("Unexpected id: " + i, null);
            }
            fq6Var.h(i);
            byte[] bArr7 = new byte[i2];
            fq6Var.B.y = bArr7;
            bd3Var.c(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (fq6Var.V == 0) {
            fq6Var.b0 = (int) skcVar.e(bd3Var, false, true, 8);
            fq6Var.c0 = skcVar.b;
            fq6Var.X = -9223372036854775807L;
            fq6Var.V = (byte) 1;
            l48Var2.K(0);
        }
        eq6 eq6Var3 = (eq6) sparseArray.get(fq6Var.b0);
        if (eq6Var3 == null) {
            bd3Var.l(i2 - fq6Var.c0, false);
            fq6Var.V = (byte) 0;
            return;
        }
        eq6Var3.d0.getClass();
        if (fq6Var.V == 1) {
            fq6Var.n(bd3Var, 3);
            int i16 = (l48Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                fq6Var.Z = 1;
                int[] iArr2 = fq6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                fq6Var.a0 = iArr2;
                iArr2[0] = (i2 - fq6Var.c0) - 3;
            } else {
                fq6Var.n(bd3Var, 4);
                int i17 = (l48Var2.a[3] & rt7.d4) + 1;
                fq6Var.Z = i17;
                int[] iArr3 = fq6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                fq6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - fq6Var.c0) - 4;
                    int i19 = fq6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = fq6Var.Z - 1;
                        iArr = fq6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            fq6Var.n(bd3Var, i9);
                            int i23 = l48Var2.a[i22] & 255;
                            int[] iArr4 = fq6Var.a0;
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
                    iArr[i8] = tg4.f(i2, fq6Var.c0, i22, i21);
                } else {
                    if (i16 != 3) {
                        throw o48.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = fq6Var.Z - 1;
                        int[] iArr5 = fq6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = tg4.f(i2, fq6Var.c0, i26, i25);
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        fq6Var.n(bd3Var, i28);
                        if (l48Var2.a[i26] == 0) {
                            throw o48.a("No valid varint length mask found", null);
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
                            if ((l48Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                fq6Var.n(bd3Var, i7);
                                b2 = b3;
                                j = l48Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (l48Var2.a[i28] & 255);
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
                        int[] iArr6 = fq6Var.a0;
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
            byte[] bArr8 = l48Var2.a;
            fq6Var.W = fq6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + fq6Var.T;
            fq6Var.d0 = (eq6Var3.f == 1 || (i == 163 && (l48Var2.a[b] & 128) == 128)) ? 1 : i4;
            fq6Var.V = b;
            fq6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = fq6Var.Y;
                if (i32 >= fq6Var.Z) {
                    fq6Var.V = (byte) 0;
                    return;
                } else {
                    fq6Var.i(eq6Var3, ((fq6Var.Y * eq6Var3.g) / 1000) + fq6Var.W, fq6Var.d0, fq6Var.r(bd3Var, eq6Var3, fq6Var.a0[i32], false), 0);
                    fq6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = fq6Var.Y;
                if (i33 >= fq6Var.Z) {
                    return;
                }
                int[] iArr7 = fq6Var.a0;
                iArr7[i33] = fq6Var.r(bd3Var, eq6Var3, iArr7[i33], true);
                fq6Var.Y++;
            }
        }
    }

    public final o45 P() {
        w36 w36Var = (w36) this.a;
        n4f.j("no included points", !Double.isNaN(w36Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(w36Var.b, w36Var.d), new LatLng(w36Var.c, w36Var.e));
        o45 o45Var = new o45();
        o45Var.a = latLngBounds;
        return o45Var;
    }

    @Override // dh9
    public final void Q() {
        fib fibVar = (fib) this.a;
        if (fibVar.D0 != null) {
            fibVar.E0(null, true);
        }
        fibVar.X0.setViewHidden(true);
    }

    public final StringBuilder R() {
        y1 y1Var = (y1) this.a;
        if (!(y1Var instanceof i48)) {
            return null;
        }
        StringBuilder sb = ((i48) y1Var).b.b;
        if (sb.length() != 0) {
            return sb;
        }
        return null;
    }

    public final or3 S(do5 do5Var) {
        w36 w36Var = (w36) this.a;
        LatLng latLng = new LatLng(do5Var.a, do5Var.b);
        w36Var.getClass();
        double d = w36Var.b;
        double d2 = latLng.a;
        w36Var.b = Math.min(d, d2);
        w36Var.c = Math.max(w36Var.c, d2);
        boolean isNaN = Double.isNaN(w36Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            w36Var.d = d3;
            w36Var.e = d3;
            return this;
        }
        double d4 = w36Var.d;
        double d5 = w36Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                w36Var.d = d3;
                return this;
            }
            w36Var.e = d3;
        }
        return this;
    }

    public final void T(int i, long j) {
        fq6 fq6Var = (fq6) this.a;
        if (i == 136) {
            fq6Var.h(i);
            fq6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            fq6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            fq6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            fq6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (fq6Var.C) {
                return;
            }
            fq6Var.g(i);
            if (fq6Var.K == -1) {
                fq6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (fq6Var.C) {
                return;
            }
            fq6Var.g(i);
            if (fq6Var.J == -1) {
                fq6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw o48.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw o48.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            fq6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            fq6Var.h(i);
            fq6Var.B.e = j;
            return;
        }
        switch (i) {
            case rt7.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    fq6Var.h(i);
                    fq6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    fq6Var.h(i);
                    fq6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    fq6Var.h(i);
                    fq6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    fq6Var.h(i);
                    fq6Var.B.f = -1;
                    return;
                } else {
                    fq6Var.h(i);
                    fq6Var.B.f = 5;
                    return;
                }
            case rt7.h2 /* 152 */:
                fq6Var.k(i).d = j == 1;
                return;
            case rt7.k2 /* 155 */:
                fq6Var.X = fq6Var.p(j);
                return;
            case rt7.o2 /* 159 */:
                fq6Var.h(i);
                fq6Var.B.Q = (int) j;
                return;
            case rt7.F2 /* 176 */:
                fq6Var.h(i);
                fq6Var.B.o = (int) j;
                return;
            case rt7.I2 /* 179 */:
                if (fq6Var.C) {
                    return;
                }
                fq6Var.g(i);
                fq6Var.H = fq6Var.p(j);
                return;
            case rt7.P2 /* 186 */:
                fq6Var.h(i);
                fq6Var.B.p = (int) j;
                return;
            case rt7.r3 /* 215 */:
                fq6Var.h(i);
                fq6Var.B.d = (int) j;
                return;
            case 231:
                fq6Var.T = fq6Var.p(j);
                return;
            case 238:
                fq6Var.e0 = (int) j;
                return;
            case rt7.V3 /* 247 */:
                if (fq6Var.C) {
                    return;
                }
                fq6Var.g(i);
                fq6Var.I = (int) j;
                return;
            case rt7.Z3 /* 251 */:
                fq6Var.f0 = true;
                return;
            case 16871:
                fq6Var.h(i);
                fq6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw o48.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw o48.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw o48.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw o48.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw o48.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                fq6Var.E = j + fq6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                fq6Var.h(i);
                if (i3 == 0) {
                    fq6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    fq6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    fq6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        fq6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                fq6Var.h(i);
                fq6Var.B.r = (int) j;
                return;
            case 21682:
                fq6Var.h(i);
                fq6Var.B.t = (int) j;
                return;
            case 21690:
                fq6Var.h(i);
                fq6Var.B.s = (int) j;
                return;
            case 21930:
                fq6Var.h(i);
                fq6Var.B.a0 = j == 1;
                return;
            case 21938:
                fq6Var.h(i);
                fq6Var.B.q = (int) j;
                return;
            case 21998:
                fq6Var.h(i);
                fq6Var.B.h = (int) j;
                return;
            case 22186:
                fq6Var.h(i);
                fq6Var.B.U = j;
                return;
            case 22203:
                fq6Var.h(i);
                fq6Var.B.V = j;
                return;
            case 25188:
                fq6Var.h(i);
                fq6Var.B.R = (int) j;
                return;
            case 30114:
                fq6Var.g0 = j;
                return;
            case 30321:
                fq6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    fq6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    fq6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    fq6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        fq6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                fq6Var.h(i);
                fq6Var.B.g = (int) j;
                return;
            case 2807729:
                fq6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        fq6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            fq6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                fq6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        fq6Var.h(i);
                        int g = sn2.g((int) j);
                        if (g != -1) {
                            fq6Var.B.B = g;
                            return;
                        }
                        return;
                    case 21947:
                        fq6Var.h(i);
                        int f = sn2.f((int) j);
                        if (f != -1) {
                            fq6Var.B.A = f;
                            return;
                        }
                        return;
                    case 21948:
                        fq6Var.h(i);
                        fq6Var.B.D = (int) j;
                        return;
                    case 21949:
                        fq6Var.h(i);
                        fq6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    public final void U(rl6 rl6Var) {
        cm6 cm6Var = (cm6) this.a;
        boolean z = true;
        cm6Var.O = true;
        dm6 dm6Var = cm6Var.h0;
        dm6Var.K = false;
        dm6Var.B1(0, false);
        if (pl.N1()) {
            boolean z2 = dm6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = dm6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || dm6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || dm6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            zl6 zl6Var = cm6Var.a;
            if (zl6Var != null && "888".equals(zl6Var.getText())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (dm6Var.w) {
                dm6Var.r.clear();
                if (!z2) {
                    dm6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    dm6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    dm6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    dm6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!dm6Var.r.isEmpty()) {
                    SharedPreferences e1 = kh7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !dm6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !dm6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            dm6Var.getParentActivity().requestPermissions((String[]) dm6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            ef4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dm6Var.getParentActivity());
                    alertDialog$Builder.j(ag6.M0(2131751728, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    qd qdVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        qdVar.U = ag6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        qdVar.U = ag6.M0(2131754260, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        qdVar.U = ag6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = lvb.L5;
                    alertDialog$Builder.l(i2, 46, lvb.w0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    dm6Var.h = dm6Var.showDialog(qdVar);
                    cm6Var.O = true;
                    return;
                }
            }
            z = true;
        }
        bm6 bm6Var = new bm6((byte) 0, this, rl6Var);
        int i4 = rl6.G;
        rl6Var.h.f(z, z);
        pl.f3(bm6Var, 400L);
    }

    public final void V(Exception exc) {
        p pVar = (p) this.a;
        if (pVar.R0) {
            return;
        }
        pVar.N0(true, false);
        pVar.J0(false);
        if ((exc instanceof f1) || (exc instanceof g1)) {
            rj.t0(ag6.M0(2131747078, null), pVar);
        } else {
            rj.t0(exc.getMessage(), pVar);
        }
    }

    public final void W(long j, int i, long j2) {
        fq6 fq6Var = (fq6) this.a;
        fq6Var.q0.getClass();
        if (i == 128) {
            fq6Var.k(i).h = null;
            fq6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            fq6Var.f0 = false;
            fq6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            eq6 eq6Var = new eq6();
            eq6Var.o = -1;
            eq6Var.p = -1;
            eq6Var.q = -1;
            eq6Var.r = -1;
            eq6Var.s = -1;
            eq6Var.t = 0;
            eq6Var.u = -1;
            eq6Var.v = 0.0f;
            eq6Var.w = 0.0f;
            eq6Var.x = 0.0f;
            eq6Var.y = null;
            eq6Var.z = -1;
            eq6Var.A = -1;
            eq6Var.B = -1;
            eq6Var.C = -1;
            eq6Var.D = 1000;
            eq6Var.E = rt7.d3;
            eq6Var.F = -1.0f;
            eq6Var.G = -1.0f;
            eq6Var.H = -1.0f;
            eq6Var.I = -1.0f;
            eq6Var.J = -1.0f;
            eq6Var.K = -1.0f;
            eq6Var.L = -1.0f;
            eq6Var.M = -1.0f;
            eq6Var.N = -1.0f;
            eq6Var.O = -1.0f;
            eq6Var.Q = 1;
            eq6Var.R = -1;
            eq6Var.S = -1;
            eq6Var.T = 8000;
            eq6Var.U = 0L;
            eq6Var.V = 0L;
            eq6Var.X = false;
            eq6Var.b0 = true;
            eq6Var.c0 = "eng";
            fq6Var.B = eq6Var;
            eq6Var.a = fq6Var.y;
            return;
        }
        if (i == 187) {
            if (fq6Var.C) {
                return;
            }
            fq6Var.g(i);
            fq6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            fq6Var.D = -1;
            fq6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            fq6Var.h(i);
            fq6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = fq6Var.u;
            if (j3 != -1 && j3 != j) {
                throw o48.a("Multiple Segment elements not supported", null);
            }
            fq6Var.u = j;
            fq6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (fq6Var.C) {
                return;
            }
            fq6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (fq6Var.P == -1 || fq6Var.S) {
                fq6Var.m();
                return;
            } else {
                fq6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            bq6 bq6Var = new bq6();
            bq6Var.b = -9223372036854775807L;
            bq6Var.c = -9223372036854775807L;
            fq6Var.A = bq6Var;
            return;
        }
        if (i != 183 || fq6Var.C) {
            return;
        }
        fq6Var.g(i);
        fq6Var.I = -1;
        fq6Var.J = -1L;
        fq6Var.K = -1L;
    }

    @Override // rk2
    public final boolean W0(float f, float f2) {
        sn6 sn6Var = (sn6) this.a;
        View view = null;
        sn6Var.P = null;
        int childCount = sn6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = sn6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || sn6Var.Q.contains(view)) ? false : true;
    }

    public final void X(int i, String str) {
        fq6 fq6Var = (fq6) this.a;
        if (i == 133) {
            fq6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            fq6Var.h(i);
            fq6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                fq6Var.y = str.equals("webm");
                return;
            }
            throw o48.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            fq6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            fq6Var.h(i);
            fq6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            fq6Var.h(i);
            fq6Var.B.c0 = str;
        }
    }

    @Override // rk2
    public final boolean Y0(View view, float f, float f2) {
        sn6 sn6Var = (sn6) this.a;
        sn6.n(view, f, f2);
        pl.r(sn6Var.I);
        sn6Var.setSkipDrawSelector(true);
        sn6Var.m(true, false, f);
        sn6Var.invalidate();
        sn6Var.R.a(true, true);
        return true;
    }

    @Override // rk2
    public final boolean Z1() {
        return true;
    }

    @Override // s1a
    public final void a(float f) {
        ag8 ag8Var = (ag8) this.a;
        zf8[] zf8VarArr = ag8Var.n;
        if (f != 1.0f || zf8VarArr[1].getVisibility() == 0) {
            if (ag8Var.w) {
                zf8VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                zf8VarArr[1].setTranslationX(zf8VarArr[0].getMeasuredWidth() - (f * zf8VarArr[0].getMeasuredWidth()));
            } else {
                zf8VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                zf8VarArr[1].setTranslationX((f * zf8VarArr[0].getMeasuredWidth()) - zf8VarArr[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                zf8 zf8Var = zf8VarArr[0];
                zf8VarArr[0] = zf8VarArr[1];
                zf8VarArr[1] = zf8Var;
                zf8Var.setVisibility(8);
            }
        }
    }

    @Override // s1a
    public final void c(int i, boolean z) {
        ag8 ag8Var = (ag8) this.a;
        zf8[] zf8VarArr = ag8Var.n;
        if (zf8VarArr[0].e == i) {
            return;
        }
        ag8Var.e = i == ag8Var.h.getFirstTabId();
        zf8 zf8Var = zf8VarArr[1];
        zf8Var.e = i;
        zf8Var.setVisibility(0);
        ag8Var.o0(true);
        ag8Var.w = z;
        s7 s7Var = ag8Var.c;
        if (i == 0) {
            s7Var.setSearchFieldHint(ag6.M0(2131745433, null));
        } else {
            s7Var.setSearchFieldHint(ag6.M0(2131745436, null));
        }
    }

    @Override // tq4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.a;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // qf8
    public final boolean d() {
        return true;
    }

    @Override // rk2
    public final boolean e0() {
        return false;
    }

    @Override // e19
    public final void f(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.a).setResultCode(i);
    }

    @Override // l38
    public final float get() {
        ri8 ri8Var = (ri8) this.a;
        u11 currentBrush = ri8Var.Q0.getCurrentBrush();
        int i = ri8Var.J1;
        return currentBrush == null ? id8.e(i).i : id8.e(i).f(String.valueOf(u11.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // xi4
    public final float getBlurAngle() {
        return ((ys6) this.a).t;
    }

    @Override // xi4
    public final float getBlurExcludeBlurSize() {
        return ((ys6) this.a).s;
    }

    @Override // xi4
    public final PointF getBlurExcludePoint() {
        return ((ys6) this.a).r;
    }

    @Override // xi4
    public final float getBlurExcludeSize() {
        return ((ys6) this.a).q;
    }

    @Override // xi4
    public final int getBlurType() {
        return ((ys6) this.a).n;
    }

    @Override // m5a
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // xi4
    public final float getContrastValue() {
        return a10.B(((ys6) this.a).d, 100.0f, 0.3f, 1.0f);
    }

    @Override // xi4
    public final float getEnhanceValue() {
        return ((ys6) this.a).a / 100.0f;
    }

    @Override // xi4
    public final float getExposureValue() {
        return ((ys6) this.a).c / 100.0f;
    }

    @Override // xi4
    public final float getFadeValue() {
        return ((ys6) this.a).g / 100.0f;
    }

    @Override // xi4
    public final float getGrainValue() {
        return (((ys6) this.a).m / 100.0f) * 0.04f;
    }

    @Override // xi4
    public final float getHighlightsValue() {
        return a10.z(((ys6) this.a).j, 0.75f, 100.0f, 100.0f);
    }

    @Override // rk2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // xi4
    public final float getSaturationValue() {
        float f = ((ys6) this.a).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override // xi4
    public final float getShadowsValue() {
        return a10.z(((ys6) this.a).k, 0.55f, 100.0f, 100.0f);
    }

    @Override // xi4
    public final float getSharpenValue() {
        return a10.B(((ys6) this.a).o, 100.0f, 0.6f, 0.11f);
    }

    @Override // xi4
    public final float getSoftenSkinValue() {
        return ((ys6) this.a).b / 100.0f;
    }

    @Override // xi4
    public final int getTintHighlightsColor() {
        return ((ys6) this.a).i;
    }

    @Override // xi4
    public final float getTintHighlightsIntensityValue() {
        return ((ys6) this.a).i == 0 ? 0.0f : 0.5f;
    }

    @Override // xi4
    public final int getTintShadowsColor() {
        return ((ys6) this.a).h;
    }

    @Override // xi4
    public final float getTintShadowsIntensityValue() {
        return ((ys6) this.a).h == 0 ? 0.0f : 0.5f;
    }

    @Override // xi4
    public final float getVignetteValue() {
        return ((ys6) this.a).l / 100.0f;
    }

    @Override // xi4
    public final float getWarmthValue() {
        return ((ys6) this.a).e / 100.0f;
    }

    @Override // qf8
    public final void h() {
        ee8 ee8Var = (ee8) this.a;
        int size = ee8Var.b.size();
        tb tbVar = ee8Var.T;
        if (size != 0) {
            tbVar.invalidate();
            ee8Var.b0(true);
        } else {
            tbVar.setPivotX(0.0f);
            ee8Var.T.setPivotY(0.0f);
            ee8Var.b0(false);
        }
    }

    @Override // de8
    public final void i(ArrayList arrayList) {
        ((bs5) this.a).e(arrayList, false);
    }

    @Override // m5a
    public final int i0() {
        return 0;
    }

    @Override // rk2
    public final void j(View view, float f, float f2) {
        sn6 sn6Var = (sn6) this.a;
        sn6.n(view, f, f2);
        sn6Var.m(false, true, f);
        pl.f3(sn6Var.I, 450L);
        View view2 = sn6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        sn6Var.P = null;
        sn6Var.invalidate();
        sn6Var.R.a(false, true);
    }

    @Override // s9
    public final void k(Object obj) {
        r9 r9Var = (r9) obj;
        lt4 lt4Var = (lt4) this.a;
        ht4 ht4Var = (ht4) lt4Var.F.pollLast();
        if (ht4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = ht4Var.a;
        int i = ht4Var.b;
        is4 q = lt4Var.c.q(str);
        if (q != null) {
            q.x(i, r9Var.a, r9Var.b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // qf8
    public final void l(Editable editable) {
        ee8 ee8Var = (ee8) this.a;
        pw3 pw3Var = ee8Var.P;
        ee8Var.a = editable;
        pw3Var.setText(editable);
    }

    @Override // m5a
    public final void n(boolean z, float f) {
        xc6 xc6Var = (xc6) this.a;
        zc6 zc6Var = xc6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != rc6.c()) {
            rc6.g = p1f.b(round, 0, 100);
            rc6.k();
            rc6.d(false);
            zc6Var.d0();
            ArrayList arrayList = zc6Var.s;
            if (arrayList.isEmpty()) {
                zc6Var.c0();
            } else if (arrayList.size() >= 2) {
                arrayList.set(1, new tc6(2, 0, 0, 0, rc6.c() <= 0 ? ag6.M0(2131748614, null) : rc6.c() >= 100 ? ag6.M0(2131748613, null) : ag6.a0(null, null, 2131748615, String.format("%d%%", Integer.valueOf(rc6.c())))));
                zc6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    xc6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // vnc
    public final void onFirstFrameRendered() {
        mr6 mr6Var = (mr6) this.a;
        Surface surface = mr6Var.v1;
        if (surface != null) {
            mr6Var.c1.x(surface);
            mr6Var.y1 = true;
        }
    }

    @Override // zmc
    public final void onStateChanged(boolean z, int i) {
        dt8 dt8Var = (dt8) this.a;
        bnc bncVar = dt8Var.y;
        if (bncVar == null) {
            return;
        }
        boolean c0 = bncVar.c0();
        bt8 bt8Var = dt8Var.N;
        if (c0) {
            pl.e3(bt8Var);
        } else {
            pl.r(bt8Var);
        }
    }

    @Override // zmc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // zmc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        gw9 gw9Var = ((dt8) this.a).x;
        if (gw9Var != null) {
            float f2 = i / i2;
            if (Math.abs(gw9Var.A0 - f2) >= 1.0E-4f) {
                gw9Var.A0 = f2;
                gw9Var.requestLayout();
            }
        }
    }

    @Override // nk8
    public final void q(e97 e97Var) {
        ProfileActivity profileActivity = (ProfileActivity) this.a;
        profileActivity.a.M0(true);
        wx8 wx8Var = profileActivity.O;
        if (wx8Var != null && wx8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().M0(true);
        }
        profileActivity.d1.setBackgroundColor(mo2.f(0.1f, profileActivity.Y1(profileActivity.Z4.f), lvb.v0(lvb.a7, profileActivity.A0)));
    }

    @Override // qf8
    public final void r(int i, boolean z, boolean z2) {
        ee8 ee8Var = (ee8) this.a;
        ee8Var.removeSelfFromStack();
        if (z) {
            return;
        }
        ee8Var.a0(ee8Var.b, ee8Var.c, z2, i);
    }

    @Override // rk2
    public final void s(View view, float f, float f2) {
        sn6 sn6Var = (sn6) this.a;
        sn6.n(view, f, f2);
        sn6Var.m(false, true, f);
        pl.f3(sn6Var.I, 450L);
        sn6Var.P = null;
        sn6Var.invalidate();
        sn6Var.R.a(false, true);
    }

    @Override // dh9
    public final void t() {
        tb tbVar = ((fib) this.a).J0;
        if (tbVar != null) {
            tbVar.invalidate();
        }
    }

    @Override // xi4
    public final ByteBuffer u() {
        ys6 ys6Var = (ys6) this.a;
        ys6Var.p.c();
        return (ByteBuffer) ys6Var.p.f;
    }

    @Override // dh9
    public final void v() {
        fib fibVar = (fib) this.a;
        if (fibVar.W0) {
            fibVar.W0 = false;
        } else {
            fibVar.e1.b(1);
            fibVar.s((u11) u11.a.get(0));
        }
    }

    @Override // nk8
    public final TextureView w() {
        return null;
    }

    @Override // s1a
    public final boolean x0(int i, View view) {
        return false;
    }

    @Override // tq4
    public final Cursor y(Uri uri, String[] strArr, String[] strArr2) {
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

    @Override // c69
    public final void z(String str) {
        l69 l69Var = (l69) this.a;
        if (l69Var.getParentActivity() != null) {
            l11.u(l69Var.getParentActivity(), str);
        }
    }

    @Override // zmc
    public final void onRenderedFirstFrame() {
    }

    public /* synthetic */ or3(Object obj) {
        this.a = obj;
    }

    @Override // s1a
    public final void e() {
    }

    @Override // dh9
    public final void g() {
    }

    @Override // vka
    public final void o() {
    }

    @Override // qf8
    public final void p() {
    }

    @Override // rk2
    public final void p0() {
    }

    @Override // rk2
    public final void w0() {
    }

    @Override // m5a
    public final void x() {
    }

    @Override // vnc
    public final void b(ync yncVar) {
    }

    @Override // zmc
    public final void onRenderedFirstFrame(ck ckVar) {
    }

    @Override // zmc
    public final void onSeekFinished(ck ckVar) {
    }

    @Override // zmc
    public final void onSeekStarted(ck ckVar) {
    }

    @Override // zmc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // rk2
    public final void I(float f, float f2) {
    }

    @Override // rk2
    public final void m(float f, float f2) {
    }

    @Override // zmc
    public final void onError(bnc bncVar, Exception exc) {
    }

    @Override // l39
    public final Object get() {
        return new z64((m39) ((ru5) this.a).a);
    }
}
