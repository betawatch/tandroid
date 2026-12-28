// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.util.SparseArray;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.EditText;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class u6g implements ac1, qe6, qx2, lm8, sd6, jsa, e91, nmb, hd2, zj1, z32, wd5, ok, iaf, u3a, x53, mh6, uk2 {
    public static u6g b;
    public static final yz4 c;
    public static final tgi d;
    public final Object a;

    static {
        byte b2 = 1;
        c = new yz4(b2);
        d = new tgi(b2);
    }

    public u6g(byte b2) {
        dii diiVar;
        ja7 ja7Var;
        switch (b2) {
            case 2:
                try {
                    diiVar = (dii) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    diiVar = d;
                }
                aii aiiVar = new aii(tgi.b, diiVar);
                Charset charset = ehi.a;
                this.a = aiiVar;
                break;
            case 25:
                this.a = new q19(d05.l, (byte) 4);
                break;
            case 27:
                this.a = new ConcurrentHashMap(16);
                break;
            default:
                f59 f59Var = f59.c;
                try {
                    ja7Var = (ja7) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    ja7Var = c;
                }
                ja7[] ja7VarArr = {yz4.b, ja7Var};
                yq6 yq6Var = new yq6();
                yq6Var.a = ja7VarArr;
                Charset charset2 = py5.a;
                this.a = yq6Var;
                break;
        }
    }

    public static synchronized u6g q1(Context context) {
        u6g v1;
        synchronized (u6g.class) {
            v1 = v1(context.getApplicationContext());
        }
        return v1;
    }

    public static synchronized u6g v1(Context context) {
        u6g u6gVar;
        synchronized (u6g.class) {
            u6gVar = b;
            if (u6gVar == null) {
                u6gVar = new u6g(context);
                b = u6gVar;
            }
        }
        return u6gVar;
    }

    @Override // jsa
    public final float A0() {
        dx5 dx5Var;
        dx5Var = ((e) ((ru0) this.a)).mSystemInsets;
        return h50.d(9.66f, di0.h(dx5Var.b), 0);
    }

    @Override // hd2
    public final boolean A1(od2 od2Var, tub tubVar) {
        return false;
    }

    @Override // ac1
    public final String B0() {
        return null;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        h92 h92Var = (h92) this.a;
        h92Var.W(z, i, i2, 0L, false);
        vc7 vc7Var = h92Var.o0;
        if (vc7Var != null) {
            vc7Var.g();
            h92Var.o0 = null;
        }
    }

    @Override // hd2
    public final boolean C0(long j) {
        return false;
    }

    @Override // ac1
    public final void D(String str) {
        v8 v8Var = (v8) this.a;
        v8Var.finishFragment(false);
        ix3 ix3Var = v8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) ix3Var.b;
        v8 v8Var2 = (v8) ix3Var.c;
        String str2 = LaunchActivity.I1;
        ze zeVar = new ze(3, null, launchActivity);
        zeVar.m0 = false;
        zeVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        jod jodVar = new jod();
        jodVar.token = decode;
        ConnectionsManager.getInstance(launchActivity.S).sendRequest(jodVar, new i04(zeVar, v8Var2, (byte) 14));
    }

    @Override // zj1
    public final void D0(boolean z) {
        ((blf) this.a).setEditPillHidden(z);
    }

    @Override // uk2
    public final boolean E0(float f, float f2) {
        return ((sm3) this.a).i0.isInPreviewMode();
    }

    @Override // hd2
    public final boolean E1() {
        return false;
    }

    @Override // jsa
    public final int F0() {
        dx5 dx5Var;
        dx5Var = ((e) ((ru0) this.a)).mSystemInsets;
        return dx5Var.d;
    }

    @Override // nmb
    public final long G(int i) {
        evh.f(i == 0);
        return 0L;
    }

    @Override // uk2
    public final boolean H1() {
        return false;
    }

    @Override // uk2
    public final void I(float f, float f2) {
        jr5 jr5Var;
        jr5Var = ((e) ((sm3) this.a).i0).parentLayout;
        ((ActionBarLayout) jr5Var).p();
    }

    @Override // uk2
    public final boolean I0(View view, float f, float f2) {
        return false;
    }

    @Override // hd2
    public final boolean J() {
        return false;
    }

    @Override // sd6
    public final void J0() {
        ((ke0) this.a).a.invalidate();
    }

    @Override // hd2
    public final boolean J1(nn nnVar) {
        return false;
    }

    @Override // zj1
    public final void K0(RectF rectF) {
        ((blf) this.a).l(rectF);
    }

    @Override // hd2
    public final boolean L() {
        return false;
    }

    @Override // u3a
    public final xo6 L0() {
        return null;
    }

    @Override // hd2
    public final boolean L1(od2 od2Var, qzc qzcVar) {
        return false;
    }

    @Override // lm8
    public final TextureView M() {
        return null;
    }

    @Override // e91
    public final void M0() {
        s81 s81Var = (s81) this.a;
        w81 w81Var = s81Var.h0;
        if (w81Var == null || w81Var.j.size() <= 0) {
            return;
        }
        s81Var.h0.d();
        d81 d81Var = s81Var.Q;
        if (d81Var != null) {
            d81Var.f(false);
            s81Var.Q.e();
        }
    }

    @Override // hd2
    public final int N() {
        return 0;
    }

    @Override // qe6
    public final void O0(int i, int i2) {
        ((of9) this.a).n(i, i2, null);
    }

    @Override // hd2
    public final int P(od2 od2Var) {
        return 0;
    }

    @Override // hd2
    public final om8 Q1() {
        return null;
    }

    @Override // hd2
    public final hw1 R() {
        return null;
    }

    @Override // z32
    public final void R0(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        yv1 yv1Var = (yv1) ((v22) this.a).n1;
        if (yv1Var.y5()) {
            tfa b2 = tfa.b(tL_userContact_old2, yv1Var.q6, yv1Var.K5, yv1Var.q4, null, null, z, i, 0);
            b2.K = yv1Var.h7();
            b2.Q = 0L;
            b2.L = false;
            b2.S = j;
            b2.T = yv1Var.t7();
            b2.V = yv1Var.D5;
            yv1Var.getSendMessagesHelper().q0(b2);
            yv1Var.K4();
        }
    }

    @Override // nmb
    public final List S(long j) {
        return j >= 0 ? (List) this.a : Collections.EMPTY_LIST;
    }

    @Override // hd2
    public final boolean S1(long j) {
        return false;
    }

    @Override // ac1
    public final boolean U(String str, tb1 tb1Var) {
        return false;
    }

    @Override // hd2
    public final boolean U0(od2 od2Var, nsc nscVar) {
        return false;
    }

    @Override // uk2
    public final boolean V() {
        return true;
    }

    @Override // qe6
    public final void W(int i, int i2) {
        ((of9) this.a).p(i, i2);
    }

    @Override // hd2
    public final String W0(od2 od2Var) {
        return null;
    }

    @Override // zj1
    public final View X0() {
        return (blf) this.a;
    }

    @Override // hd2
    public final boolean X1(xa7 xa7Var) {
        return true;
    }

    @Override // hd2
    public final boolean Y() {
        return false;
    }

    @Override // hd2
    public final CharacterStyle Z(od2 od2Var) {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x01c5, code lost:
    
        if (r1 == r3) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01d5, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x0348, code lost:
    
        throw et4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x034d, code lost:
    
        throw et4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x035b, code lost:
    
        throw et4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x03d2, code lost:
    
        throw et4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x03d7, code lost:
    
        throw et4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0402, code lost:
    
        throw et4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x01c8, code lost:
    
        if (r1 != r3) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x01d7, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x01d3, code lost:
    
        if (r2 != 1) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:269:0x03c9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zb3 Z0(sm4 sm4Var) {
        int i;
        en7 en7Var;
        int f;
        int f2;
        l9f H = sm4Var.H();
        x74 x74Var = sm4Var.G().a;
        ft4 G = sm4Var.G();
        l9f H2 = sm4Var.H();
        int i2 = vs8.G(8)[G.b];
        ol0 ol0Var = (ol0) sm4Var.c;
        int i3 = ol0Var.b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (du2.a(i2, i5, i6)) {
                    ol0Var.a(i6, i5);
                }
            }
        }
        int i7 = 2;
        int i8 = H2.a << 2;
        int i9 = i8 + 17;
        int i10 = H2.d;
        ol0 ol0Var2 = new ol0(i9, i9);
        ol0Var2.e(0, 0, 9, 9);
        int i11 = i8 + 9;
        ol0Var2.e(i11, 0, 8, 9);
        ol0Var2.e(0, i11, 9, 8);
        int[] iArr = H2.b;
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = iArr[i12] - 2;
            int i14 = i7;
            for (int i15 = i4; i15 < length; i15++) {
                if ((i12 != 0 || (i15 != 0 && i15 != length - 1)) && (i12 != length - 1 || i15 != 0)) {
                    ol0Var2.e(iArr[i15] - 2, i13, 5, 5);
                }
            }
            i12++;
            i7 = i14;
            i4 = 0;
        }
        int i16 = i7;
        int i17 = 6;
        byte b2 = 1;
        ol0Var2.e(6, 9, 1, i8);
        ol0Var2.e(9, 6, i8, 1);
        if (H2.a > 6) {
            int i18 = i8 + 6;
            ol0Var2.e(i18, 0, 3, 6);
            ol0Var2.e(0, i18, 6, 3);
        }
        byte[] bArr = new byte[i10];
        int i19 = i3 - 1;
        int i20 = i19;
        boolean z = true;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        while (i20 > 0) {
            if (i20 == i17) {
                i20--;
            }
            int i24 = 0;
            while (i24 < i3) {
                int i25 = z ? i19 - i24 : i24;
                byte b3 = b2;
                int i26 = 0;
                for (int i27 = i16; i26 < i27; i27 = 2) {
                    int i28 = i20 - i26;
                    if (!ol0Var2.b(i28, i25)) {
                        i22++;
                        i23 <<= 1;
                        if (ol0Var.b(i28, i25)) {
                            i23 |= 1;
                        }
                        if (i22 == 8) {
                            bArr[i21] = (byte) i23;
                            i21++;
                            i22 = 0;
                            i23 = 0;
                        }
                    }
                    i26++;
                }
                i24++;
                b2 = b3;
                i16 = 2;
            }
            z = !z;
            i20 -= 2;
            i16 = 2;
            i17 = 6;
        }
        byte b4 = b2;
        if (i21 != i10) {
            throw et4.a();
        }
        if (i10 != H.d) {
            q78.d();
            return null;
        }
        thg thgVar = H.c[x74Var.ordinal()];
        k9f[] k9fVarArr = (k9f[]) thgVar.b;
        byte b5 = thgVar.a;
        int i29 = 0;
        for (k9f k9fVar : k9fVarArr) {
            i29 += k9fVar.a;
        }
        thg[] thgVarArr = new thg[i29];
        int i30 = 0;
        for (k9f k9fVar2 : k9fVarArr) {
            int i31 = 0;
            while (i31 < k9fVar2.a) {
                byte b6 = k9fVar2.b;
                thgVarArr[i30] = new thg(b6, new byte[b5 + b6]);
                i31++;
                i30++;
            }
        }
        int length2 = ((byte[]) thgVarArr[0].b).length;
        int i32 = i29 - 1;
        while (i32 >= 0 && ((byte[]) thgVarArr[i32].b).length != length2) {
            i32--;
        }
        int i33 = i32 + 1;
        int i34 = length2 - b5;
        int i35 = 0;
        for (int i36 = 0; i36 < i34; i36++) {
            int i37 = 0;
            while (i37 < i30) {
                ((byte[]) thgVarArr[i37].b)[i36] = bArr[i35];
                i37++;
                i35++;
            }
        }
        int i38 = i33;
        while (i38 < i30) {
            ((byte[]) thgVarArr[i38].b)[i34] = bArr[i35];
            i38++;
            i35++;
        }
        int length3 = ((byte[]) thgVarArr[0].b).length;
        while (i34 < length3) {
            int i39 = i35;
            int i40 = 0;
            while (i40 < i30) {
                ((byte[]) thgVarArr[i40].b)[i40 < i33 ? i34 : i34 + 1] = bArr[i39];
                i40++;
                i39++;
            }
            i34++;
            i35 = i39;
        }
        int i41 = 0;
        for (int i42 = 0; i42 < i29; i42++) {
            i41 += thgVarArr[i42].a;
        }
        byte[] bArr2 = new byte[i41];
        byte b7 = H.a;
        if (b7 != b4) {
            x74 x74Var2 = x74.b;
            if (b7 != 2) {
                if (b7 == 3) {
                }
            }
            i = 0;
        } else {
            int ordinal = x74Var.ordinal();
            if (ordinal == 0) {
                i = 3;
            }
        }
        int i43 = 0;
        int i44 = 0;
        for (int i45 = 0; i45 < i29; i45++) {
            thg thgVar2 = thgVarArr[i45];
            byte[] bArr3 = (byte[]) thgVar2.b;
            byte b8 = thgVar2.a;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i46 = 0; i46 < length4; i46++) {
                iArr2[i46] = bArr3[i46] & 255;
            }
            int length5 = bArr3.length - b8;
            try {
                int w0 = ((q19) this.a).w0(iArr2, length5);
                if ((w0 << 1) > length5 - i) {
                    pi2 pi2Var = pi2.c;
                    if (nd9.a) {
                        throw new pi2();
                    }
                    throw pi2.c;
                }
                if (w0 > 0) {
                    for (int i47 = 0; i47 < b8; i47++) {
                        bArr3[i47] = (byte) iArr2[i47];
                    }
                }
                i43 += w0;
                System.arraycopy(bArr3, 0, bArr2, i44, b8);
                i44 += b8;
            } catch (qg9 unused) {
                pi2 pi2Var2 = pi2.c;
                if (nd9.a) {
                    throw new pi2();
                }
                throw pi2.c;
            }
        }
        pl0 pl0Var = new pl0(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(1);
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        yl1 yl1Var = null;
        int i48 = -1;
        int i49 = -1;
        while (true) {
            try {
                int d2 = pl0Var.d();
                en7 en7Var2 = en7.c;
                x74 x74Var3 = x74Var;
                if (d2 < 4 || (f2 = pl0Var.f(4)) == 0) {
                    en7Var = en7Var2;
                } else if (f2 == 1) {
                    en7Var = en7.d;
                } else if (f2 == 2) {
                    en7Var = en7.e;
                } else if (f2 == 3) {
                    en7Var = en7.f;
                } else if (f2 == 4) {
                    en7Var = en7.h;
                } else if (f2 == 5) {
                    en7Var = en7.s;
                } else if (f2 == 7) {
                    en7Var = en7.n;
                } else if (f2 == 8) {
                    en7Var = en7.r;
                } else if (f2 == 9) {
                    en7Var = en7.w;
                } else {
                    if (f2 != 13) {
                        throw new IllegalArgumentException();
                    }
                    en7Var = en7.x;
                }
                int ordinal2 = en7Var.ordinal();
                int i50 = i43;
                if (ordinal2 != 0) {
                    if (ordinal2 == 3) {
                        if (i48 != -1 || pl0Var.d() < 16) {
                            break;
                        }
                        i48 = pl0Var.f(8);
                        if ((i48 >>> 4) > (i48 & 15)) {
                            throw et4.a();
                        }
                        i49 = pl0Var.f(8);
                    } else if (ordinal2 == 5) {
                        int f3 = pl0Var.f(8);
                        if ((f3 & 128) != 0) {
                            if ((f3 & yv7.V2) != 128) {
                                if ((f3 & yv7.A3) != 192) {
                                    throw et4.a();
                                }
                                f = ((f3 & 31) << 16) | pl0Var.f(16);
                                if (f < 16384 || f > 999999) {
                                    break;
                                }
                            } else {
                                f = ((f3 & 63) << 8) | pl0Var.f(8);
                                if (f < 128) {
                                    throw et4.a();
                                }
                            }
                        } else {
                            f = f3 & yv7.K1;
                        }
                        HashMap hashMap = yl1.d;
                        if (f < 0 || f >= 900) {
                            break;
                        }
                        yl1 yl1Var2 = (yl1) yl1.d.get(Integer.valueOf(f));
                        if (yl1Var2 != null) {
                            if (!(yl1Var2.b != null || Charset.isSupported(yl1Var2.name()))) {
                                yl1Var = null;
                                if (yl1Var == null) {
                                    throw et4.a();
                                }
                            }
                        }
                        yl1Var = yl1Var2;
                        if (yl1Var == null) {
                        }
                    } else if (ordinal2 == 7) {
                        if (z2 || z3) {
                            break;
                        }
                        z2 = true;
                        z4 = true;
                    } else if (ordinal2 == 8) {
                        if (z2 || z3) {
                            break;
                        }
                        int f4 = pl0Var.f(8);
                        if (f4 < 100) {
                            sb.append((char) ((f4 / 10) + 48));
                            sb.append((char) ((f4 % 10) + 48));
                        } else {
                            int i51 = f4 - 100;
                            if ((i51 < 65 || i51 > 90) && (i51 < 97 || i51 > 122)) {
                                break;
                            }
                            sb.append((char) i51);
                        }
                        z2 = true;
                        z5 = true;
                    } else if (ordinal2 != 9) {
                        int f5 = pl0Var.f(en7Var.a(H));
                        int ordinal3 = en7Var.ordinal();
                        if (ordinal3 == 1) {
                            x68.e(pl0Var, sb, f5);
                        } else if (ordinal3 == 2) {
                            x68.a(pl0Var, sb, f5, z2);
                        } else if (ordinal3 == 4) {
                            x68.b(pl0Var, sb, f5, yl1Var, arrayList);
                        } else {
                            if (ordinal3 != 6) {
                                throw et4.a();
                            }
                            x68.d(pl0Var, sb, f5);
                        }
                        z3 = true;
                    } else {
                        if (pl0Var.f(4) != 1) {
                            throw et4.a();
                        }
                        x68.c(pl0Var, sb, pl0Var.f(en7Var.a(H)));
                        z3 = true;
                    }
                }
                if (en7Var == en7Var2) {
                    zb3 zb3Var = new zb3(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, x74Var3.toString(), i48, i49, yl1Var != null ? z4 ? 4 : z5 ? 6 : 2 : z4 ? 3 : z5 ? 5 : 1);
                    zb3Var.d = Integer.valueOf(i50);
                    return zb3Var;
                }
                x74Var = x74Var3;
                i43 = i50;
            } catch (IllegalArgumentException unused2) {
                throw et4.a();
            }
        }
    }

    @Override // hd2
    public final boolean Z1(od2 od2Var) {
        return false;
    }

    @Override // e91
    public final void a(l81 l81Var, v81 v81Var, boolean z) {
        HashSet hashSet;
        int i;
        s81 s81Var = (s81) this.a;
        if (l81Var == null) {
            if (v81Var != null) {
                s81Var.h0.i(v81Var);
                s81Var.Q.e();
                s81Var.F0();
                return;
            }
            return;
        }
        boolean z2 = false;
        if (s81Var.h0.j.size() > 0 || z) {
            w81 w81Var = s81Var.h0;
            HashSet hashSet2 = w81Var.j;
            HashSet hashSet3 = w81Var.l;
            long j = l81Var.a;
            SparseArray sparseArray = l81Var.d;
            if (hashSet3.contains(Long.valueOf(j))) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    ArrayList arrayList = ((m81) sparseArray.valueAt(i2)).b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        v81 v81Var2 = (v81) obj;
                        if (hashSet2.remove(v81Var2)) {
                            w81Var.k -= v81Var2.c;
                        }
                    }
                }
            } else {
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    ArrayList arrayList2 = ((m81) sparseArray.valueAt(i4)).b;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        v81 v81Var3 = (v81) obj2;
                        if (hashSet2.add(v81Var3)) {
                            w81Var.k += v81Var3.c;
                        }
                    }
                }
            }
            w81Var.c();
            s81Var.Q.e();
            s81Var.F0();
            return;
        }
        if (s81Var.K <= 0 || s81Var.getParentActivity() == null) {
            return;
        }
        l81Var.getClass();
        w81 w81Var2 = new w81(true);
        SparseArray sparseArray2 = l81Var.d;
        Object obj3 = sparseArray2.get(0);
        ArrayList arrayList3 = w81Var2.d;
        if (obj3 != null) {
            arrayList3.addAll(((m81) sparseArray2.get(0)).b);
        }
        if (sparseArray2.get(1) != null) {
            arrayList3.addAll(((m81) sparseArray2.get(1)).b);
        }
        Object obj4 = sparseArray2.get(2);
        ArrayList arrayList4 = w81Var2.e;
        if (obj4 != null) {
            arrayList4.addAll(((m81) sparseArray2.get(2)).b);
        }
        Object obj5 = sparseArray2.get(3);
        ArrayList arrayList5 = w81Var2.f;
        if (obj5 != null) {
            arrayList5.addAll(((m81) sparseArray2.get(3)).b);
        }
        Object obj6 = sparseArray2.get(4);
        ArrayList arrayList6 = w81Var2.g;
        if (obj6 != null) {
            arrayList6.addAll(((m81) sparseArray2.get(4)).b);
        }
        int i6 = 0;
        while (true) {
            int size3 = arrayList3.size();
            hashSet = w81Var2.j;
            if (i6 >= size3) {
                break;
            }
            hashSet.add((v81) arrayList3.get(i6));
            if (((v81) arrayList3.get(i6)).d == 0) {
                w81Var2.r += ((v81) arrayList3.get(i6)).c;
                i = i6;
            } else {
                i = i6;
                w81Var2.s += ((v81) arrayList3.get(i)).c;
            }
            i6 = i + 1;
        }
        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
            hashSet.add((v81) arrayList4.get(i7));
            w81Var2.t += ((v81) arrayList4.get(i7)).c;
        }
        for (int i8 = 0; i8 < arrayList5.size(); i8++) {
            hashSet.add((v81) arrayList5.get(i8));
            w81Var2.u += ((v81) arrayList5.get(i8)).c;
        }
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            hashSet.add((v81) arrayList6.get(i9));
            w81Var2.v += ((v81) arrayList6.get(i9)).c;
        }
        w81Var2.m = true;
        w81Var2.n = true;
        w81Var2.o = true;
        w81Var2.p = true;
        w81Var2.q = true;
        byte b2 = 14;
        Collections.sort(arrayList3, new ua(b2));
        Collections.sort(arrayList4, new ua(b2));
        Collections.sort(arrayList5, new ua(b2));
        Collections.sort(arrayList6, new ua(b2));
        Collections.sort(w81Var2.h, new ua(b2));
        ni3 ni3Var = new ni3(s81Var, l81Var, w81Var2, new v37(s81Var, l81Var, z2, (byte) 11));
        s81Var.d0 = ni3Var;
        s81Var.showDialog(ni3Var);
    }

    @Override // hd2
    public final boolean a1(od2 od2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // hd2
    public final boolean b0() {
        return false;
    }

    @Override // hd2
    public final boolean c() {
        return false;
    }

    @Override // e91
    public final void clear() {
        ((s81) this.a).q0();
    }

    @Override // wd5
    public final int d(View view) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return chatAttachAlertPhotoLayout.b1(view);
    }

    @Override // mh6
    public final void e() {
        i83 i83Var = (i83) this.a;
        i83Var.F.e();
        IOException iOException = i83Var.H;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // qe6
    public final void f(int i, int i2) {
        ((of9) this.a).j(i, i2);
    }

    @Override // nmb
    public final int g(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // wd5
    public final int g0() {
        return nm.M(16.0f);
    }

    @Override // hd2
    public final boolean g2(int i) {
        return false;
    }

    @Override // uk2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // wd5
    public final void h(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        ((ChatAttachAlertPhotoLayout) this.a).i0.k(canvas, f, f2, f3, f4, z);
    }

    @Override // hd2
    public final boolean h2(od2 od2Var, xa7 xa7Var) {
        return false;
    }

    @Override // lm8
    public final void i(xa7 xa7Var) {
        k kVar = ((l) this.a).y0[0];
        if (kVar != null) {
            kVar.b.P0(true);
        }
    }

    @Override // hd2
    public final boolean i0(od2 od2Var, boolean z) {
        return false;
    }

    public final void i1(int i, Object obj, j2a j2aVar) {
        rm2 rm2Var = (rm2) this.a;
        rm2Var.A(i, 3);
        j2aVar.g((p3) obj, rm2Var.a);
        rm2Var.A(i, 4);
    }

    @Override // iaf
    public final void invalidate() {
        ((od2) ((fd2) this.a).b).invalidate();
    }

    @Override // hd2
    public final boolean j() {
        return true;
    }

    @Override // hd2
    public final dhe k2() {
        return null;
    }

    @Override // wd5
    public final int l() {
        return ((ChatAttachAlertPhotoLayout) this.a).d.i4;
    }

    @Override // x53
    public final void l0() {
        ((i53) this.a).d.invalidate();
    }

    @Override // u3a
    public final boolean l1(int i) {
        return true;
    }

    @Override // hd2
    public final boolean m1(od2 od2Var, nsc nscVar, boolean z) {
        return false;
    }

    @Override // hd2
    public final void n() {
        a.t();
        boolean z = y21.a;
        a.q();
        e21.u(((hh1) this.a).n.getParentActivity(), y21.g);
    }

    @Override // nmb
    public final int n0() {
        return 1;
    }

    @Override // hd2
    public final boolean n1() {
        return false;
    }

    @Override // hd2
    public final /* synthetic */ boolean o1(xa7 xa7Var) {
        return mq1.a(xa7Var);
    }

    @Override // z32
    public final void p0(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((yv1) ((v22) this.a).n1).Mb(arrayList, str, z, i, j, z2);
    }

    @Override // hd2
    public final boolean p1(od2 od2Var, int i) {
        return false;
    }

    @Override // u3a
    public final void q(int i) {
        nm.h3(new va2(this, (byte) 7));
    }

    @Override // qe6
    public final void q0(int i, int i2) {
        ((of9) this.a).q(i, i2);
    }

    @Override // u3a
    public final xo6 r0() {
        return null;
    }

    @Override // sd6
    public final boolean s() {
        return false;
    }

    @Override // wd5
    public final void u0(Canvas canvas, View view, long j) {
        ((ChatAttachAlertPhotoLayout) this.a).T.drawChild(canvas, view, j);
    }

    public final synchronized void u1() {
        adb adbVar = (adb) this.a;
        ReentrantLock reentrantLock = adbVar.a;
        reentrantLock.lock();
        try {
            adbVar.b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hd2
    public final boolean v0(od2 od2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // hd2
    public final String w(long j) {
        return null;
    }

    @Override // jsa
    public final void x(boolean z) {
        fo0 fo0Var = ((ru0) this.a).s;
        if (fo0Var != null) {
            fo0Var.a(z, true);
        }
    }

    @Override // hd2
    public final boolean x0(od2 od2Var) {
        return false;
    }

    @Override // sd6
    public final boolean y(float f) {
        return false;
    }

    @Override // hd2
    public final int y0() {
        return 0;
    }

    @Override // hd2
    public final void z1(od2 od2Var, j2d j2dVar, String str, boolean z) {
        e21.u(od2Var.getContext(), str);
    }

    @Override // sd6
    public final void B() {
    }

    @Override // hd2
    public final void I1() {
    }

    @Override // sd6
    public final void b() {
    }

    @Override // hd2
    public final void b1() {
    }

    @Override // hd2
    public final void d2() {
    }

    @Override // e91
    public final void dismiss() {
    }

    @Override // x53
    public final void h1() {
    }

    @Override // hd2
    public final void i2() {
    }

    @Override // uk2
    public final void j0() {
    }

    @Override // uk2
    public final void o0() {
    }

    @Override // ac1
    public final void onDismiss() {
    }

    @Override // hd2
    public final void t() {
    }

    @Override // hd2
    public final void t0() {
    }

    @Override // hd2
    public final void A(od2 od2Var) {
    }

    @Override // hd2
    public final void D1(od2 od2Var) {
    }

    @Override // hd2
    public final void F(od2 od2Var) {
    }

    @Override // u3a
    public final void F1(ArrayList arrayList) {
    }

    @Override // hd2
    public final void H0(od2 od2Var) {
    }

    @Override // ac1
    public final void N0(to7 to7Var) {
    }

    @Override // hd2
    public final void O(od2 od2Var) {
    }

    @Override // hd2
    public final void O1(od2 od2Var) {
    }

    @Override // hd2
    public final void P1(od2 od2Var) {
    }

    @Override // hd2
    public final void Q(od2 od2Var) {
    }

    @Override // x53
    public final void Q0(boolean z) {
    }

    @Override // hd2
    public final void S0(od2 od2Var) {
    }

    @Override // hd2
    public final void T(xa7 xa7Var) {
    }

    @Override // hd2
    public final void V1(od2 od2Var) {
    }

    @Override // hd2
    public final void X(int i) {
    }

    @Override // hd2
    public final void Y0(od2 od2Var) {
    }

    @Override // lm8
    public final void a0(xa7 xa7Var) {
    }

    @Override // hd2
    public final void c1(od2 od2Var) {
    }

    @Override // hd2
    public final void d0(xa7 xa7Var) {
    }

    @Override // hd2
    public final void e0(String str) {
    }

    @Override // hd2
    public final void e1(od2 od2Var) {
    }

    @Override // hd2
    public final void e2(od2 od2Var) {
    }

    @Override // hd2
    public final void f1(od2 od2Var) {
    }

    @Override // hd2
    public final void h0(od2 od2Var) {
    }

    @Override // hd2
    public final void k1(od2 od2Var) {
    }

    @Override // hd2
    public final void l2(od2 od2Var) {
    }

    @Override // sd6
    public final void o(boolean z) {
    }

    @Override // hd2
    public final void p(od2 od2Var) {
    }

    @Override // hd2
    public final void t1(ta7 ta7Var) {
    }

    @Override // x53
    public final void z0(boolean z) {
    }

    @Override // hd2
    public final void G0(od2 od2Var, boolean z) {
    }

    @Override // hd2
    public final void G1(od2 od2Var, es0 es0Var) {
    }

    @Override // hd2
    public final void P0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // hd2
    public final void R1(String str, String str2) {
    }

    @Override // hd2
    public final void U1(od2 od2Var, dc8 dc8Var) {
    }

    @Override // hd2
    public final void Y1(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // hd2
    public final void f0(od2 od2Var, int i) {
    }

    @Override // hd2
    public final void k0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // uk2
    public final void m(float f, float f2) {
    }

    @Override // hd2
    public final void s1(od2 od2Var, boolean z) {
    }

    @Override // hd2
    public final void u(od2 od2Var, efc efcVar) {
    }

    @Override // hd2
    public final void w0(od2 od2Var, long j) {
    }

    @Override // hd2
    public final void x1(od2 od2Var, int i) {
    }

    @Override // hd2
    public final void E(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // hd2
    public final void K(od2 od2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // hd2
    public final void N1(od2 od2Var, TLObject tLObject, boolean z) {
    }

    @Override // hd2
    public final void T0(od2 od2Var, float f, float f2) {
    }

    @Override // hd2
    public final void b2(od2 od2Var, float f, float f2) {
    }

    @Override // hd2
    public final void f2(od2 od2Var, boolean z, boolean z2) {
    }

    @Override // hd2
    public final void j1(od2 od2Var, float f, float f2) {
    }

    @Override // uk2
    public final void k(View view, float f, float f2) {
    }

    @Override // hd2
    public final void m0(od2 od2Var, int i, int i2) {
    }

    @Override // uk2
    public final void r1(View view, float f, float f2) {
    }

    @Override // uk2
    public final void v(View view, float f, float f2) {
    }

    @Override // hd2
    public final void y1(od2 od2Var, boolean z, boolean z2) {
    }

    @Override // hd2
    public final void z(od2 od2Var, float f, float f2) {
    }

    public u6g(nr5 nr5Var) {
        dvh.h(nr5Var);
        this.a = nr5Var;
    }

    public u6g(Context context) {
        String e;
        adb a = adb.a(context);
        this.a = a;
        a.b();
        String e2 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e2) || (e = a.e(adb.f("googleSignInOptions", e2))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e);
        } catch (JSONException unused) {
        }
    }

    public u6g(rm2 rm2Var) {
        Charset charset = py5.a;
        this.a = rm2Var;
        rm2Var.a = this;
    }

    public u6g(boolean z) {
        this.a = new AtomicBoolean(z);
    }

    public /* synthetic */ u6g(Object obj) {
        this.a = obj;
    }

    public u6g(EditText editText) {
        this.a = new dy3(editText);
    }

    @Override // hd2
    public final void V0(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    @Override // hd2
    public final void W1(od2 od2Var, qzc qzcVar, float f, float f2) {
    }

    @Override // hd2
    public final void r(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // hd2
    public final void s0(od2 od2Var, float f, float f2, boolean z) {
    }

    @Override // hd2
    public final void H(od2 od2Var, int i, float f, float f2, boolean z) {
    }

    @Override // hd2
    public final void d1(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // hd2
    public final void g1(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // hd2
    public final void c0(od2 od2Var, tub tubVar, int i, float f, float f2, boolean z) {
    }

    @Override // hd2
    public final void B1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
