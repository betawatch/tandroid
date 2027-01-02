// default package

import android.content.ComponentName;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.TextView;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import j$.util.Objects;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class se3 implements uu9, yg8, my8, cea, hmf, gl5, v80, n7a, ia8, e76, s08, ni2, iv9, ot3 {
    public final /* synthetic */ byte a;
    public Object b;

    public se3(String str, Charset charset) {
        int i;
        this.a = (byte) 27;
        nt3 nt3Var = new nt3(str, charset);
        int i2 = 0;
        int i3 = -1;
        if (!str.isEmpty()) {
            CharsetEncoder[] charsetEncoderArr = nt3Var.a;
            if (charsetEncoderArr.length != 1) {
                int length = str.length();
                dh7[][] dh7VarArr = (dh7[][]) Array.newInstance((Class<?>) dh7.class, length + 1, charsetEncoderArr.length);
                P(str, nt3Var, dh7VarArr, 0, null);
                for (int i4 = 1; i4 <= length; i4++) {
                    for (int i5 = 0; i5 < charsetEncoderArr.length; i5++) {
                        dh7 dh7Var = dh7VarArr[i4][i5];
                        if (dh7Var != null && i4 < length) {
                            P(str, nt3Var, dh7VarArr, i4, dh7Var);
                        }
                    }
                    for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                        dh7VarArr[i4 - 1][i6] = null;
                    }
                }
                int i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
                    dh7 dh7Var2 = dh7VarArr[length][i8];
                    if (dh7Var2 != null && (i = dh7Var2.f) < i7) {
                        i3 = i8;
                        i7 = i;
                    }
                }
                if (i3 < 0) {
                    fce.b(tm6.p("Failed to encode \"", str, "\""));
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                dh7 dh7Var3 = dh7VarArr[length][i3];
                while (dh7Var3 != null) {
                    dh7 dh7Var4 = dh7Var3.e;
                    int i9 = dh7Var3.d;
                    if (dh7Var3.c) {
                        arrayList.add(0, 1000);
                    } else {
                        byte b = dh7Var3.b;
                        int i10 = dh7Var3.a;
                        byte[] bytes = b == 2 ? str.substring(i10, i10 + 2).getBytes(charsetEncoderArr[i9].charset()) : String.valueOf(str.charAt(i10)).getBytes(charsetEncoderArr[i9].charset());
                        for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                            arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                        }
                    }
                    if ((dh7Var4 == null ? 0 : dh7Var4.d) != i9) {
                        arrayList.add(0, Integer.valueOf(zk1.a(charsetEncoderArr[i9].charset()).a[0] + 256));
                    }
                    dh7Var3 = dh7Var4;
                }
                int size = arrayList.size();
                int[] iArr = new int[size];
                while (i2 < size) {
                    iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
                    i2++;
                }
                this.b = iArr;
                return;
            }
        }
        this.b = new int[str.length()];
        while (i2 < ((int[]) this.b).length) {
            char charAt = str.charAt(i2);
            int[] iArr2 = (int[]) this.b;
            if (charAt == 65535) {
                charAt = 1000;
            }
            iArr2[i2] = charAt;
            i2++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void P(String str, nt3 nt3Var, dh7[][] dh7VarArr, int i, dh7 dh7Var) {
        dh7 dh7Var2;
        dh7 dh7Var3;
        int i2 = i;
        CharsetEncoder[] charsetEncoderArr = nt3Var.a;
        char charAt = str.charAt(i2);
        String substring = nt3.c(i2, str) ? str.substring(i2, i2 + 2) : null;
        int i3 = nt3Var.b;
        int length = charsetEncoderArr.length;
        if (i3 < 0 || (substring == null ? !(charAt == 65535 || nt3.b(charsetEncoderArr[i3], charAt)) : !nt3Var.a(i3, substring))) {
            i3 = 0;
        } else {
            length = i3 + 1;
        }
        int i4 = length;
        int i5 = i3;
        while (i5 < i4) {
            if (substring != null) {
                if (!nt3Var.a(i5, substring)) {
                    i5++;
                    i2 = i;
                }
                int i6 = substring == null ? 2 : 1;
                dh7Var2 = new dh7(str, i2, i6, nt3Var, i5, dh7Var);
                dh7[] dh7VarArr2 = dh7VarArr[i2 + i6];
                int i7 = dh7Var2.d;
                dh7Var3 = dh7VarArr2[i7];
                if (dh7Var3 != null || dh7Var3.f > dh7Var2.f) {
                    dh7VarArr2[i7] = dh7Var2;
                }
                i5++;
                i2 = i;
            } else {
                if (charAt != 65535 && !nt3.b(charsetEncoderArr[i5], charAt)) {
                    i5++;
                    i2 = i;
                }
                int i62 = substring == null ? 2 : 1;
                dh7Var2 = new dh7(str, i2, i62, nt3Var, i5, dh7Var);
                dh7[] dh7VarArr22 = dh7VarArr[i2 + i62];
                int i72 = dh7Var2.d;
                dh7Var3 = dh7VarArr22[i72];
                if (dh7Var3 != null) {
                }
                dh7VarArr22[i72] = dh7Var2;
                i5++;
                i2 = i;
            }
        }
    }

    public static CharSequence w0(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    @Override // cea
    public final void A(String str, boolean z) {
        oh4 oh4Var = ((mh4) this.b).w;
        if (!z) {
            SpannableStringBuilder[] spannableStringBuilderArr = oh4.w0;
            oh4Var.g(str);
            return;
        }
        ny0 j = qm8.j(oh4Var.O, false, 1, null);
        j.R = str;
        j.S = false;
        CharSequence[] charSequenceArr = {md6.M0(2131747349, null), md6.M0(2131751690, null)};
        bj bjVar = new bj((Object) this, (Object) str, (byte) 5);
        j.O = charSequenceArr;
        j.N = bjVar;
        oh4Var.P.showDialog(j);
    }

    @Override // ni2
    public final void B(View view, float f, float f2) {
        el6 el6Var = (el6) this.b;
        el6.n(view, f, f2);
        el6Var.m(false, true, f);
        pm.i3(el6Var.L, 450L);
        el6Var.S = null;
        el6Var.invalidate();
        el6Var.U.a(false, true);
    }

    @Override // yg8
    public final void C(Rect rect) {
        rect.setEmpty();
    }

    @Override // yg8
    public final View D(LaunchActivity launchActivity) {
        return null;
    }

    @Override // ni2
    public final boolean D1(float f, float f2) {
        el6 el6Var = (el6) this.b;
        View view = null;
        el6Var.S = null;
        int childCount = el6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = el6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || el6Var.T.contains(view)) ? false : true;
    }

    @Override // yg8
    public final boolean F() {
        return false;
    }

    @Override // yg8
    public final View H() {
        return ((ew3) this.b).M1;
    }

    @Override // cea
    public final void I(xcd xcdVar, n57 n57Var) {
        oh4 oh4Var = ((mh4) this.b).w;
        SpannableStringBuilder[] spannableStringBuilderArr = oh4.w0;
        ew3.E0(oh4Var.P, n57Var, oh4Var.k0, xcdVar.site_name, xcdVar.description, xcdVar.url, xcdVar.embed_url, xcdVar.embed_width, xcdVar.embed_height, -1, false);
    }

    @Override // ni2
    public final boolean I1(View view, float f, float f2) {
        el6 el6Var = (el6) this.b;
        el6.n(view, f, f2);
        pm.r(el6Var.L);
        el6Var.setSkipDrawSelector(true);
        el6Var.m(true, false, f);
        el6Var.invalidate();
        el6Var.U.a(true, true);
        return true;
    }

    @Override // iv9
    public final xj6 J0() {
        return null;
    }

    @Override // yg8
    public final boolean K() {
        return false;
    }

    @Override // iv9
    public final void L2(ArrayList arrayList) {
        u27 u27Var = (u27) this.b;
        String str = u27Var.d0;
        if (str != null) {
            u27Var.U(str, u27Var.g0, u27Var.h0, u27Var.f0, u27Var.e0);
        }
    }

    @Override // yg8
    public final int M() {
        return 0;
    }

    @Override // e76
    public final void N(cvb cvbVar, TLObject tLObject) {
        int i;
        pk6 pk6Var = ((ju5) ((kg4) this.b).a).c.c2;
        if (pk6Var != null) {
            rib ribVar = new rib();
            sjb sjbVar = new sjb();
            sjbVar.new_invite = cvbVar;
            sjbVar.prev_invite = cvbVar;
            ribVar.action = sjbVar;
            ribVar.date = (int) (System.currentTimeMillis() / 1000);
            pg1 pg1Var = (pg1) pk6Var.b;
            ribVar.user_id = yhf.h(pg1Var.getAccountInstance().a).n;
            i = ((e) pg1Var).currentAccount;
            if (new n57(i, ribVar, pg1Var.s0, pg1Var.r0, pg1Var.f, pg1Var.X, true).U != s92.y) {
                pg1Var.W0();
                pg1Var.I.f();
                pg1Var.g1();
            }
        }
    }

    @Override // ni2
    public final boolean N2() {
        return true;
    }

    @Override // yg8
    public final int Q() {
        return ((ew3) this.b).N1;
    }

    @Override // yg8
    public final boolean S() {
        return false;
    }

    @Override // yg8
    public final boolean T() {
        return false;
    }

    public final void U(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(w0(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.b);
                    sb.append(w0(it.next()));
                }
            }
        } catch (IOException e) {
            ig7.j(e);
        }
    }

    @Override // yg8
    public final ti8 V() {
        return null;
    }

    @Override // yg8
    public final boolean W() {
        return false;
    }

    @Override // yg8
    public final void X() {
        ew3 ew3Var = (ew3) this.b;
        ew3Var.L1 = null;
        ew3Var.A0();
    }

    @Override // iv9
    public final boolean X1(int i) {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026b, code lost:
    
        throw u18.a("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(int i, int i2, ab3 ab3Var) {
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
        wn6 wn6Var = (wn6) this.b;
        kkf kkfVar = wn6Var.b;
        SparseArray sparseArray = wn6Var.c;
        r18 r18Var = wn6Var.m;
        r18 r18Var2 = wn6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (wn6Var.V == 2) {
                    vn6 vn6Var = (vn6) sparseArray.get(wn6Var.b0);
                    int i12 = wn6Var.e0;
                    r18 r18Var3 = wn6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(vn6Var.c)) {
                        ab3Var.h(i2, false);
                        return;
                    }
                    r18Var3.K(i2);
                    ab3Var.f(r18Var3.a, 0, i2, false);
                    if (wn6Var.f) {
                        return;
                    }
                    byte[] bArr = r18Var3.a;
                    byte[] bArr2 = dk2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        r18Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                wn6Var.h(i);
                vn6 vn6Var2 = wn6Var.B;
                int i14 = vn6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    ab3Var.h(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                vn6Var2.P = bArr3;
                ab3Var.f(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                wn6Var.h(i);
                byte[] bArr4 = new byte[i2];
                wn6Var.B.k = bArr4;
                ab3Var.f(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                ab3Var.f(bArr5, 0, i2, false);
                wn6Var.h(i);
                wn6Var.B.l = new o8f(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(r18Var.a, (byte) 0);
                ab3Var.f(r18Var.a, 4 - i2, i2, false);
                r18Var.N(0);
                wn6Var.D = (int) r18Var.C();
                return;
            }
            if (i == 25506) {
                wn6Var.h(i);
                byte[] bArr6 = new byte[i2];
                wn6Var.B.m = bArr6;
                ab3Var.f(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw u18.a("Unexpected id: " + i, null);
            }
            wn6Var.h(i);
            byte[] bArr7 = new byte[i2];
            wn6Var.B.y = bArr7;
            ab3Var.f(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (wn6Var.V == 0) {
            wn6Var.b0 = (int) kkfVar.e(ab3Var, false, true, 8);
            wn6Var.c0 = kkfVar.b;
            wn6Var.X = -9223372036854775807L;
            wn6Var.V = (byte) 1;
            r18Var2.K(0);
        }
        vn6 vn6Var3 = (vn6) sparseArray.get(wn6Var.b0);
        if (vn6Var3 == null) {
            ab3Var.h(i2 - wn6Var.c0, false);
            wn6Var.V = (byte) 0;
            return;
        }
        vn6Var3.d0.getClass();
        if (wn6Var.V == 1) {
            wn6Var.n(ab3Var, 3);
            int i16 = (r18Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                wn6Var.Z = 1;
                int[] iArr2 = wn6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                wn6Var.a0 = iArr2;
                iArr2[0] = (i2 - wn6Var.c0) - 3;
            } else {
                wn6Var.n(ab3Var, 4);
                int i17 = (r18Var2.a[3] & jq7.d4) + 1;
                wn6Var.Z = i17;
                int[] iArr3 = wn6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                wn6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - wn6Var.c0) - 4;
                    int i19 = wn6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = wn6Var.Z - 1;
                        iArr = wn6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            wn6Var.n(ab3Var, i9);
                            int i23 = r18Var2.a[i22] & 255;
                            int[] iArr4 = wn6Var.a0;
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
                    iArr[i8] = ((i2 - wn6Var.c0) - i22) - i21;
                } else {
                    if (i16 != 3) {
                        throw u18.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = wn6Var.Z - 1;
                        int[] iArr5 = wn6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = ((i2 - wn6Var.c0) - i26) - i25;
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        wn6Var.n(ab3Var, i28);
                        if (r18Var2.a[i26] == 0) {
                            throw u18.a("No valid varint length mask found", null);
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
                            if ((r18Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                wn6Var.n(ab3Var, i7);
                                b2 = b3;
                                j = r18Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (r18Var2.a[i28] & 255);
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
                        int[] iArr6 = wn6Var.a0;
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
            byte[] bArr8 = r18Var2.a;
            wn6Var.W = wn6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + wn6Var.T;
            wn6Var.d0 = (vn6Var3.f == 1 || (i == 163 && (r18Var2.a[b] & 128) == 128)) ? 1 : i4;
            wn6Var.V = b;
            wn6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = wn6Var.Y;
                if (i32 >= wn6Var.Z) {
                    wn6Var.V = (byte) 0;
                    return;
                } else {
                    wn6Var.i(vn6Var3, ((wn6Var.Y * vn6Var3.g) / 1000) + wn6Var.W, wn6Var.d0, wn6Var.r(ab3Var, vn6Var3, wn6Var.a0[i32], false), 0);
                    wn6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = wn6Var.Y;
                if (i33 >= wn6Var.Z) {
                    return;
                }
                int[] iArr7 = wn6Var.a0;
                iArr7[i33] = wn6Var.r(ab3Var, vn6Var3, iArr7[i33], true);
                wn6Var.Y++;
            }
        }
    }

    @Override // yg8
    public final void b() {
        i7g i7gVar = ((ew3) this.b).l1;
        if (i7gVar == null || !i7gVar.x) {
            return;
        }
        i7gVar.a.f0();
        i7gVar.n();
        i7gVar.j0.d(true, true);
    }

    @Override // cea
    public final boolean c() {
        return !((mh4) this.b).w.s0.r();
    }

    public final r35 c0() {
        b16 b16Var = (b16) this.b;
        c7i.j("no included points", !Double.isNaN(b16Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(b16Var.b, b16Var.d), new LatLng(b16Var.c, b16Var.e));
        r35 r35Var = new r35();
        r35Var.a = latLngBounds;
        return r35Var;
    }

    @Override // ot3
    public final char charAt(int i) {
        int[] iArr = (int[]) this.b;
        if (i < 0 || i >= iArr.length) {
            cp3.d(String.valueOf(i));
            return (char) 0;
        }
        if (o(i)) {
            ld6.l(vd4.q(i, "value at ", " is not a character but an ECI"));
            return (char) 0;
        }
        if (i < 0 || i >= iArr.length) {
            cp3.d(String.valueOf(i));
            return (char) 0;
        }
        int i2 = iArr[i];
        if (i2 == 1000) {
            return (char) 65535;
        }
        return (char) i2;
    }

    @Override // ot3
    public final int d(int i) {
        int[] iArr = (int[]) this.b;
        if (i < 0 || i >= iArr.length) {
            cp3.d(String.valueOf(i));
            return 0;
        }
        if (o(i)) {
            return iArr[i] - 256;
        }
        ld6.l(vd4.q(i, "value at ", " is not an ECI but a character"));
        return 0;
    }

    public final StringBuilder d0() {
        x1 x1Var = (x1) this.b;
        if (!(x1Var instanceof o18)) {
            return null;
        }
        StringBuilder sb = ((o18) x1Var).b.b;
        if (sb.length() != 0) {
            return sb;
        }
        return null;
    }

    @Override // v80
    public final void dismiss() {
        ((ue5) this.b).closeOpenMenuOverlay(true);
    }

    @Override // uu9
    public final void e(float f) {
        rg3 rg3Var = (rg3) this.b;
        qg3[] qg3VarArr = rg3Var.f;
        if (f != 1.0f || qg3VarArr[1].getVisibility() == 0) {
            if (rg3Var.r) {
                qg3VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                qg3VarArr[1].setTranslationX(qg3VarArr[0].getMeasuredWidth() - (f * qg3VarArr[0].getMeasuredWidth()));
            } else {
                qg3VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                qg3VarArr[1].setTranslationX((f * qg3VarArr[0].getMeasuredWidth()) - qg3VarArr[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                qg3 qg3Var = qg3VarArr[0];
                qg3VarArr[0] = qg3VarArr[1];
                qg3VarArr[1] = qg3Var;
                qg3Var.setVisibility(8);
            }
        }
    }

    @Override // yg8
    public final void e0() {
        ((ew3) this.b).B0();
    }

    @Override // yg8
    public final int f0() {
        return ((ew3) this.b).O1;
    }

    @Override // uu9
    public final void g(int i, boolean z) {
        rg3 rg3Var = (rg3) this.b;
        qg3[] qg3VarArr = rg3Var.f;
        if (qg3VarArr[0].f == i) {
            return;
        }
        rg3Var.x = i == rg3Var.e.getFirstTabId();
        qg3 qg3Var = qg3VarArr[1];
        qg3Var.f = i;
        qg3Var.setVisibility(0);
        rg3Var.z0(true);
        rg3Var.r = z;
    }

    @Override // yg8
    public final ko9 g0() {
        return null;
    }

    @Override // s08
    public final float get() {
        ue8 ue8Var = (ue8) this.b;
        x11 currentBrush = ue8Var.A0.getCurrentBrush();
        int i = ue8Var.u1;
        return currentBrush == null ? r98.e(i).i : r98.e(i).f(String.valueOf(x11.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // yg8
    public final long getDuration() {
        return 0L;
    }

    @Override // ni2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // ia8
    public final void h(ArrayList arrayList) {
        ((jp5) this.b).e(arrayList, false);
    }

    @Override // yg8
    public final float h0() {
        return 0.0f;
    }

    public final se3 i0(ll5 ll5Var) {
        b16 b16Var = (b16) this.b;
        LatLng latLng = new LatLng(ll5Var.a, ll5Var.b);
        b16Var.getClass();
        double d = b16Var.b;
        double d2 = latLng.a;
        b16Var.b = Math.min(d, d2);
        b16Var.c = Math.max(b16Var.c, d2);
        boolean isNaN = Double.isNaN(b16Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            b16Var.d = d3;
            b16Var.e = d3;
            return this;
        }
        double d4 = b16Var.d;
        double d5 = b16Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                b16Var.d = d3;
                return this;
            }
            b16Var.e = d3;
        }
        return this;
    }

    @Override // hmf
    public final void invalidate() {
        ((jm4) this.b).p.invalidate();
    }

    @Override // yg8
    public final boolean j() {
        return false;
    }

    @Override // ia8
    public final void k0() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((jp5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // yg8
    public final long l() {
        return 0L;
    }

    @Override // ot3
    public final int length() {
        return ((int[]) this.b).length;
    }

    @Override // ni2
    public final void m(View view, float f, float f2) {
        el6 el6Var = (el6) this.b;
        el6.n(view, f, f2);
        el6Var.m(false, true, f);
        pm.i3(el6Var.L, 450L);
        View view2 = el6Var.S;
        if (view2 != null) {
            view2.performClick();
        }
        el6Var.S = null;
        el6Var.invalidate();
        el6Var.U.a(false, true);
    }

    public final void m0(int i, long j) {
        wn6 wn6Var = (wn6) this.b;
        if (i == 136) {
            wn6Var.h(i);
            wn6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            wn6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            wn6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            wn6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (wn6Var.C) {
                return;
            }
            wn6Var.g(i);
            if (wn6Var.K == -1) {
                wn6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (wn6Var.C) {
                return;
            }
            wn6Var.g(i);
            if (wn6Var.J == -1) {
                wn6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw u18.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw u18.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            wn6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            wn6Var.h(i);
            wn6Var.B.e = j;
            return;
        }
        switch (i) {
            case jq7.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    wn6Var.h(i);
                    wn6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    wn6Var.h(i);
                    wn6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    wn6Var.h(i);
                    wn6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    wn6Var.h(i);
                    wn6Var.B.f = -1;
                    return;
                } else {
                    wn6Var.h(i);
                    wn6Var.B.f = 5;
                    return;
                }
            case jq7.h2 /* 152 */:
                wn6Var.k(i).d = j == 1;
                return;
            case jq7.k2 /* 155 */:
                wn6Var.X = wn6Var.p(j);
                return;
            case jq7.o2 /* 159 */:
                wn6Var.h(i);
                wn6Var.B.Q = (int) j;
                return;
            case jq7.F2 /* 176 */:
                wn6Var.h(i);
                wn6Var.B.o = (int) j;
                return;
            case jq7.I2 /* 179 */:
                if (wn6Var.C) {
                    return;
                }
                wn6Var.g(i);
                wn6Var.H = wn6Var.p(j);
                return;
            case jq7.P2 /* 186 */:
                wn6Var.h(i);
                wn6Var.B.p = (int) j;
                return;
            case 215:
                wn6Var.h(i);
                wn6Var.B.d = (int) j;
                return;
            case jq7.H3 /* 231 */:
                wn6Var.T = wn6Var.p(j);
                return;
            case jq7.N3 /* 238 */:
                wn6Var.e0 = (int) j;
                return;
            case jq7.V3 /* 247 */:
                if (wn6Var.C) {
                    return;
                }
                wn6Var.g(i);
                wn6Var.I = (int) j;
                return;
            case jq7.Z3 /* 251 */:
                wn6Var.f0 = true;
                return;
            case 16871:
                wn6Var.h(i);
                wn6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw u18.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw u18.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw u18.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw u18.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw u18.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                wn6Var.E = j + wn6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                wn6Var.h(i);
                if (i3 == 0) {
                    wn6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    wn6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    wn6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        wn6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                wn6Var.h(i);
                wn6Var.B.r = (int) j;
                return;
            case 21682:
                wn6Var.h(i);
                wn6Var.B.t = (int) j;
                return;
            case 21690:
                wn6Var.h(i);
                wn6Var.B.s = (int) j;
                return;
            case 21930:
                wn6Var.h(i);
                wn6Var.B.a0 = j == 1;
                return;
            case 21938:
                wn6Var.h(i);
                wn6Var.B.q = (int) j;
                return;
            case 21998:
                wn6Var.h(i);
                wn6Var.B.h = (int) j;
                return;
            case 22186:
                wn6Var.h(i);
                wn6Var.B.U = j;
                return;
            case 22203:
                wn6Var.h(i);
                wn6Var.B.V = j;
                return;
            case 25188:
                wn6Var.h(i);
                wn6Var.B.R = (int) j;
                return;
            case 30114:
                wn6Var.g0 = j;
                return;
            case 30321:
                wn6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    wn6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    wn6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    wn6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        wn6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                wn6Var.h(i);
                wn6Var.B.g = (int) j;
                return;
            case 2807729:
                wn6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        wn6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            wn6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                wn6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        wn6Var.h(i);
                        int j2 = nl2.j((int) j);
                        if (j2 != -1) {
                            wn6Var.B.B = j2;
                            return;
                        }
                        return;
                    case 21947:
                        wn6Var.h(i);
                        int i6 = nl2.i((int) j);
                        if (i6 != -1) {
                            wn6Var.B.A = i6;
                            return;
                        }
                        return;
                    case 21948:
                        wn6Var.h(i);
                        wn6Var.B.D = (int) j;
                        return;
                    case 21949:
                        wn6Var.h(i);
                        wn6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @Override // n7a
    public final void n(o7a o7aVar) {
        ji5 ji5Var = (ji5) this.b;
        ji5Var.K.n(ji5Var);
    }

    public final void n0() {
        ((up4) this.b).d.R();
    }

    @Override // s08
    public final void n1(float f) {
        ue8 ue8Var = (ue8) this.b;
        r98.e(ue8Var.u1).k(String.valueOf(x11.a.indexOf(ue8Var.A0.getCurrentBrush())), f);
        ceb cebVar = ue8Var.p1;
        cebVar.c = f;
        ue8Var.o0(cebVar, null);
    }

    @Override // ot3
    public final boolean o(int i) {
        if (i >= 0) {
            int[] iArr = (int[]) this.b;
            if (i < iArr.length) {
                int i2 = iArr[i];
                return i2 > 255 && i2 <= 999;
            }
        }
        cp3.d(String.valueOf(i));
        return false;
    }

    public final void o0(ej6 ej6Var) {
        oj6 oj6Var = (oj6) this.b;
        boolean z = true;
        oj6Var.R = true;
        pj6 pj6Var = oj6Var.n0;
        pj6Var.N = false;
        pj6Var.R1(0, false);
        if (pm.P1()) {
            boolean z2 = pj6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = pj6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || pj6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || pj6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            mj6 mj6Var = oj6Var.a;
            if (mj6Var != null && "888".equals(mj6Var.getText().toString())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (pj6Var.w) {
                pj6Var.r.clear();
                if (!z2) {
                    pj6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    pj6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    pj6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    pj6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!pj6Var.r.isEmpty()) {
                    SharedPreferences g1 = rd7.g1();
                    if (!g1.getBoolean("firstlogin", true) && !pj6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !pj6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            pj6Var.getParentActivity().requestPermissions((String[]) pj6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            xc4.g(e, true);
                            return;
                        }
                    }
                    g1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pj6Var.getParentActivity());
                    alertDialog$Builder.j(md6.M0(2131751694, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    bf bfVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        bfVar.X = md6.M0(2131754227, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        bfVar.X = md6.M0(2131754228, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        bfVar.X = md6.M0(2131754226, "AllowReadCallLog");
                    }
                    int i3 = eve.F5;
                    alertDialog$Builder.l(i2, 46, eve.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    pj6Var.h = pj6Var.showDialog(bfVar);
                    oj6Var.R = true;
                    return;
                }
            }
            z = true;
        }
        nj6 nj6Var = new nj6((byte) 0, this, ej6Var);
        int i4 = ej6.J;
        ej6Var.h.b.a(z, z);
        pm.i3(nj6Var, 400L);
    }

    @Override // iv9
    public final xj6 o1() {
        return null;
    }

    @Override // yg8
    public final boolean p0() {
        return false;
    }

    public final void q0() {
        ji5 ji5Var = (ji5) this.b;
        int i = ji5Var.L - 1;
        ji5Var.L = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (ij5 ij5Var : ji5Var.N) {
            ij5Var.e();
            i2 += ij5Var.c0.a;
        }
        l8f[] l8fVarArr = new l8f[i2];
        int i3 = 0;
        for (ij5 ij5Var2 : ji5Var.N) {
            ij5Var2.e();
            int i4 = ij5Var2.c0.a;
            int i5 = 0;
            while (i5 < i4) {
                ij5Var2.e();
                l8fVarArr[i3] = ij5Var2.c0.a(i5);
                i5++;
                i3++;
            }
        }
        ji5Var.M = new m8f(l8fVarArr);
        ji5Var.K.a(ji5Var);
    }

    @Override // yg8
    public final int r() {
        return 0;
    }

    @Override // yg8
    public final boolean r0() {
        return true;
    }

    @Override // yg8
    public final boolean s0() {
        return false;
    }

    @Override // ot3
    public final CharSequence subSequence(int i, int i2) {
        if (i < 0 || i > i2 || i2 > ((int[]) this.b).length) {
            cp3.d(String.valueOf(i));
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (i < i2) {
            if (o(i)) {
                ld6.l(vd4.q(i, "value at ", " is not a character but an ECI"));
                return null;
            }
            sb.append(charAt(i));
            i++;
        }
        return sb;
    }

    @Override // v80
    public final void t(int i, int i2) {
        ue5 ue5Var = (ue5) this.b;
        ue5Var.Y = i;
        pm.a4(ue5Var.b);
    }

    public final void t0(long j, int i, long j2) {
        wn6 wn6Var = (wn6) this.b;
        wn6Var.q0.getClass();
        if (i == 128) {
            wn6Var.k(i).h = null;
            wn6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            wn6Var.f0 = false;
            wn6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            vn6 vn6Var = new vn6();
            vn6Var.o = -1;
            vn6Var.p = -1;
            vn6Var.q = -1;
            vn6Var.r = -1;
            vn6Var.s = -1;
            vn6Var.t = 0;
            vn6Var.u = -1;
            vn6Var.v = 0.0f;
            vn6Var.w = 0.0f;
            vn6Var.x = 0.0f;
            vn6Var.y = null;
            vn6Var.z = -1;
            vn6Var.A = -1;
            vn6Var.B = -1;
            vn6Var.C = -1;
            vn6Var.D = 1000;
            vn6Var.E = jq7.d3;
            vn6Var.F = -1.0f;
            vn6Var.G = -1.0f;
            vn6Var.H = -1.0f;
            vn6Var.I = -1.0f;
            vn6Var.J = -1.0f;
            vn6Var.K = -1.0f;
            vn6Var.L = -1.0f;
            vn6Var.M = -1.0f;
            vn6Var.N = -1.0f;
            vn6Var.O = -1.0f;
            vn6Var.Q = 1;
            vn6Var.R = -1;
            vn6Var.S = -1;
            vn6Var.T = 8000;
            vn6Var.U = 0L;
            vn6Var.V = 0L;
            vn6Var.X = false;
            vn6Var.b0 = true;
            vn6Var.c0 = "eng";
            wn6Var.B = vn6Var;
            vn6Var.a = wn6Var.y;
            return;
        }
        if (i == 187) {
            if (wn6Var.C) {
                return;
            }
            wn6Var.g(i);
            wn6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            wn6Var.D = -1;
            wn6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            wn6Var.h(i);
            wn6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = wn6Var.u;
            if (j3 != -1 && j3 != j) {
                throw u18.a("Multiple Segment elements not supported", null);
            }
            wn6Var.u = j;
            wn6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (wn6Var.C) {
                return;
            }
            wn6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (wn6Var.P == -1 || wn6Var.S) {
                wn6Var.m();
                return;
            } else {
                wn6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            sn6 sn6Var = new sn6();
            sn6Var.b = -9223372036854775807L;
            sn6Var.c = -9223372036854775807L;
            wn6Var.A = sn6Var;
            return;
        }
        if (i != 183 || wn6Var.C) {
            return;
        }
        wn6Var.g(i);
        wn6Var.I = -1;
        wn6Var.J = -1L;
        wn6Var.K = -1L;
    }

    public final String toString() {
        switch (this.a) {
            case 25:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            case 26:
            default:
                return super.toString();
            case 27:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < ((int[]) this.b).length; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (o(i)) {
                        sb.append("ECI(");
                        sb.append(d(i));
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
        }
    }

    @Override // yg8
    public final boolean u() {
        return false;
    }

    public final void u0(int i, String str) {
        wn6 wn6Var = (wn6) this.b;
        if (i == 133) {
            wn6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            wn6Var.h(i);
            wn6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                wn6Var.y = str.equals("webm");
                return;
            }
            throw u18.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            wn6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            wn6Var.h(i);
            wn6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            wn6Var.h(i);
            wn6Var.B.c0 = str;
        }
    }

    @Override // ni2
    public final void u2(View view, float f, float f2) {
        el6 el6Var = (el6) this.b;
        el6.n(view, f, f2);
        el6Var.m(false, false, f);
        el6Var.invalidate();
    }

    @Override // yg8
    public final boolean v() {
        ew3 ew3Var = (ew3) this.b;
        return (ew3Var.M1 == ew3Var.k1 && ew3Var.w1 && "inapp".equals((String) rd7.w1(ew3Var.a).r4.a1.g)) ? false : true;
    }

    @Override // uu9
    public final boolean w1(int i, View view) {
        return false;
    }

    @Override // iv9
    public final void x(int i) {
        ((u27) this.b).f();
    }

    @Override // yg8
    public final boolean y(boolean z, float f, ty9 ty9Var) {
        return false;
    }

    @Override // ni2
    public final boolean y0() {
        return false;
    }

    @Override // yg8
    public final boolean z() {
        return false;
    }

    @Override // v80
    public final void J() {
    }

    @Override // yg8
    public final void O() {
    }

    @Override // ni2
    public final void P0() {
    }

    @Override // ni2
    public final void a1() {
    }

    @Override // uu9
    public final void i() {
    }

    @Override // yg8
    public final void k() {
    }

    @Override // yg8
    public final void E(View view) {
    }

    @Override // yg8
    public final void G(View view) {
    }

    @Override // yg8
    public final void L(ch8 ch8Var) {
    }

    @Override // yg8
    public final void R(float f) {
    }

    @Override // e76
    public final void Y(TLObject tLObject) {
    }

    @Override // yg8
    public final void a0(View view) {
    }

    @Override // yg8
    public final void f(long j) {
    }

    @Override // yg8
    public final void p(View view) {
    }

    @Override // e76
    public final void q(cvb cvbVar) {
    }

    @Override // yg8
    public final void v0(int i) {
    }

    @Override // ni2
    public final void b0(float f, float f2) {
    }

    @Override // yg8
    public final void j0(int i, ArrayList arrayList) {
    }

    @Override // yg8
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override // ni2
    public final void w(float f, float f2) {
    }

    @Override // ny8
    public final Object get() {
        return new m44((oy8) ((v9) this.b).a);
    }

    @Override // yg8
    public final void l0(Canvas canvas, int i, int i2) {
    }

    public /* synthetic */ se3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public se3() {
        this.a = (byte) 9;
        this.b = new ks4(5, 1.0f, false, (byte) 0);
    }

    public /* synthetic */ se3(byte b) {
        this.a = b;
    }

    public se3(String str) {
        this.a = (byte) 17;
        str.getClass();
        this.b = str;
    }

    public se3(TextView textView) {
        this.a = (byte) 4;
        this.b = new jz3(textView);
    }
}
