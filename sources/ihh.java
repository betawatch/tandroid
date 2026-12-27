// default package

import android.graphics.RectF;
import android.media.MediaDrmException;
import android.text.style.CharacterStyle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ihh implements ev2, w63, cr9, b7e, nbg, m95, wn0, SuccessContinuation, bd4, mlb, lle, uaf, q9b, pf2, za8 {
    public static ihh b;
    public final /* synthetic */ byte a;
    public static final ihh c = new ihh(1);
    public static final ihh d = new ihh(2);
    public static final ihh e = new ihh(3);
    public static final /* synthetic */ ihh f = new ihh(4);
    public static final ihh h = new ihh(5);
    public static final ihh n = new ihh(6);
    public static final /* synthetic */ ihh r = new ihh(7);
    public static final ihh s = new ihh(8);
    public static final ihh w = new ihh(9);
    public static final ihh x = new ihh(10);
    public static final /* synthetic */ ihh y = new ihh(11);
    public static final ihh H = new ihh(12);
    public static final /* synthetic */ ihh I = new ihh(13);

    public /* synthetic */ ihh(byte b2) {
        this.a = b2;
    }

    public static jm0 G(byte[][] bArr, int i) {
        if (i < 0) {
            po6.j(ayb.i(i, "Negative margin is not allowed: "));
            return null;
        }
        long j = i << 1;
        long length = bArr[0].length + j;
        long length2 = bArr.length + j;
        if (length > 2147483647L || length2 > 2147483647L) {
            po6.j(ayb.i(i, "Margin too large: "));
            return null;
        }
        int i2 = (int) length2;
        jm0 jm0Var = new jm0((int) length, i2);
        Arrays.fill(jm0Var.d, 0);
        int i3 = (i2 - i) - 1;
        int i4 = 0;
        while (i4 < bArr.length) {
            byte[] bArr2 = bArr[i4];
            for (int i5 = 0; i5 < bArr[0].length; i5++) {
                if (bArr2[i5] == 1) {
                    jm0Var.d(i5 + i, i3);
                }
            }
            i4++;
            i3--;
        }
        return jm0Var;
    }

    public static byte[][] P3(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static void S3(String str) {
        if (str == null || str.length() == 0) {
            throw new o70("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
        }
        if (str.startsWith("sk_")) {
            throw new o70("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
    }

    public static synchronized void V3() {
        synchronized (ihh.class) {
            if (b == null) {
                b = new ihh((byte) 0);
            }
        }
    }

    @Override // pf2
    public final void A(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void A1() {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void B(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void B0(wf2 wf2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final boolean B1(ao aoVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // bd4
    public final boolean D(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // pf2
    public final void D0(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void E(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // wn0
    public final int E1() {
        byte b2 = this.a;
        return 0;
    }

    @Override // pf2
    public final void F(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void F1(wf2 wf2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // wn0
    public final int G0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // pf2
    public final void H(wf2 wf2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void H1(wf2 wf2Var) {
        byte b2 = this.a;
    }

    public final void I(ia4 ia4Var) {
        ia4Var.c(bug.class, i6g.a);
        ia4Var.c(v4h.class, wig.a);
        ia4Var.c(cug.class, m6g.a);
        ia4Var.c(uug.class, x6g.a);
        ia4Var.c(iug.class, w6g.a);
        ia4Var.c(qug.class, g7g.a);
        ia4Var.c(gpg.class, f2g.a);
        ia4Var.c(dpg.class, b2g.a);
        ia4Var.c(drg.class, i4g.a);
        ia4Var.c(m3h.class, ngg.a);
        ia4Var.c(cpg.class, v1g.a);
        ia4Var.c(uog.class, p1g.a);
        ia4Var.c(mwg.class, c9g.a);
        ia4Var.c(t7h.class, q3g.a);
        ia4Var.c(kqg.class, c4g.a);
        ia4Var.c(eqg.class, k3g.a);
        ia4Var.c(nwg.class, k9g.a);
        ia4Var.c(z2h.class, yfg.a);
        ia4Var.c(a3h.class, dgg.a);
        ia4Var.c(u2h.class, rfg.a);
        ia4Var.c(lvg.class, i8g.a);
        ia4Var.c(o7h.class, uxf.a);
        ia4Var.c(tvg.class, n8g.a);
        ia4Var.c(vwg.class, p9g.a);
        ia4Var.c(jxg.class, aag.a);
        ia4Var.c(bxg.class, y9g.a);
        ia4Var.c(axg.class, q9g.a);
        ia4Var.c(g0h.class, rbg.a);
        ia4Var.c(h0h.class, wbg.a);
        ia4Var.c(u0h.class, icg.a);
        ia4Var.c(q0h.class, ccg.a);
        ia4Var.c(kvg.class, e8g.a);
        ia4Var.c(v0h.class, ncg.a);
        ia4Var.c(f1h.class, udg.a);
        ia4Var.c(k1h.class, zdg.a);
        ia4Var.c(l1h.class, jeg.a);
        ia4Var.c(l2h.class, ffg.a);
        ia4Var.c(k2h.class, lfg.a);
        ia4Var.c(b0h.class, gag.a);
        ia4Var.c(gsg.class, x5g.a);
        ia4Var.c(bzg.class, cbg.a);
        ia4Var.c(yxg.class, vag.a);
        ia4Var.c(rzg.class, ibg.a);
        ia4Var.c(h3h.class, igg.a);
        ia4Var.c(h5h.class, sjg.a);
        ia4Var.c(ulg.class, syf.a);
        ia4Var.c(hlg.class, iyf.a);
        ia4Var.c(blg.class, dyf.a);
        ia4Var.c(mlg.class, nyf.a);
        ia4Var.c(fmg.class, vzf.a);
        ia4Var.c(zlg.class, pzf.a);
        ia4Var.c(lmg.class, zzf.a);
        ia4Var.c(wmg.class, h0g.a);
        ia4Var.c(bng.class, m0g.a);
        ia4Var.c(fng.class, q0g.a);
        ia4Var.c(png.class, w0g.a);
        ia4Var.c(iqf.class, cxf.a);
        ia4Var.c(uqf.class, kxf.a);
        ia4Var.c(nqf.class, ixf.a);
        ia4Var.c(nrg.class, l5g.a);
        ia4Var.c(lpg.class, m2g.a);
        ia4Var.c(fmf.class, drf.a);
        ia4Var.c(xlf.class, irf.a);
        ia4Var.c(spg.class, x2g.a);
        ia4Var.c(qmf.class, nrf.a);
        ia4Var.c(lmf.class, srf.a);
        ia4Var.c(gof.class, wtf.a);
        ia4Var.c(aof.class, cuf.a);
        ia4Var.c(zmf.class, wrf.a);
        ia4Var.c(umf.class, csf.a);
        ia4Var.c(rof.class, guf.a);
        ia4Var.c(jof.class, muf.a);
        ia4Var.c(yof.class, vuf.a);
        ia4Var.c(wof.class, zuf.a);
        ia4Var.c(fqf.class, qwf.a);
        ia4Var.c(cqf.class, wwf.a);
        ia4Var.c(jpf.class, fvf.a);
        ia4Var.c(dpf.class, nvf.a);
        ia4Var.c(qpf.class, vvf.a);
        ia4Var.c(npf.class, bwf.a);
        ia4Var.c(t6h.class, ghg.a);
        ia4Var.c(p5h.class, q2g.a);
        ia4Var.c(g6h.class, z7g.a);
        ia4Var.c(c6h.class, u7g.a);
        ia4Var.c(t5h.class, v3g.a);
        ia4Var.c(p6h.class, ygg.a);
        ia4Var.c(h6h.class, sgg.a);
        ia4Var.c(u6h.class, lhg.a);
        ia4Var.c(u5h.class, m4g.a);
        ia4Var.c(g7h.class, bkg.a);
        ia4Var.c(f7h.class, hkg.a);
        ia4Var.c(b7h.class, akg.a);
        ia4Var.c(n3h.class, dig.a);
        ia4Var.c(irg.class, t4g.a);
        ia4Var.c(osg.class, e6g.a);
        ia4Var.c(wkg.class, zxf.a);
        ia4Var.c(pqg.class, h4g.a);
        ia4Var.c(srg.class, r5g.a);
        ia4Var.c(ypg.class, d3g.a);
        ia4Var.c(evg.class, p7g.a);
        ia4Var.c(vug.class, l7g.a);
        ia4Var.c(rlf.class, arf.a);
        ia4Var.c(w4h.class, cjg.a);
        ia4Var.c(g5h.class, ojg.a);
        ia4Var.c(d5h.class, hjg.a);
        ia4Var.c(qkg.class, oxf.a);
        ia4Var.c(oog.class, i1g.a);
        ia4Var.c(hog.class, c1g.a);
        ia4Var.c(qng.class, b1g.a);
        ia4Var.c(yvg.class, r8g.a);
        ia4Var.c(hwg.class, y8g.a);
        ia4Var.c(zvg.class, x8g.a);
        ia4Var.c(wnf.class, jtf.a);
        ia4Var.c(rnf.class, ptf.a);
        ia4Var.c(u1h.class, keg.a);
        ia4Var.c(f2h.class, zeg.a);
        ia4Var.c(y1h.class, oeg.a);
        ia4Var.c(z1h.class, yeg.a);
        ia4Var.c(ypf.class, hwf.a);
        ia4Var.c(tpf.class, nwf.a);
        ia4Var.c(i4h.class, qig.a);
        ia4Var.c(e4h.class, kig.a);
    }

    @Override // pf2
    public final void I0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final boolean J() {
        byte b2 = this.a;
        return false;
    }

    @Override // wn0
    public final float J0() {
        byte b2 = this.a;
        return -1.0f;
    }

    @Override // pf2
    public final void J1(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void K(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // wn0
    public final float K0() {
        byte b2 = this.a;
        return -1.0f;
    }

    @Override // pf2
    public final yu8 K1() {
        byte b2 = this.a;
        return null;
    }

    @Override // pf2
    public final boolean L() {
        byte b2 = this.a;
        return false;
    }

    @Override // pf2
    public final void L0(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void L1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void M0(wf2 wf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final boolean M1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // pf2
    public final int O() {
        byte b2 = this.a;
        return 0;
    }

    @Override // pf2
    public final boolean O0(wf2 wf2Var, q9c q9cVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // pf2
    public final void P(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final String P0(wf2 wf2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // pf2
    public final void P1(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final int Q(wf2 wf2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // pf2
    public final void Q0(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void R(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final boolean R0(wf2 wf2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // pf2
    public final void S0() {
        byte b2 = this.a;
    }

    @Override // pf2
    public final boolean S1(vh7 vh7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // pf2
    public final by1 T() {
        byte b2 = this.a;
        return null;
    }

    @Override // pf2
    public final void T0(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void U(vh7 vh7Var) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void U0(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void U1(wf2 wf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void V(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void V1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void W(wf2 wf2Var, vc8 vc8Var) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void W0(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final boolean W1(wf2 wf2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override // pf2
    public final void X(wf2 wf2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final boolean Y1(wf2 wf2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // pf2
    public final void Z(int i) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void Z0(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override // bd4
    public final Map a(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // pf2
    public final boolean a0() {
        byte b2 = this.a;
        return false;
    }

    @Override // cr9
    public final void accept(Object obj, Object obj2) {
        lr6 lr6Var = yqf.H;
        zif zifVar = (zif) ((eth) obj).k();
        zifVar.W(zifVar.R(), 19);
        ((TaskCompletionSource) obj2).setResult(Boolean.TRUE);
    }

    @Override // b7e
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // pf2
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override // pf2
    public final CharacterStyle b0(wf2 wf2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // pf2
    public final void b1(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // bd4
    public final ad4 c() {
        throw new IllegalStateException();
    }

    @Override // pf2
    public final void c2(wf2 wf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // lle
    public final boolean d() {
        g70 g70Var = ord.X4;
        if (g70Var == null) {
            g70Var = new g70();
            ord.X4 = g70Var;
        }
        return g70Var.i != null;
    }

    @Override // pf2
    public final boolean d0() {
        byte b2 = this.a;
        return false;
    }

    @Override // pf2
    public final void d2() {
        byte b2 = this.a;
    }

    @Override // mlb
    public final Exception e(Status status) {
        int i = status.a;
        int i2 = status.a;
        String str = status.b;
        if (i == 8) {
            if (str == null) {
                str = qkg.a(i2);
            }
            return new n60(str);
        }
        if (str == null) {
            str = qkg.a(i2);
        }
        return new uq4(str);
    }

    @Override // pf2
    public final void e0(vh7 vh7Var) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void e2(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override // bd4
    public final p05 f(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // pf2
    public final void f0(String str) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void f1(wf2 wf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // bd4
    public final byte[] g() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // pf2
    public final void g0(wf2 wf2Var, int i) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void g1(wf2 wf2Var) {
        byte b2 = this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:172:0x02f0, code lost:
    
        r2 = r2 - r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0327, code lost:
    
        if (r2 != 0) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0329, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x032a, code lost:
    
        if (r25 == false) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x032c, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x033e, code lost:
    
        if (r0 != null) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0340, code lost:
    
        if (r2 == 1) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0346, code lost:
    
        r14 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0348, code lost:
    
        if (r14 != 0) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x034a, code lost:
    
        r1 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x034c, code lost:
    
        if (r25 == false) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x034e, code lost:
    
        ab8.b(r3, 1, r1, r7, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0365, code lost:
    
        r3 = r3 + r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0352, code lost:
    
        ab8.a(1, r1, r5, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0358, code lost:
    
        if (r25 == false) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x035a, code lost:
    
        ab8.b(r3, r2, r14, r7, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0362, code lost:
    
        r14 = 1;
        r26 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x035e, code lost:
    
        ab8.a(r0.length, r14, r5, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0356, code lost:
    
        r14 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0344, code lost:
    
        if (r0.length != 1) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x032f, code lost:
    
        r0 = r7.subSequence(r3, r3 + r2).toString().getBytes(r13);
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x05a0 A[LOOP:16: B:307:0x059e->B:308:0x05a0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0664  */
    @Override // uaf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jm0 h0(String str, th0 th0Var, EnumMap enumMap) {
        int i;
        da4 da4Var;
        int i2;
        oz3 fi3Var;
        jn1 a;
        boolean z;
        String str2;
        long j;
        char c2;
        char c3;
        boolean z2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int[][] iArr;
        int i8;
        boolean z3;
        boolean z4;
        int i9;
        int i10;
        String str3;
        int i11;
        int i12;
        int i13;
        char charAt;
        if (th0Var != th0.c) {
            po6.i(th0Var, "Can only encode PDF_417, but got ");
            return null;
        }
        da4 da4Var2 = da4.d;
        boolean parseBoolean = enumMap.containsKey(da4Var2) ? Boolean.parseBoolean(enumMap.get(da4Var2).toString()) : false;
        da4 da4Var3 = da4.e;
        if (enumMap.containsKey(da4Var3)) {
            String obj = enumMap.get(da4Var3).toString();
            if (obj == null) {
                yaf.i("Name is null");
            } else if (!obj.equals("AUTO")) {
                if (obj.equals("TEXT")) {
                    i = 2;
                } else if (obj.equals("BYTE")) {
                    i = 3;
                } else if (obj.equals("NUMERIC")) {
                    i = 4;
                } else {
                    po6.j("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                }
                da4Var = da4.f;
                if (enumMap.containsKey(da4Var)) {
                    enumMap.get(da4Var).getClass();
                    zwd.f();
                    return null;
                }
                da4 da4Var4 = da4.c;
                if (enumMap.containsKey(da4Var4)) {
                    i2 = Integer.parseInt(enumMap.get(da4Var4).toString());
                    if (i2 < 0) {
                        po6.j(ayb.i(i2, "Negative margin is not allowed: "));
                        return null;
                    }
                } else {
                    i2 = 30;
                }
                da4 da4Var5 = da4.a;
                int parseInt = enumMap.containsKey(da4Var5) ? Integer.parseInt(enumMap.get(da4Var5).toString()) : 2;
                da4 da4Var6 = da4.b;
                Charset forName = enumMap.containsKey(da4Var6) ? Charset.forName(enumMap.get(da4Var6).toString()) : null;
                da4 da4Var7 = da4.h;
                boolean z5 = enumMap.containsKey(da4Var7) && Boolean.parseBoolean(enumMap.get(da4Var7).toString());
                String str4 = "Error correction level must be between 0 and 8!";
                if (parseInt < 0 || parseInt > 8) {
                    po6.j("Error correction level must be between 0 and 8!");
                    return null;
                }
                int i14 = 1 << (parseInt + 1);
                byte[] bArr = ab8.a;
                if (str.isEmpty()) {
                    throw new n60("Empty message not allowed");
                }
                int i15 = 0;
                char c4 = '\n';
                if (2 == i) {
                    int i16 = 0;
                    while (i16 < str.length()) {
                        char charAt2 = str.charAt(i16);
                        if (charAt2 != '\t' && charAt2 != c4 && charAt2 != '\r' && (charAt2 < ' ' || charAt2 > '~')) {
                            StringBuilder sb = new StringBuilder("Non-encodable character detected: ");
                            sb.append(charAt2);
                            sb.append(" (Unicode: ");
                            sb.append((int) charAt2);
                            sb.append(") at position #");
                            throw new n60(ayb.j(sb, i16, " - Consider specifying Compaction.AUTO instead of Compaction.TEXT"));
                        }
                        i16++;
                        c4 = '\n';
                    }
                } else if (4 == i) {
                    for (int i17 = 0; i17 < str.length(); i17++) {
                        char charAt3 = str.charAt(i17);
                        if (!ab8.h(charAt3)) {
                            StringBuilder sb2 = new StringBuilder("Non-encodable character detected: ");
                            sb2.append(charAt3);
                            sb2.append(" (Unicode: ");
                            sb2.append((int) charAt3);
                            sb2.append(") at position #");
                            throw new n60(ayb.j(sb2, i17, " - Consider specifying Compaction.AUTO instead of Compaction.NUMERIC"));
                        }
                    }
                }
                if (forName == null && !z5) {
                    for (int i18 = 0; i18 < str.length(); i18++) {
                        if (str.charAt(i18) > 255) {
                            throw new n60("Non-encodable character detected: " + str.charAt(i18) + " (Unicode: " + ((int) str.charAt(i18)) + ") at position #" + i18 + " - Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
                        }
                    }
                }
                StringBuilder sb3 = new StringBuilder(str.length());
                if (z5) {
                    fi3Var = i == 4 ? new fi3(str, (byte) 1) : new sf1(str, forName);
                } else {
                    fi3Var = new fi3(str, (byte) 1);
                    Charset charset = ab8.e;
                    if (forName == null) {
                        forName = charset;
                    } else if (!charset.equals(forName) && (a = jn1.a(forName)) != null) {
                        ab8.e(a.a[0], sb3);
                    }
                }
                int length = fi3Var.length();
                int F = g19.F(i);
                int i19 = 1;
                if (F != 1) {
                    if (F == 2) {
                        z = parseBoolean;
                        str2 = "Error correction level must be between 0 and 8!";
                        if (z5) {
                            ab8.b(0, fi3Var.length(), 0, fi3Var, sb3);
                        } else {
                            byte[] bytes = fi3Var.toString().getBytes(forName);
                            i19 = 1;
                            ab8.a(bytes.length, 1, sb3, bytes);
                        }
                    } else if (F != 3) {
                        int i20 = 0;
                        int i21 = 0;
                        int i22 = 0;
                        loop2: while (i20 < length) {
                            while (i20 < length) {
                                if (fi3Var.b(i20)) {
                                    ab8.e(fi3Var.a(i20), sb3);
                                    i20++;
                                } else {
                                    int length2 = fi3Var.length();
                                    if (i20 < length2) {
                                        int i23 = i15;
                                        for (int i24 = i20; i24 < length2 && !fi3Var.b(i24) && ab8.h(fi3Var.charAt(i24)); i24++) {
                                            i23++;
                                        }
                                        i8 = i23;
                                    } else {
                                        i8 = i15;
                                    }
                                    if (i8 >= 13) {
                                        sb3.append((char) 902);
                                        ab8.c(fi3Var, i20, i8, sb3);
                                        i20 += i8;
                                        z3 = parseBoolean;
                                        z4 = z5;
                                        str3 = str4;
                                        i9 = i15;
                                        i22 = 2;
                                    } else {
                                        int length3 = fi3Var.length();
                                        z3 = parseBoolean;
                                        int i25 = i20;
                                        while (true) {
                                            z4 = z5;
                                            i9 = i21;
                                            if (i25 >= length3) {
                                                break;
                                            }
                                            int i26 = i15;
                                            while (true) {
                                                i13 = 13;
                                                if (i26 >= 13) {
                                                    break;
                                                }
                                                if (i25 >= length3 || fi3Var.b(i25) || !ab8.h(fi3Var.charAt(i25))) {
                                                    break;
                                                }
                                                i26++;
                                                i25++;
                                            }
                                            i13 = 13;
                                            if (i26 >= i13) {
                                                i10 = (i25 - i20) - i26;
                                                break;
                                            }
                                            if (i26 <= 0) {
                                                if (fi3Var.b(i25) || ((charAt = fi3Var.charAt(i25)) != '\t' && charAt != '\n' && charAt != '\r' && (charAt < ' ' || charAt > '~'))) {
                                                    break;
                                                }
                                                i25++;
                                            }
                                            z5 = z4;
                                            i21 = i9;
                                        }
                                        i10 = i25 - i20;
                                        if (i10 < 5 && i8 != length) {
                                            Charset charset2 = z4 ? null : forName;
                                            CharsetEncoder newEncoder = charset2 == null ? null : charset2.newEncoder();
                                            int length4 = fi3Var.length();
                                            int i27 = i20;
                                            while (true) {
                                                if (i27 >= length4) {
                                                    str3 = str4;
                                                    break;
                                                }
                                                int i28 = i27;
                                                str3 = str4;
                                                int i29 = i15;
                                                while (i29 < 13 && !fi3Var.b(i28) && ab8.h(fi3Var.charAt(i28)) && (i28 = i27 + (i29 = i29 + 1)) < length4) {
                                                }
                                                if (i29 >= 13) {
                                                    break;
                                                }
                                                if (newEncoder != null && !newEncoder.canEncode(fi3Var.charAt(i27))) {
                                                    char charAt4 = fi3Var.charAt(i27);
                                                    throw new n60("Non-encodable character detected: " + charAt4 + " (Unicode: " + ((int) charAt4) + ')');
                                                }
                                                i27++;
                                                str4 = str3;
                                            }
                                        } else {
                                            str3 = str4;
                                            i11 = i22;
                                            if (i11 != 0) {
                                                sb3.append((char) 900);
                                                i12 = 0;
                                                i11 = 0;
                                            } else {
                                                i12 = i9;
                                            }
                                            int d2 = ab8.d(i20, i10, i12, fi3Var, sb3);
                                            i20 += i10;
                                            i9 = d2;
                                        }
                                        i22 = i11;
                                    }
                                    parseBoolean = z3;
                                    z5 = z4;
                                    i21 = i9;
                                    str4 = str3;
                                    i15 = 0;
                                }
                            }
                            break loop2;
                        }
                        z = parseBoolean;
                        str2 = str4;
                    } else {
                        z = parseBoolean;
                        str2 = "Error correction level must be between 0 and 8!";
                        sb3.append((char) 902);
                        ab8.c(fi3Var, 0, length, sb3);
                    }
                    i19 = 1;
                } else {
                    z = parseBoolean;
                    str2 = "Error correction level must be between 0 and 8!";
                    ab8.d(0, length, 0, fi3Var, sb3);
                }
                String sb4 = sb3.toString();
                int length5 = sb4.length();
                if (length5 + i14 + i19 > 928) {
                    throw new n60("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
                }
                float f2 = 0.0f;
                int i30 = 2;
                int[] iArr2 = null;
                int i31 = 2;
                while (i31 <= 30 && i31 <= 30) {
                    int i32 = length5 + 1 + i14;
                    int i33 = i32 / i31;
                    int i34 = i33 + 1;
                    if (i31 * i34 < i32 + i31) {
                        i33 = i34;
                    }
                    if (i33 < 3) {
                        j = 928;
                        break;
                    }
                    if (i33 <= 30 && i33 <= 90 && i31 * i33 <= 928) {
                        float f3 = (((i31 * 17) + 69) * 0.357f) / (i33 * 2.0f);
                        if (iArr2 == null || Math.abs(f3 - 3.0f) <= Math.abs(f2 - 3.0f)) {
                            iArr2 = new int[]{i31, i33};
                            f2 = f3;
                        }
                    }
                    int i35 = i31;
                    i31++;
                    i30 = i35;
                }
                j = 928;
                i31 = i30;
                if (iArr2 == null) {
                    int i36 = length5 + 1 + i14;
                    int i37 = i36 / i31;
                    int i38 = i37 + 1;
                    if (i31 * i38 < i36 + i31) {
                        i37 = i38;
                    }
                    if (i37 < 3) {
                        c2 = 0;
                        c3 = 1;
                        iArr2 = new int[]{2, 3};
                        if (iArr2 != null) {
                            throw new n60("Unable to fit message in columns");
                        }
                        int i39 = iArr2[c2];
                        int i40 = iArr2[c3];
                        if (i39 * i40 > j) {
                            throw new n60("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
                        }
                        int i41 = (i39 * i40) - i14 > length5 + 1 ? (r5 - length5) - 1 : 0;
                        int i42 = length5 + i41 + 1;
                        StringBuilder sb5 = new StringBuilder(i42);
                        sb5.append((char) i42);
                        sb5.append(sb4);
                        for (int i43 = 0; i43 < i41; i43++) {
                            sb5.append((char) 900);
                        }
                        String sb6 = sb5.toString();
                        if (parseInt < 0 || parseInt > 8) {
                            po6.j(str2);
                            return null;
                        }
                        char[] cArr = new char[i14];
                        int length6 = sb6.length();
                        for (int i44 = 0; i44 < length6; i44++) {
                            int i45 = i14 - 1;
                            int charAt5 = (sb6.charAt(i44) + cArr[i45]) % 929;
                            while (true) {
                                iArr = bof.a;
                                if (i45 >= 1) {
                                    cArr[i45] = (char) ((cArr[i45 - 1] + (929 - ((iArr[parseInt][i45] * charAt5) % 929))) % 929);
                                    i45--;
                                }
                            }
                            cArr[0] = (char) ((929 - ((charAt5 * iArr[parseInt][0]) % 929)) % 929);
                        }
                        StringBuilder sb7 = new StringBuilder(i14);
                        for (int i46 = i14 - 1; i46 >= 0; i46--) {
                            char c5 = cArr[i46];
                            if (c5 != 0) {
                                cArr[i46] = (char) (929 - c5);
                            }
                            sb7.append(cArr[i46]);
                        }
                        String sb8 = sb7.toString();
                        uh0 uh0Var = new uh0();
                        uh0Var.d = new vh0[i40];
                        for (int i47 = 0; i47 < i40; i47++) {
                            ((vh0[]) uh0Var.d)[i47] = new vh0(((i39 + 4) * 17) + 1);
                        }
                        uh0Var.c = i39 * 17;
                        uh0Var.b = i40;
                        uh0Var.a = -1;
                        String concat = sb6.concat(sb8);
                        int i48 = 0;
                        int i49 = 0;
                        while (i48 < i40) {
                            int i50 = i48 % 3;
                            uh0Var.a++;
                            aof.a(130728, 17, uh0Var.b());
                            if (i50 == 0) {
                                i5 = (i48 / 3) * 30;
                                i3 = g19.h(i40, 1, 3, i5);
                                i6 = i39 - 1;
                            } else if (i50 == 1) {
                                i5 = (i48 / 3) * 30;
                                int i51 = i40 - 1;
                                i3 = (i51 % 3) + (parseInt * 3) + i5;
                                i6 = i51 / 3;
                            } else {
                                int i52 = (i48 / 3) * 30;
                                i3 = (i39 - 1) + i52;
                                i4 = ((i40 - 1) % 3) + (parseInt * 3) + i52;
                                int[][] iArr3 = aof.a;
                                aof.a(iArr3[i50][i3], 17, uh0Var.b());
                                int i53 = i49;
                                for (i7 = 0; i7 < i39; i7++) {
                                    aof.a(iArr3[i50][concat.charAt(i53)], 17, uh0Var.b());
                                    i53++;
                                }
                                if (z) {
                                    aof.a(iArr3[i50][i4], 17, uh0Var.b());
                                    aof.a(260649, 18, uh0Var.b());
                                } else {
                                    aof.a(260649, 1, uh0Var.b());
                                }
                                i48++;
                                i49 = i53;
                            }
                            i4 = i6 + i5;
                            int[][] iArr32 = aof.a;
                            aof.a(iArr32[i50][i3], 17, uh0Var.b());
                            int i532 = i49;
                            while (i7 < i39) {
                            }
                            if (z) {
                            }
                            i48++;
                            i49 = i532;
                        }
                        byte[][] d3 = uh0Var.d(1, 4);
                        if (d3[0].length < d3.length) {
                            d3 = P3(d3);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int min = Math.min(0 / d3[0].length, 0 / d3.length);
                        if (min <= 1) {
                            return G(d3, i2);
                        }
                        byte[][] d4 = uh0Var.d(min, min << 2);
                        if (z2) {
                            d4 = P3(d4);
                        }
                        return G(d4, i2);
                    }
                }
                c2 = 0;
                c3 = 1;
                if (iArr2 != null) {
                }
            }
            i = 0;
            da4Var = da4.f;
            if (enumMap.containsKey(da4Var)) {
            }
        }
        i = 1;
        da4Var = da4.f;
        if (enumMap.containsKey(da4Var)) {
        }
    }

    @Override // pf2
    public final boolean h1(wf2 wf2Var, q9c q9cVar, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // pf2
    public final void h2(wf2 wf2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final boolean i() {
        byte b2 = this.a;
        return true;
    }

    @Override // pf2
    public final void i0(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final boolean i1() {
        byte b2 = this.a;
        return false;
    }

    @Override // pf2
    public final boolean i2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // pf2
    public final void j() {
        byte b2 = this.a;
    }

    @Override // pf2
    public final /* synthetic */ boolean j1(vh7 vh7Var) {
        byte b2 = this.a;
        return xr1.a(vh7Var);
    }

    @Override // pf2
    public final boolean j2(wf2 wf2Var, vh7 vh7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // bd4
    public final void k(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // pf2
    public final boolean k0(wf2 wf2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // pf2
    public final boolean k1(wf2 wf2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // pf2
    public final void k2() {
        byte b2 = this.a;
    }

    @Override // wn0
    public final int l() {
        byte b2 = this.a;
        return 0;
    }

    @Override // pf2
    public final void l0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void l1(wf2 wf2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final rpd l2() {
        byte b2 = this.a;
        return null;
    }

    @Override // lle
    public final void m(boolean z, float[] fArr) {
        g70 g70Var = ord.X4;
        if (g70Var == null) {
            g70Var = new g70();
            ord.X4 = g70Var;
        }
        g70Var.d(z, fArr);
    }

    @Override // wn0
    public final int m0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // pf2
    public final void m1(sh7 sh7Var) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void m2(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void n(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void n0(wf2 wf2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // q9b
    public final StackTraceElement[] o(StackTraceElement[] stackTraceElementArr) {
        int i;
        HashMap hashMap = new HashMap();
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTraceElementArr.length];
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < stackTraceElementArr.length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i2];
            Integer num = (Integer) hashMap.get(stackTraceElement);
            if (num != null) {
                int intValue = num.intValue();
                int i5 = i2 - intValue;
                if (i2 + i5 <= stackTraceElementArr.length) {
                    for (int i6 = 0; i6 < i5; i6++) {
                        if (stackTraceElementArr[intValue + i6].equals(stackTraceElementArr[i2 + i6])) {
                        }
                    }
                    int intValue2 = i2 - num.intValue();
                    if (i4 < 10) {
                        System.arraycopy(stackTraceElementArr, i2, stackTraceElementArr2, i3, intValue2);
                        i3 += intValue2;
                        i4++;
                    }
                    i = (intValue2 - 1) + i2;
                    hashMap.put(stackTraceElement, Integer.valueOf(i2));
                    i2 = i + 1;
                }
            }
            stackTraceElementArr2[i3] = stackTraceElementArr[i2];
            i3++;
            i4 = 1;
            i = i2;
            hashMap.put(stackTraceElement, Integer.valueOf(i2));
            i2 = i + 1;
        }
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i3];
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i3);
        return i3 < stackTraceElementArr.length ? stackTraceElementArr3 : stackTraceElementArr;
    }

    @Override // pf2
    public final boolean o0(wf2 wf2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // wn0
    public final float o1() {
        byte b2 = this.a;
        return 0.0f;
    }

    @Override // pf2
    public final void p0(wf2 wf2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // wn0
    public final int p1() {
        byte b2 = this.a;
        return 0;
    }

    @Override // pf2
    public final void q(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void q0() {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void r() {
        byte b2 = this.a;
    }

    @Override // pf2
    public final boolean r0(wf2 wf2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // pf2
    public final void r1(wf2 wf2Var, int i) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void s1(wf2 wf2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // bd4
    public final byte[] t(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // pf2
    public final void t0(wf2 wf2Var, long j) {
        byte b2 = this.a;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        return Tasks.forResult(Boolean.TRUE);
    }

    @Override // pf2
    public final String u(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // pf2
    public final boolean u0(wf2 wf2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // pf2
    public final void u1(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // bd4
    public final void v(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // pf2
    public final int v0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // pf2
    public final void v1(wf2 wf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        g31.u(wf2Var.getContext(), str);
    }

    @Override // pf2
    public final void w(wf2 wf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final void w1(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override // ev2
    public final Object x(jq2 jq2Var) {
        switch (this.a) {
            case 1:
                Object g = jq2Var.g(new yh9(jg6.class, Executor.class));
                g.getClass();
                return new kc4((Executor) g);
            default:
                return new h5g((bu7) jq2Var.a(bu7.class));
        }
    }

    @Override // pf2
    public final boolean x1() {
        byte b2 = this.a;
        return false;
    }

    @Override // bd4
    public final zc4 y(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override // pf2
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // pf2
    public final void y1(wf2 wf2Var, ct0 ct0Var) {
        byte b2 = this.a;
    }

    @Override // bd4
    public final int z() {
        return 1;
    }

    @Override // wn0
    public final int z0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // nbg
    public final Object zza() {
        lr6 lr6Var = fth.n;
        lr6 lr6Var2 = hg1.l;
        g4h.e("Must be called from the main thread.");
        hg1 hg1Var = hg1.n;
        g4h.h(hg1Var);
        g4h.e("Must be called from the main thread.");
        return hg1Var.e.a;
    }

    private final void C0() {
    }

    private final void E0() {
    }

    private final void J3() {
    }

    private final void K3() {
    }

    private final void N3() {
    }

    private final void O3() {
    }

    private final void T3() {
    }

    private final void U3() {
    }

    private final void X2() {
    }

    private final void Y2() {
    }

    private final void c0() {
    }

    private final void j0() {
    }

    private final void x2() {
    }

    private final void y2() {
    }

    @Override // m95
    public final void h() {
    }

    @Override // bd4
    public final void release() {
    }

    private final void A0(wf2 wf2Var) {
    }

    private final void C1(sh7 sh7Var) {
    }

    private final void D1(wf2 wf2Var) {
    }

    private final void F0(wf2 wf2Var) {
    }

    private final void G1(wf2 wf2Var) {
    }

    private final void H2(wf2 wf2Var) {
    }

    private final void I2(wf2 wf2Var) {
    }

    private final void L3(int i) {
    }

    private final void M3(int i) {
    }

    private final void N0(wf2 wf2Var) {
    }

    private final void N2(wf2 wf2Var) {
    }

    private final void O1(wf2 wf2Var) {
    }

    private final void O2(wf2 wf2Var) {
    }

    private final void P2(wf2 wf2Var) {
    }

    private final void Q1(wf2 wf2Var) {
    }

    private final void Q2(wf2 wf2Var) {
    }

    private final void Q3(vh7 vh7Var) {
    }

    private final void R2(wf2 wf2Var) {
    }

    private final void R3(vh7 vh7Var) {
    }

    private final void S2(wf2 wf2Var) {
    }

    private final void V2(wf2 wf2Var) {
    }

    private final void W2(wf2 wf2Var) {
    }

    private final void X1(wf2 wf2Var) {
    }

    private final void Y0(wf2 wf2Var) {
    }

    private final void Z1(wf2 wf2Var) {
    }

    private final void a1(wf2 wf2Var) {
    }

    private final void f3(String str) {
    }

    private final void g3(String str) {
    }

    private final void l3(wf2 wf2Var) {
    }

    private final void m3(wf2 wf2Var) {
    }

    private final void p2(wf2 wf2Var) {
    }

    private final void p3(wf2 wf2Var) {
    }

    private final void q1(wf2 wf2Var) {
    }

    private final void q2(wf2 wf2Var) {
    }

    private final void q3(wf2 wf2Var) {
    }

    private final void r2(wf2 wf2Var) {
    }

    private final void r3(vh7 vh7Var) {
    }

    private final void s0(wf2 wf2Var) {
    }

    private final void s2(wf2 wf2Var) {
    }

    private final void s3(vh7 vh7Var) {
    }

    private final void t1(wf2 wf2Var) {
    }

    private final void t3(wf2 wf2Var) {
    }

    private final void u3(wf2 wf2Var) {
    }

    private final void w0(wf2 wf2Var) {
    }

    private final void x0(wf2 wf2Var) {
    }

    private final void x3(wf2 wf2Var) {
    }

    private final void y3(wf2 wf2Var) {
    }

    private final void z1(sh7 sh7Var) {
    }

    @Override // bd4
    public final void p(byte[] bArr) {
    }

    @Override // bd4
    public final void s(mgf mgfVar) {
    }

    private final void B3(wf2 wf2Var, boolean z) {
    }

    private final void D3(wf2 wf2Var, boolean z) {
    }

    private final void F3(wf2 wf2Var, boolean z) {
    }

    private final void I1(wf2 wf2Var, ct0 ct0Var) {
    }

    private final void J2(String str, String str2) {
    }

    private final void K2(String str, String str2) {
    }

    private final void N1(wf2 wf2Var, ct0 ct0Var) {
    }

    private final void R1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void S(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void T1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void V0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void X0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void Y(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void f2(wf2 wf2Var, int i) {
    }

    private final void g2(wf2 wf2Var, int i) {
    }

    private final void h3(wf2 wf2Var, long j) {
    }

    private final void i3(wf2 wf2Var, long j) {
    }

    private final void n2(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void o2(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void v2(wf2 wf2Var, int i) {
    }

    private final void v3(wf2 wf2Var, vc8 vc8Var) {
    }

    private final void w2(wf2 wf2Var, int i) {
    }

    private final void w3(wf2 wf2Var, vc8 vc8Var) {
    }

    private final void z3(wf2 wf2Var, boolean z) {
    }

    @Override // bd4
    public final void C(byte[] bArr, ex8 ex8Var) {
    }

    @Override // m95
    public final void H0(o95 o95Var, long j) {
    }

    private final void A2(wf2 wf2Var, float f2, float f3) {
    }

    private final void A3(wf2 wf2Var, boolean z, boolean z2) {
    }

    private final void C3(wf2 wf2Var, boolean z, boolean z2) {
    }

    private final void E3(wf2 wf2Var, boolean z, boolean z2) {
    }

    private final void G3(wf2 wf2Var, boolean z, boolean z2) {
    }

    private final void L2(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void M(wf2 wf2Var, float f2, float f3) {
    }

    private final void M2(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void N(wf2 wf2Var, float f2, float f3) {
    }

    private final void T2(wf2 wf2Var, float f2, float f3) {
    }

    private final void U2(wf2 wf2Var, float f2, float f3) {
    }

    private final void Z2(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void a2(wf2 wf2Var, int i, int i2) {
    }

    private final void a3(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void b2(wf2 wf2Var, int i, int i2) {
    }

    private final void e1(wf2 wf2Var, TLObject tLObject, boolean z) {
    }

    private final void n1(wf2 wf2Var, TLObject tLObject, boolean z) {
    }

    private final void n3(wf2 wf2Var, float f2, float f3) {
    }

    private final void o3(wf2 wf2Var, float f2, float f3) {
    }

    private final void z2(wf2 wf2Var, float f2, float f3) {
    }

    private final void B2(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void C2(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void b3(wf2 wf2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void c3(wf2 wf2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void d3(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void e3(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void t2(wf2 wf2Var, float f2, float f3, boolean z) {
    }

    private final void u2(wf2 wf2Var, float f2, float f3, boolean z) {
    }

    private final void D2(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void E2(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void F2(wf2 wf2Var, int i, float f2, float f3, boolean z) {
    }

    private final void G2(wf2 wf2Var, int i, float f2, float f3, boolean z) {
    }

    private final void j3(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void k3(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void c1(wf2 wf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void d1(wf2 wf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void H3(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void I3(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
