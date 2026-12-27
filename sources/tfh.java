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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tfh implements dv2, v63, dq9, p5e, y9g, l95, wn0, SuccessContinuation, ad4, nkb, wje, f9f, r8b, of2, ba8 {
    public static tfh b;
    public final /* synthetic */ byte a;
    public static final tfh c = new tfh(1);
    public static final tfh d = new tfh(2);
    public static final tfh e = new tfh(3);
    public static final /* synthetic */ tfh f = new tfh(4);
    public static final tfh h = new tfh(5);
    public static final tfh n = new tfh(6);
    public static final /* synthetic */ tfh r = new tfh(7);
    public static final tfh s = new tfh(8);
    public static final tfh w = new tfh(9);
    public static final tfh x = new tfh(10);
    public static final /* synthetic */ tfh y = new tfh(11);
    public static final tfh H = new tfh(12);
    public static final /* synthetic */ tfh I = new tfh(13);

    public /* synthetic */ tfh(byte b2) {
        this.a = b2;
    }

    public static jm0 G(byte[][] bArr, int i) {
        if (i < 0) {
            no6.j(uwb.i(i, "Negative margin is not allowed: "));
            return null;
        }
        long j = i << 1;
        long length = bArr[0].length + j;
        long length2 = bArr.length + j;
        if (length > 2147483647L || length2 > 2147483647L) {
            no6.j(uwb.i(i, "Margin too large: "));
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
        synchronized (tfh.class) {
            if (b == null) {
                b = new tfh((byte) 0);
            }
        }
    }

    @Override // of2
    public final void A(vf2 vf2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void A0(vf2 vf2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean A1(ao aoVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void B(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void C0(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // ad4
    public final boolean D(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // wn0
    public final int D1() {
        byte b2 = this.a;
        return 0;
    }

    @Override // of2
    public final void E(vf2 vf2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void E1(vf2 vf2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void F(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // wn0
    public final int F0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // of2
    public final void G1(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void H(vf2 vf2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void H0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    public final void I(ha4 ha4Var) {
        ha4Var.c(msg.class, u4g.a);
        ha4Var.c(g3h.class, hhg.a);
        ha4Var.c(nsg.class, y4g.a);
        ha4Var.c(ftg.class, j5g.a);
        ha4Var.c(tsg.class, i5g.a);
        ha4Var.c(btg.class, s5g.a);
        ha4Var.c(rng.class, q0g.a);
        ha4Var.c(ong.class, m0g.a);
        ha4Var.c(opg.class, t2g.a);
        ha4Var.c(x1h.class, yeg.a);
        ha4Var.c(nng.class, g0g.a);
        ha4Var.c(fng.class, a0g.a);
        ha4Var.c(xug.class, o7g.a);
        ha4Var.c(e6h.class, b2g.a);
        ha4Var.c(vog.class, n2g.a);
        ha4Var.c(pog.class, v1g.a);
        ha4Var.c(yug.class, w7g.a);
        ha4Var.c(k1h.class, jeg.a);
        ha4Var.c(l1h.class, oeg.a);
        ha4Var.c(f1h.class, ceg.a);
        ha4Var.c(wtg.class, u6g.a);
        ha4Var.c(z5h.class, fwf.a);
        ha4Var.c(eug.class, z6g.a);
        ha4Var.c(gvg.class, b8g.a);
        ha4Var.c(uvg.class, m8g.a);
        ha4Var.c(mvg.class, k8g.a);
        ha4Var.c(lvg.class, c8g.a);
        ha4Var.c(ryg.class, cag.a);
        ha4Var.c(syg.class, hag.a);
        ha4Var.c(zx6.class, tag.a);
        ha4Var.c(bzg.class, nag.a);
        ha4Var.c(vtg.class, q6g.a);
        ha4Var.c(gzg.class, yag.a);
        ha4Var.c(qzg.class, fcg.a);
        ha4Var.c(vzg.class, kcg.a);
        ha4Var.c(wzg.class, ucg.a);
        ha4Var.c(w0h.class, qdg.a);
        ha4Var.c(v0h.class, wdg.a);
        ha4Var.c(myg.class, s8g.a);
        ha4Var.c(rqg.class, i4g.a);
        ha4Var.c(mxg.class, o9g.a);
        ha4Var.c(jwg.class, h9g.a);
        ha4Var.c(cyg.class, u9g.a);
        ha4Var.c(s1h.class, teg.a);
        ha4Var.c(s3h.class, dig.a);
        ha4Var.c(fkg.class, dxf.a);
        ha4Var.c(sjg.class, twf.a);
        ha4Var.c(mjg.class, pwf.a);
        ha4Var.c(xjg.class, zwf.a);
        ha4Var.c(qkg.class, gyf.a);
        ha4Var.c(kkg.class, ayf.a);
        ha4Var.c(wkg.class, kyf.a);
        ha4Var.c(hlg.class, syf.a);
        ha4Var.c(mlg.class, xyf.a);
        ha4Var.c(qlg.class, bzf.a);
        ha4Var.c(amg.class, hzf.a);
        ha4Var.c(tof.class, nvf.a);
        ha4Var.c(fpf.class, vvf.a);
        ha4Var.c(yof.class, tvf.a);
        ha4Var.c(ypg.class, w3g.a);
        ha4Var.c(wng.class, x0g.a);
        ha4Var.c(qkf.class, opf.a);
        ha4Var.c(ikf.class, tpf.a);
        ha4Var.c(dog.class, i1g.a);
        ha4Var.c(blf.class, ypf.a);
        ha4Var.c(wkf.class, dqf.a);
        ha4Var.c(rmf.class, hsf.a);
        ha4Var.c(lmf.class, nsf.a);
        ha4Var.c(klf.class, hqf.a);
        ha4Var.c(flf.class, nqf.a);
        ha4Var.c(cnf.class, rsf.a);
        ha4Var.c(umf.class, xsf.a);
        ha4Var.c(jnf.class, gtf.a);
        ha4Var.c(hnf.class, ktf.a);
        ha4Var.c(qof.class, bvf.a);
        ha4Var.c(nof.class, hvf.a);
        ha4Var.c(unf.class, qtf.a);
        ha4Var.c(onf.class, ytf.a);
        ha4Var.c(bof.class, guf.a);
        ha4Var.c(ynf.class, muf.a);
        ha4Var.c(e5h.class, rfg.a);
        ha4Var.c(a4h.class, b1g.a);
        ha4Var.c(r4h.class, l6g.a);
        ha4Var.c(n4h.class, g6g.a);
        ha4Var.c(e4h.class, g2g.a);
        ha4Var.c(a5h.class, jfg.a);
        ha4Var.c(s4h.class, dfg.a);
        ha4Var.c(f5h.class, wfg.a);
        ha4Var.c(f4h.class, x2g.a);
        ha4Var.c(r5h.class, mig.a);
        ha4Var.c(q5h.class, sig.a);
        ha4Var.c(m5h.class, lig.a);
        ha4Var.c(y1h.class, ogg.a);
        ha4Var.c(tpg.class, e3g.a);
        ha4Var.c(zqg.class, p4g.a);
        ha4Var.c(hjg.class, kwf.a);
        ha4Var.c(apg.class, s2g.a);
        ha4Var.c(dqg.class, c4g.a);
        ha4Var.c(jog.class, o1g.a);
        ha4Var.c(ptg.class, b6g.a);
        ha4Var.c(gtg.class, x5g.a);
        ha4Var.c(ckf.class, lpf.a);
        ha4Var.c(h3h.class, nhg.a);
        ha4Var.c(r3h.class, zhg.a);
        ha4Var.c(o3h.class, shg.a);
        ha4Var.c(bjg.class, zvf.a);
        ha4Var.c(zmg.class, tzf.a);
        ha4Var.c(smg.class, nzf.a);
        ha4Var.c(bmg.class, mzf.a);
        ha4Var.c(jug.class, d7g.a);
        ha4Var.c(sug.class, k7g.a);
        ha4Var.c(kug.class, j7g.a);
        ha4Var.c(hmf.class, urf.a);
        ha4Var.c(cmf.class, asf.a);
        ha4Var.c(f0h.class, vcg.a);
        ha4Var.c(q0h.class, kdg.a);
        ha4Var.c(j0h.class, zcg.a);
        ha4Var.c(k0h.class, jdg.a);
        ha4Var.c(jof.class, suf.a);
        ha4Var.c(eof.class, yuf.a);
        ha4Var.c(t2h.class, bhg.a);
        ha4Var.c(p2h.class, vgg.a);
    }

    @Override // wn0
    public final float I0() {
        byte b2 = this.a;
        return -1.0f;
    }

    @Override // of2
    public final void I1(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean J() {
        byte b2 = this.a;
        return false;
    }

    @Override // wn0
    public final float J0() {
        byte b2 = this.a;
        return -1.0f;
    }

    @Override // of2
    public final yt8 J1() {
        byte b2 = this.a;
        return null;
    }

    @Override // of2
    public final void K(vf2 vf2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void K0(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void K1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean L() {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void L0(vf2 vf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean L1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final boolean N0(vf2 vf2Var, i8c i8cVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void N1(vf2 vf2Var, hj8 hj8Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final int O() {
        byte b2 = this.a;
        return 0;
    }

    @Override // of2
    public final String O0(vf2 vf2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // of2
    public final void P(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void P0(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void P1(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final int Q(vf2 vf2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // of2
    public final boolean Q0(vf2 vf2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void R(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void R0() {
        byte b2 = this.a;
    }

    @Override // of2
    public final void S0(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean S1(hh7 hh7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // of2
    public final ay1 T() {
        byte b2 = this.a;
        return null;
    }

    @Override // of2
    public final void T0(vf2 vf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void U(hh7 hh7Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void U1(vf2 vf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void V(vf2 vf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void V0(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void V1(vf2 vf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void W(vf2 vf2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean W1(vf2 vf2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void Y(int i) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void Y0(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean Y1(vf2 vf2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override // ad4
    public final Map a(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // of2
    public final CharacterStyle a0(vf2 vf2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // of2
    public final void a1(vf2 vf2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // dq9
    public final void accept(Object obj, Object obj2) {
        jr6 jr6Var = jpf.H;
        khf khfVar = (khf) ((prh) obj).k();
        khfVar.W(khfVar.R(), 19);
        ((TaskCompletionSource) obj2).setResult(Boolean.TRUE);
    }

    @Override // p5e
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // of2
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override // ad4
    public final zc4 c() {
        throw new IllegalStateException();
    }

    @Override // of2
    public final boolean c0() {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void c2(vf2 vf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // wje
    public final boolean d() {
        g70 g70Var = fqd.X4;
        if (g70Var == null) {
            g70Var = new g70();
            fqd.X4 = g70Var;
        }
        return g70Var.i != null;
    }

    @Override // of2
    public final void d0(hh7 hh7Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void d2() {
        byte b2 = this.a;
    }

    @Override // nkb
    public final Exception e(Status status) {
        int i = status.a;
        int i2 = status.a;
        String str = status.b;
        if (i == 8) {
            if (str == null) {
                str = hjg.a(i2);
            }
            return new n60(str);
        }
        if (str == null) {
            str = hjg.a(i2);
        }
        return new tq4(str);
    }

    @Override // of2
    public final void e0(String str) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void e1(vf2 vf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void e2(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // ad4
    public final o05 f(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // of2
    public final void f0(vf2 vf2Var, int i) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void f1(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // ad4
    public final byte[] g() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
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
    
        ca8.b(r3, 1, r1, r7, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0365, code lost:
    
        r3 = r3 + r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0352, code lost:
    
        ca8.a(1, r1, r5, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0358, code lost:
    
        if (r25 == false) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x035a, code lost:
    
        ca8.b(r3, r2, r14, r7, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0362, code lost:
    
        r14 = 1;
        r26 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x035e, code lost:
    
        ca8.a(r0.length, r14, r5, r0);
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
    @Override // f9f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jm0 g0(String str, th0 th0Var, EnumMap enumMap) {
        int i;
        ca4 ca4Var;
        int i2;
        nz3 ei3Var;
        in1 a;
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
            no6.i(th0Var, "Can only encode PDF_417, but got ");
            return null;
        }
        ca4 ca4Var2 = ca4.d;
        boolean parseBoolean = enumMap.containsKey(ca4Var2) ? Boolean.parseBoolean(enumMap.get(ca4Var2).toString()) : false;
        ca4 ca4Var3 = ca4.e;
        if (enumMap.containsKey(ca4Var3)) {
            String obj = enumMap.get(ca4Var3).toString();
            if (obj == null) {
                j9f.i("Name is null");
            } else if (!obj.equals("AUTO")) {
                if (obj.equals("TEXT")) {
                    i = 2;
                } else if (obj.equals("BYTE")) {
                    i = 3;
                } else if (obj.equals("NUMERIC")) {
                    i = 4;
                } else {
                    no6.j("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                }
                ca4Var = ca4.f;
                if (enumMap.containsKey(ca4Var)) {
                    enumMap.get(ca4Var).getClass();
                    mvd.f();
                    return null;
                }
                ca4 ca4Var4 = ca4.c;
                if (enumMap.containsKey(ca4Var4)) {
                    i2 = Integer.parseInt(enumMap.get(ca4Var4).toString());
                    if (i2 < 0) {
                        no6.j(uwb.i(i2, "Negative margin is not allowed: "));
                        return null;
                    }
                } else {
                    i2 = 30;
                }
                ca4 ca4Var5 = ca4.a;
                int parseInt = enumMap.containsKey(ca4Var5) ? Integer.parseInt(enumMap.get(ca4Var5).toString()) : 2;
                ca4 ca4Var6 = ca4.b;
                Charset forName = enumMap.containsKey(ca4Var6) ? Charset.forName(enumMap.get(ca4Var6).toString()) : null;
                ca4 ca4Var7 = ca4.h;
                boolean z5 = enumMap.containsKey(ca4Var7) && Boolean.parseBoolean(enumMap.get(ca4Var7).toString());
                String str4 = "Error correction level must be between 0 and 8!";
                if (parseInt < 0 || parseInt > 8) {
                    no6.j("Error correction level must be between 0 and 8!");
                    return null;
                }
                int i14 = 1 << (parseInt + 1);
                byte[] bArr = ca8.a;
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
                            throw new n60(uwb.j(sb, i16, " - Consider specifying Compaction.AUTO instead of Compaction.TEXT"));
                        }
                        i16++;
                        c4 = '\n';
                    }
                } else if (4 == i) {
                    for (int i17 = 0; i17 < str.length(); i17++) {
                        char charAt3 = str.charAt(i17);
                        if (!ca8.h(charAt3)) {
                            StringBuilder sb2 = new StringBuilder("Non-encodable character detected: ");
                            sb2.append(charAt3);
                            sb2.append(" (Unicode: ");
                            sb2.append((int) charAt3);
                            sb2.append(") at position #");
                            throw new n60(uwb.j(sb2, i17, " - Consider specifying Compaction.AUTO instead of Compaction.NUMERIC"));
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
                    ei3Var = i == 4 ? new ei3(str, (byte) 1) : new rf1(str, forName);
                } else {
                    ei3Var = new ei3(str, (byte) 1);
                    Charset charset = ca8.e;
                    if (forName == null) {
                        forName = charset;
                    } else if (!charset.equals(forName) && (a = in1.a(forName)) != null) {
                        ca8.e(a.a[0], sb3);
                    }
                }
                int length = ei3Var.length();
                int F = g09.F(i);
                int i19 = 1;
                if (F != 1) {
                    if (F == 2) {
                        z = parseBoolean;
                        str2 = "Error correction level must be between 0 and 8!";
                        if (z5) {
                            ca8.b(0, ei3Var.length(), 0, ei3Var, sb3);
                        } else {
                            byte[] bytes = ei3Var.toString().getBytes(forName);
                            i19 = 1;
                            ca8.a(bytes.length, 1, sb3, bytes);
                        }
                    } else if (F != 3) {
                        int i20 = 0;
                        int i21 = 0;
                        int i22 = 0;
                        loop2: while (i20 < length) {
                            while (i20 < length) {
                                if (ei3Var.b(i20)) {
                                    ca8.e(ei3Var.a(i20), sb3);
                                    i20++;
                                } else {
                                    int length2 = ei3Var.length();
                                    if (i20 < length2) {
                                        int i23 = i15;
                                        for (int i24 = i20; i24 < length2 && !ei3Var.b(i24) && ca8.h(ei3Var.charAt(i24)); i24++) {
                                            i23++;
                                        }
                                        i8 = i23;
                                    } else {
                                        i8 = i15;
                                    }
                                    if (i8 >= 13) {
                                        sb3.append((char) 902);
                                        ca8.c(ei3Var, i20, i8, sb3);
                                        i20 += i8;
                                        z3 = parseBoolean;
                                        z4 = z5;
                                        str3 = str4;
                                        i9 = i15;
                                        i22 = 2;
                                    } else {
                                        int length3 = ei3Var.length();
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
                                                if (i25 >= length3 || ei3Var.b(i25) || !ca8.h(ei3Var.charAt(i25))) {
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
                                                if (ei3Var.b(i25) || ((charAt = ei3Var.charAt(i25)) != '\t' && charAt != '\n' && charAt != '\r' && (charAt < ' ' || charAt > '~'))) {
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
                                            int length4 = ei3Var.length();
                                            int i27 = i20;
                                            while (true) {
                                                if (i27 >= length4) {
                                                    str3 = str4;
                                                    break;
                                                }
                                                int i28 = i27;
                                                str3 = str4;
                                                int i29 = i15;
                                                while (i29 < 13 && !ei3Var.b(i28) && ca8.h(ei3Var.charAt(i28)) && (i28 = i27 + (i29 = i29 + 1)) < length4) {
                                                }
                                                if (i29 >= 13) {
                                                    break;
                                                }
                                                if (newEncoder != null && !newEncoder.canEncode(ei3Var.charAt(i27))) {
                                                    char charAt4 = ei3Var.charAt(i27);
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
                                            int d2 = ca8.d(i20, i10, i12, ei3Var, sb3);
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
                        ca8.c(ei3Var, 0, length, sb3);
                    }
                    i19 = 1;
                } else {
                    z = parseBoolean;
                    str2 = "Error correction level must be between 0 and 8!";
                    ca8.d(0, length, 0, ei3Var, sb3);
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
                            no6.j(str2);
                            return null;
                        }
                        char[] cArr = new char[i14];
                        int length6 = sb6.length();
                        for (int i44 = 0; i44 < length6; i44++) {
                            int i45 = i14 - 1;
                            int charAt5 = (sb6.charAt(i44) + cArr[i45]) % 929;
                            while (true) {
                                iArr = rmf.a;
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
                            mmf.a(130728, 17, uh0Var.b());
                            if (i50 == 0) {
                                i5 = (i48 / 3) * 30;
                                i3 = g09.h(i40, 1, 3, i5);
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
                                int[][] iArr3 = mmf.a;
                                mmf.a(iArr3[i50][i3], 17, uh0Var.b());
                                int i53 = i49;
                                for (i7 = 0; i7 < i39; i7++) {
                                    mmf.a(iArr3[i50][concat.charAt(i53)], 17, uh0Var.b());
                                    i53++;
                                }
                                if (z) {
                                    mmf.a(iArr3[i50][i4], 17, uh0Var.b());
                                    mmf.a(260649, 18, uh0Var.b());
                                } else {
                                    mmf.a(260649, 1, uh0Var.b());
                                }
                                i48++;
                                i49 = i53;
                            }
                            i4 = i6 + i5;
                            int[][] iArr32 = mmf.a;
                            mmf.a(iArr32[i50][i3], 17, uh0Var.b());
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
            ca4Var = ca4.f;
            if (enumMap.containsKey(ca4Var)) {
            }
        }
        i = 1;
        ca4Var = ca4.f;
        if (enumMap.containsKey(ca4Var)) {
        }
    }

    @Override // of2
    public final boolean g1(vf2 vf2Var, i8c i8cVar, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void h0(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean h1() {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void h2(vf2 vf2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean i() {
        byte b2 = this.a;
        return true;
    }

    @Override // of2
    public final /* synthetic */ boolean i1(hh7 hh7Var) {
        byte b2 = this.a;
        return wr1.a(hh7Var);
    }

    @Override // of2
    public final boolean i2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void j() {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean j0(vf2 vf2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final boolean j1(vf2 vf2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final boolean j2(vf2 vf2Var, hh7 hh7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // ad4
    public final void k(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // of2
    public final void k0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void k1(vf2 vf2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void k2() {
        byte b2 = this.a;
    }

    @Override // wn0
    public final int l() {
        byte b2 = this.a;
        return 0;
    }

    @Override // wn0
    public final int l0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // of2
    public final void l1(eh7 eh7Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final iod l2() {
        byte b2 = this.a;
        return null;
    }

    @Override // wje
    public final void m(boolean z, float[] fArr) {
        g70 g70Var = fqd.X4;
        if (g70Var == null) {
            g70Var = new g70();
            fqd.X4 = g70Var;
        }
        g70Var.d(z, fArr);
    }

    @Override // of2
    public final void m0(vf2 vf2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void m2(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void n(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean n0(vf2 vf2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // wn0
    public final float n1() {
        byte b2 = this.a;
        return 0.0f;
    }

    @Override // r8b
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

    @Override // of2
    public final void o0(vf2 vf2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // wn0
    public final int o1() {
        byte b2 = this.a;
        return 0;
    }

    @Override // of2
    public final void p0() {
        byte b2 = this.a;
    }

    @Override // of2
    public final void q(vf2 vf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean q0(vf2 vf2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void q1(vf2 vf2Var, int i) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void r() {
        byte b2 = this.a;
    }

    @Override // of2
    public final void r1(vf2 vf2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void s0(vf2 vf2Var, long j) {
        byte b2 = this.a;
    }

    @Override // ad4
    public final byte[] t(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // of2
    public final boolean t0(vf2 vf2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void t1(hh7 hh7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        return Tasks.forResult(Boolean.TRUE);
    }

    @Override // of2
    public final String u(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // of2
    public final int u0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // of2
    public final void u1(vf2 vf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        f31.u(vf2Var.getContext(), str);
    }

    @Override // ad4
    public final void v(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // of2
    public final void v1(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void w(vf2 vf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean w1() {
        byte b2 = this.a;
        return false;
    }

    @Override // dv2
    public final Object x(iq2 iq2Var) {
        switch (this.a) {
            case 1:
                Object g = iq2Var.g(new zg9(hg6.class, Executor.class));
                g.getClass();
                return new jc4((Executor) g);
            default:
                return new s3g((nt7) iq2Var.a(nt7.class));
        }
    }

    @Override // of2
    public final boolean x0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void x1(vf2 vf2Var, ct0 ct0Var) {
        byte b2 = this.a;
    }

    @Override // ad4
    public final yc4 y(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override // wn0
    public final int y0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // ad4
    public final int z() {
        return 1;
    }

    @Override // of2
    public final void z1() {
        byte b2 = this.a;
    }

    @Override // y9g
    public final Object zza() {
        jr6 jr6Var = qrh.n;
        jr6 jr6Var2 = gg1.l;
        t2h.e("Must be called from the main thread.");
        gg1 gg1Var = gg1.n;
        t2h.h(gg1Var);
        t2h.e("Must be called from the main thread.");
        return gg1Var.e.a;
    }

    private final void B0() {
    }

    private final void D0() {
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

    private final void b0() {
    }

    private final void i0() {
    }

    private final void x2() {
    }

    private final void y2() {
    }

    @Override // l95
    public final void h() {
    }

    @Override // ad4
    public final void release() {
    }

    private final void B1(eh7 eh7Var) {
    }

    private final void C1(vf2 vf2Var) {
    }

    private final void E0(vf2 vf2Var) {
    }

    private final void F1(vf2 vf2Var) {
    }

    private final void H2(vf2 vf2Var) {
    }

    private final void I2(vf2 vf2Var) {
    }

    private final void L3(int i) {
    }

    private final void M0(vf2 vf2Var) {
    }

    private final void M3(int i) {
    }

    private final void N2(vf2 vf2Var) {
    }

    private final void O1(vf2 vf2Var) {
    }

    private final void O2(vf2 vf2Var) {
    }

    private final void P2(vf2 vf2Var) {
    }

    private final void Q1(vf2 vf2Var) {
    }

    private final void Q2(vf2 vf2Var) {
    }

    private final void Q3(hh7 hh7Var) {
    }

    private final void R2(vf2 vf2Var) {
    }

    private final void R3(hh7 hh7Var) {
    }

    private final void S2(vf2 vf2Var) {
    }

    private final void V2(vf2 vf2Var) {
    }

    private final void W2(vf2 vf2Var) {
    }

    private final void X0(vf2 vf2Var) {
    }

    private final void X1(vf2 vf2Var) {
    }

    private final void Z0(vf2 vf2Var) {
    }

    private final void Z1(vf2 vf2Var) {
    }

    private final void f3(String str) {
    }

    private final void g3(String str) {
    }

    private final void l3(vf2 vf2Var) {
    }

    private final void m3(vf2 vf2Var) {
    }

    private final void p1(vf2 vf2Var) {
    }

    private final void p2(vf2 vf2Var) {
    }

    private final void p3(vf2 vf2Var) {
    }

    private final void q2(vf2 vf2Var) {
    }

    private final void q3(vf2 vf2Var) {
    }

    private final void r0(vf2 vf2Var) {
    }

    private final void r2(vf2 vf2Var) {
    }

    private final void r3(hh7 hh7Var) {
    }

    private final void s1(vf2 vf2Var) {
    }

    private final void s2(vf2 vf2Var) {
    }

    private final void s3(hh7 hh7Var) {
    }

    private final void t3(vf2 vf2Var) {
    }

    private final void u3(vf2 vf2Var) {
    }

    private final void v0(vf2 vf2Var) {
    }

    private final void w0(vf2 vf2Var) {
    }

    private final void x3(vf2 vf2Var) {
    }

    private final void y1(eh7 eh7Var) {
    }

    private final void y3(vf2 vf2Var) {
    }

    private final void z0(vf2 vf2Var) {
    }

    @Override // ad4
    public final void p(byte[] bArr) {
    }

    @Override // ad4
    public final void s(xef xefVar) {
    }

    private final void B3(vf2 vf2Var, boolean z) {
    }

    private final void D3(vf2 vf2Var, boolean z) {
    }

    private final void F3(vf2 vf2Var, boolean z) {
    }

    private final void H1(vf2 vf2Var, ct0 ct0Var) {
    }

    private final void J2(String str, String str2) {
    }

    private final void K2(String str, String str2) {
    }

    private final void M1(vf2 vf2Var, ct0 ct0Var) {
    }

    private final void R1(vf2 vf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void S(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void T1(vf2 vf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void U0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void W0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void X(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void f2(vf2 vf2Var, int i) {
    }

    private final void g2(vf2 vf2Var, int i) {
    }

    private final void h3(vf2 vf2Var, long j) {
    }

    private final void i3(vf2 vf2Var, long j) {
    }

    private final void n2(vf2 vf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void o2(vf2 vf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void v2(vf2 vf2Var, int i) {
    }

    private final void v3(vf2 vf2Var, hj8 hj8Var) {
    }

    private final void w2(vf2 vf2Var, int i) {
    }

    private final void w3(vf2 vf2Var, hj8 hj8Var) {
    }

    private final void z3(vf2 vf2Var, boolean z) {
    }

    @Override // ad4
    public final void C(byte[] bArr, ew8 ew8Var) {
    }

    @Override // l95
    public final void G0(n95 n95Var, long j) {
    }

    private final void A2(vf2 vf2Var, float f2, float f3) {
    }

    private final void A3(vf2 vf2Var, boolean z, boolean z2) {
    }

    private final void C3(vf2 vf2Var, boolean z, boolean z2) {
    }

    private final void E3(vf2 vf2Var, boolean z, boolean z2) {
    }

    private final void G3(vf2 vf2Var, boolean z, boolean z2) {
    }

    private final void L2(vf2 vf2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void M(vf2 vf2Var, float f2, float f3) {
    }

    private final void M2(vf2 vf2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void N(vf2 vf2Var, float f2, float f3) {
    }

    private final void T2(vf2 vf2Var, float f2, float f3) {
    }

    private final void U2(vf2 vf2Var, float f2, float f3) {
    }

    private final void Z2(vf2 vf2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void a2(vf2 vf2Var, int i, int i2) {
    }

    private final void a3(vf2 vf2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void b2(vf2 vf2Var, int i, int i2) {
    }

    private final void d1(vf2 vf2Var, TLObject tLObject, boolean z) {
    }

    private final void m1(vf2 vf2Var, TLObject tLObject, boolean z) {
    }

    private final void n3(vf2 vf2Var, float f2, float f3) {
    }

    private final void o3(vf2 vf2Var, float f2, float f3) {
    }

    private final void z2(vf2 vf2Var, float f2, float f3) {
    }

    private final void B2(vf2 vf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void C2(vf2 vf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void b3(vf2 vf2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void c3(vf2 vf2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void d3(vf2 vf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void e3(vf2 vf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void t2(vf2 vf2Var, float f2, float f3, boolean z) {
    }

    private final void u2(vf2 vf2Var, float f2, float f3, boolean z) {
    }

    private final void D2(vf2 vf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void E2(vf2 vf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void F2(vf2 vf2Var, int i, float f2, float f3, boolean z) {
    }

    private final void G2(vf2 vf2Var, int i, float f2, float f3, boolean z) {
    }

    private final void j3(vf2 vf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void k3(vf2 vf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void b1(vf2 vf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void c1(vf2 vf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void H3(hh7 hh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void I3(hh7 hh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
