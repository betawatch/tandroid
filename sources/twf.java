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
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class twf implements kv2, c73, iq9, pmc, yqe, q95, zn0, SuccessContinuation, gd4, ukb, u0d, gqd, y8b, wf2, ga8 {
    public static twf b;
    public final /* synthetic */ byte a;
    public static final twf c = new twf(1);
    public static final twf d = new twf(2);
    public static final twf e = new twf(3);
    public static final /* synthetic */ twf f = new twf(4);
    public static final twf h = new twf(5);
    public static final twf n = new twf(6);
    public static final /* synthetic */ twf r = new twf(7);
    public static final twf s = new twf(8);
    public static final twf w = new twf(9);
    public static final twf x = new twf(10);
    public static final /* synthetic */ twf y = new twf(11);
    public static final twf H = new twf(12);
    public static final /* synthetic */ twf I = new twf(13);

    public /* synthetic */ twf(byte b2) {
        this.a = b2;
    }

    public static mm0 K(byte[][] bArr, int i) {
        int i2 = i << 1;
        mm0 mm0Var = new mm0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = mm0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (mm0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    mm0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return mm0Var;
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
            throw new q70("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
        }
        if (str.startsWith("sk_")) {
            throw new q70("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
    }

    public static synchronized void V3() {
        synchronized (twf.class) {
            if (b == null) {
                b = new twf((byte) 0);
            }
        }
    }

    @Override // wf2
    public final boolean A(dg2 dg2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override // zn0
    public final int A1() {
        byte b2 = this.a;
        return 0;
    }

    @Override // gd4
    public final int B() {
        return 1;
    }

    @Override // wf2
    public final void B0(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void B1(dg2 dg2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void D(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void D1(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void E(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // zn0
    public final int E0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // wf2
    public final void F(dg2 dg2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final boolean F0(dg2 dg2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void F1(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final boolean G() {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final cu8 G1() {
        byte b2 = this.a;
        return null;
    }

    @Override // wf2
    public final void H(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void H0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void H1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final boolean I() {
        byte b2 = this.a;
        return false;
    }

    @Override // zn0
    public final float I0() {
        byte b2 = this.a;
        return -1.0f;
    }

    @Override // wf2
    public final boolean I1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // gd4
    public final boolean J(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // zn0
    public final float J0() {
        byte b2 = this.a;
        return -1.0f;
    }

    @Override // wf2
    public final void K0(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void K1(dg2 dg2Var, mj8 mj8Var) {
        byte b2 = this.a;
    }

    public final void L(ma4 ma4Var) {
        ma4Var.c(m9f.class, tle.a);
        ma4Var.c(gkf.class, hye.a);
        ma4Var.c(n9f.class, xle.a);
        ma4Var.c(faf.class, ime.a);
        ma4Var.c(t9f.class, hme.a);
        ma4Var.c(baf.class, rme.a);
        ma4Var.c(r4f.class, qhe.a);
        ma4Var.c(o4f.class, mhe.a);
        ma4Var.c(o6f.class, tje.a);
        ma4Var.c(xif.class, yve.a);
        ma4Var.c(n4f.class, ghe.a);
        ma4Var.c(f4f.class, ahe.a);
        ma4Var.c(xbf.class, noe.a);
        ma4Var.c(q1c.class, bje.a);
        ma4Var.c(v5f.class, nje.a);
        ma4Var.c(p5f.class, vie.a);
        ma4Var.c(ybf.class, voe.a);
        ma4Var.c(kif.class, jve.a);
        ma4Var.c(lif.class, ove.a);
        ma4Var.c(fif.class, cve.a);
        ma4Var.c(waf.class, tne.a);
        ma4Var.c(zmf.class, fde.a);
        ma4Var.c(ebf.class, yne.a);
        ma4Var.c(gcf.class, ape.a);
        ma4Var.c(ucf.class, lpe.a);
        ma4Var.c(mcf.class, jpe.a);
        ma4Var.c(lcf.class, bpe.a);
        ma4Var.c(rff.class, cre.a);
        ma4Var.c(sff.class, hre.a);
        ma4Var.c(fgf.class, tre.a);
        ma4Var.c(bgf.class, nre.a);
        ma4Var.c(vaf.class, pne.a);
        ma4Var.c(ggf.class, yre.a);
        ma4Var.c(qgf.class, fte.a);
        ma4Var.c(vgf.class, kte.a);
        ma4Var.c(wgf.class, ute.a);
        ma4Var.c(whf.class, que.a);
        ma4Var.c(vhf.class, wue.a);
        ma4Var.c(mff.class, rpe.a);
        ma4Var.c(r7f.class, ile.a);
        ma4Var.c(mef.class, nqe.a);
        ma4Var.c(jdf.class, gqe.a);
        ma4Var.c(cff.class, tqe.a);
        ma4Var.c(sif.class, tve.a);
        ma4Var.c(skf.class, dze.a);
        ma4Var.c(f1f.class, dee.a);
        ma4Var.c(s0f.class, tde.a);
        ma4Var.c(m0f.class, ode.a);
        ma4Var.c(x0f.class, yde.a);
        ma4Var.c(q1f.class, gfe.a);
        ma4Var.c(k1f.class, afe.a);
        ma4Var.c(w1f.class, kfe.a);
        ma4Var.c(h2f.class, sfe.a);
        ma4Var.c(m2f.class, xfe.a);
        ma4Var.c(q2f.class, bge.a);
        ma4Var.c(a3f.class, hge.a);
        ma4Var.c(s5e.class, mce.a);
        ma4Var.c(e6e.class, uce.a);
        ma4Var.c(x5e.class, sce.a);
        ma4Var.c(y6f.class, wke.a);
        ma4Var.c(w4f.class, xhe.a);
        ma4Var.c(p1e.class, n6e.a);
        ma4Var.c(h1e.class, s6e.a);
        ma4Var.c(d5f.class, iie.a);
        ma4Var.c(a2e.class, x6e.a);
        ma4Var.c(v1e.class, c7e.a);
        ma4Var.c(q3e.class, g9e.a);
        ma4Var.c(k3e.class, m9e.a);
        ma4Var.c(j2e.class, g7e.a);
        ma4Var.c(e2e.class, m7e.a);
        ma4Var.c(b4e.class, q9e.a);
        ma4Var.c(t3e.class, w9e.a);
        ma4Var.c(i4e.class, fae.a);
        ma4Var.c(g4e.class, jae.a);
        ma4Var.c(p5e.class, ace.a);
        ma4Var.c(m5e.class, gce.a);
        ma4Var.c(t4e.class, pae.a);
        ma4Var.c(n4e.class, xae.a);
        ma4Var.c(a5e.class, fbe.a);
        ma4Var.c(x4e.class, lbe.a);
        ma4Var.c(emf.class, rwe.a);
        ma4Var.c(alf.class, bie.a);
        ma4Var.c(rlf.class, kne.a);
        ma4Var.c(nlf.class, fne.a);
        ma4Var.c(elf.class, gje.a);
        ma4Var.c(zlf.class, jwe.a);
        ma4Var.c(slf.class, dwe.a);
        ma4Var.c(fmf.class, wwe.a);
        ma4Var.c(flf.class, xje.a);
        ma4Var.c(qmf.class, mze.a);
        ma4Var.c(gwb.class, sze.a);
        ma4Var.c(mmf.class, lze.a);
        ma4Var.c(yif.class, oxe.a);
        ma4Var.c(t6f.class, eke.a);
        ma4Var.c(z7f.class, ple.a);
        ma4Var.c(h0f.class, kde.a);
        ma4Var.c(a6f.class, sje.a);
        ma4Var.c(d7f.class, cle.a);
        ma4Var.c(j5f.class, oie.a);
        ma4Var.c(paf.class, ane.a);
        ma4Var.c(gaf.class, wme.a);
        ma4Var.c(b1e.class, k6e.a);
        ma4Var.c(hkf.class, nye.a);
        ma4Var.c(rkf.class, zye.a);
        ma4Var.c(okf.class, sye.a);
        ma4Var.c(b0f.class, zce.a);
        ma4Var.c(z3f.class, tge.a);
        ma4Var.c(s3f.class, nge.a);
        ma4Var.c(b3f.class, mge.a);
        ma4Var.c(jbf.class, coe.a);
        ma4Var.c(sbf.class, joe.a);
        ma4Var.c(kbf.class, ioe.a);
        ma4Var.c(g3e.class, t8e.a);
        ma4Var.c(b3e.class, z8e.a);
        ma4Var.c(fhf.class, vte.a);
        ma4Var.c(qhf.class, kue.a);
        ma4Var.c(jhf.class, zte.a);
        ma4Var.c(khf.class, jue.a);
        ma4Var.c(i5e.class, rbe.a);
        ma4Var.c(d5e.class, xbe.a);
        ma4Var.c(tjf.class, bye.a);
        ma4Var.c(pjf.class, vxe.a);
    }

    @Override // wf2
    public final void L0(dg2 dg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // u0d
    public final void M(boolean z, float[] fArr) {
        i70 i70Var = d7c.X4;
        if (i70Var == null) {
            i70Var = new i70();
            d7c.X4 = i70Var;
        }
        i70Var.d(z, fArr);
    }

    @Override // wf2
    public final void M1(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override // wf2
    public final String N0(dg2 dg2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // wf2
    public final void O(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void O0(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final int P(dg2 dg2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // wf2
    public final boolean P0(dg2 dg2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void Q(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void Q0() {
        byte b2 = this.a;
    }

    @Override // wf2
    public final boolean Q1(qh7 qh7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // wf2
    public final gy1 R() {
        byte b2 = this.a;
        return null;
    }

    @Override // wf2
    public final void R0(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void R1(dg2 dg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void S(qh7 qh7Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void S0(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void S1(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void T(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final boolean T1(dg2 dg2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void U(dg2 dg2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void U0(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void V(int i) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final boolean V1(dg2 dg2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final boolean W() {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void W0(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final CharacterStyle X(dg2 dg2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // wf2
    public final void Y0(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void Z1(dg2 dg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // gd4
    public final Map a(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // wf2
    public final boolean a0() {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void a2() {
        byte b2 = this.a;
    }

    @Override // iq9
    public final void accept(Object obj, Object obj2) {
        pr6 pr6Var = i6e.H;
        jyd jydVar = (jyd) ((o8g) obj).k();
        jydVar.W(jydVar.R(), 19);
        ((TaskCompletionSource) obj2).setResult(Boolean.TRUE);
    }

    @Override // pmc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // wf2
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void b0(qh7 qh7Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void b1(dg2 dg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void b2(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // gd4
    public final fd4 c() {
        throw new IllegalStateException();
    }

    @Override // wf2
    public final void c0(String str) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void c1(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // ukb
    public final Exception d(Status status) {
        int i = status.a;
        int i2 = status.a;
        String str = status.b;
        if (i == 8) {
            if (str == null) {
                str = b0f.a(i2);
            }
            return new p60(str);
        }
        if (str == null) {
            str = b0f.a(i2);
        }
        return new br4(str);
    }

    @Override // wf2
    public final void d0(dg2 dg2Var, int i) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final boolean d1() {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void d2(dg2 dg2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final /* synthetic */ boolean e1(qh7 qh7Var) {
        byte b2 = this.a;
        return bs1.a(qh7Var);
    }

    @Override // wf2
    public final boolean e2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final boolean f() {
        byte b2 = this.a;
        return true;
    }

    @Override // wf2
    public final void f0(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final boolean f1(dg2 dg2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final boolean f2(dg2 dg2Var, qh7 qh7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // gd4
    public final t05 g(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // wf2
    public final void g1(dg2 dg2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void g2() {
        byte b2 = this.a;
    }

    @Override // y8b
    public final StackTraceElement[] h(StackTraceElement[] stackTraceElementArr) {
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

    @Override // wf2
    public final boolean h0(dg2 dg2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final g5c h2() {
        byte b2 = this.a;
        return null;
    }

    @Override // zn0
    public final int i() {
        byte b2 = this.a;
        return 0;
    }

    @Override // wf2
    public final void i0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void i1(nh7 nh7Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void i2(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void j() {
        byte b2 = this.a;
    }

    @Override // zn0
    public final int j0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // wf2
    public final void k(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void k0(dg2 dg2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // zn0
    public final float k1() {
        byte b2 = this.a;
        return 0.0f;
    }

    @Override // gd4
    public final byte[] l() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // wf2
    public final boolean l0(dg2 dg2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // zn0
    public final int l1() {
        byte b2 = this.a;
        return 0;
    }

    @Override // wf2
    public final void m0(dg2 dg2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // gd4
    public final void n(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // wf2
    public final void n0() {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void n1(dg2 dg2Var, int i) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void o(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final boolean o0(dg2 dg2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void o1(dg2 dg2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0547  */
    @Override // gqd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mm0 p0(String str, wh0 wh0Var, EnumMap enumMap) {
        int i;
        ha4 ha4Var;
        sz3 sz3Var;
        boolean z;
        char c2;
        char c3;
        boolean z2;
        int i2;
        int i3;
        int[][] iArr;
        int i4;
        boolean z3;
        boolean z4;
        int i5;
        int i6;
        char charAt;
        int i7;
        char charAt2;
        if (wh0Var != wh0.c) {
            to6.i(wh0Var, "Can only encode PDF_417, but got ");
            return null;
        }
        ha4 ha4Var2 = ha4.d;
        boolean parseBoolean = enumMap.containsKey(ha4Var2) ? Boolean.parseBoolean(enumMap.get(ha4Var2).toString()) : false;
        ha4 ha4Var3 = ha4.e;
        if (enumMap.containsKey(ha4Var3)) {
            String obj = enumMap.get(ha4Var3).toString();
            if (obj == null) {
                pod.j("Name is null");
            } else if (!obj.equals("AUTO")) {
                if (obj.equals("TEXT")) {
                    i = 2;
                } else if (obj.equals("BYTE")) {
                    i = 3;
                } else if (obj.equals("NUMERIC")) {
                    i = 4;
                } else {
                    to6.k("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                }
                ha4Var = ha4.f;
                if (enumMap.containsKey(ha4Var)) {
                    enumMap.get(ha4Var).getClass();
                    qac.n();
                    return null;
                }
                ha4 ha4Var4 = ha4.c;
                int parseInt = enumMap.containsKey(ha4Var4) ? Integer.parseInt(enumMap.get(ha4Var4).toString()) : 30;
                ha4 ha4Var5 = ha4.a;
                int parseInt2 = enumMap.containsKey(ha4Var5) ? Integer.parseInt(enumMap.get(ha4Var5).toString()) : 2;
                ha4 ha4Var6 = ha4.b;
                Charset forName = enumMap.containsKey(ha4Var6) ? Charset.forName(enumMap.get(ha4Var6).toString()) : null;
                ha4 ha4Var7 = ha4.h;
                boolean z5 = enumMap.containsKey(ha4Var7) && Boolean.parseBoolean(enumMap.get(ha4Var7).toString());
                if (parseInt2 < 0 || parseInt2 > 8) {
                    to6.k("Error correction level must be between 0 and 8!");
                    return null;
                }
                int i8 = 1 << (parseInt2 + 1);
                byte[] bArr = ha8.a;
                if (str.isEmpty()) {
                    throw new p60("Empty message not allowed");
                }
                if (2 == i) {
                    ha8.a(v28.K1, str, "Consider specifying Compaction.AUTO instead of Compaction.TEXT");
                }
                if (forName == null && !z5) {
                    ha8.a(v28.d4, str, "Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
                }
                StringBuilder sb = new StringBuilder(str.length());
                if (z5) {
                    sz3Var = new wf1(str, forName);
                } else {
                    hw3 hw3Var = new hw3();
                    hw3Var.b = str;
                    Charset charset = ha8.e;
                    if (forName == null) {
                        forName = charset;
                        sz3Var = hw3Var;
                    } else {
                        sz3Var = hw3Var;
                        if (!charset.equals(forName)) {
                            nn1 a = nn1.a(forName);
                            sz3Var = hw3Var;
                            if (a != null) {
                                ha8.f(a.a[0], sb);
                                sz3Var = hw3Var;
                            }
                        }
                    }
                }
                int length = sz3Var.length();
                int F = k09.F(i);
                if (F == 1) {
                    z = parseBoolean;
                    ha8.e(0, length, 0, sz3Var, sb);
                } else if (F == 2) {
                    z = parseBoolean;
                    if (z5) {
                        ha8.c(0, sz3Var.length(), 0, sz3Var, sb);
                    } else {
                        byte[] bytes = sz3Var.toString().getBytes(forName);
                        ha8.b(bytes.length, 1, sb, bytes);
                    }
                } else if (F != 3) {
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    loop0: while (i9 < length) {
                        while (i9 < length) {
                            if (sz3Var.b(i9)) {
                                ha8.f(sz3Var.a(i9), sb);
                                i9++;
                            } else {
                                int length2 = sz3Var.length();
                                char c4 = '0';
                                if (i9 < length2) {
                                    int i12 = i9;
                                    int i13 = 0;
                                    while (i12 < length2 && !sz3Var.b(i12)) {
                                        char charAt3 = sz3Var.charAt(i12);
                                        if (charAt3 < c4 || charAt3 > '9') {
                                            break;
                                        }
                                        i13++;
                                        i12++;
                                        c4 = '0';
                                    }
                                    i4 = i13;
                                } else {
                                    i4 = 0;
                                }
                                int i14 = 13;
                                if (i4 >= 13) {
                                    sb.append((char) 902);
                                    ha8.d(sz3Var, i9, i4, sb);
                                    i9 += i4;
                                    z3 = parseBoolean;
                                    z4 = z5;
                                    i10 = 2;
                                    i11 = 0;
                                } else {
                                    int length3 = sz3Var.length();
                                    int i15 = i9;
                                    while (true) {
                                        z3 = parseBoolean;
                                        if (i15 >= length3) {
                                            z4 = z5;
                                            break;
                                        }
                                        int i16 = 0;
                                        while (i16 < i14 && i15 < length3 && !sz3Var.b(i15)) {
                                            char charAt4 = sz3Var.charAt(i15);
                                            z4 = z5;
                                            if (charAt4 < '0' || charAt4 > '9') {
                                                i7 = 13;
                                                break;
                                            }
                                            i16++;
                                            i15++;
                                            z5 = z4;
                                            i14 = 13;
                                        }
                                        z4 = z5;
                                        i7 = i14;
                                        if (i16 >= i7) {
                                            i5 = (i15 - i9) - i16;
                                            break;
                                        }
                                        if (i16 <= 0) {
                                            if (sz3Var.b(i15) || ((charAt2 = sz3Var.charAt(i15)) != '\t' && charAt2 != '\n' && charAt2 != '\r' && (charAt2 < ' ' || charAt2 > '~'))) {
                                                break;
                                            }
                                            i15++;
                                        }
                                        parseBoolean = z3;
                                        z5 = z4;
                                        i14 = 13;
                                    }
                                    i5 = i15 - i9;
                                    if (i5 >= 5 || i4 == length) {
                                        if (i10 != 0) {
                                            sb.append((char) 900);
                                            i6 = 0;
                                            i10 = 0;
                                        } else {
                                            i6 = i11;
                                        }
                                        int e2 = ha8.e(i9, i5, i6, sz3Var, sb);
                                        i9 += i5;
                                        i11 = e2;
                                    } else {
                                        Charset charset2 = z4 ? null : forName;
                                        CharsetEncoder newEncoder = charset2 == null ? null : charset2.newEncoder();
                                        int length4 = sz3Var.length();
                                        int i17 = i9;
                                        while (i17 < length4) {
                                            int i18 = i17;
                                            int i19 = 0;
                                            while (i19 < 13 && !sz3Var.b(i18) && (charAt = sz3Var.charAt(i18)) >= '0' && charAt <= '9' && (i18 = i17 + (i19 = i19 + 1)) < length4) {
                                            }
                                            if (i19 >= 13) {
                                                break;
                                            }
                                            if (newEncoder != null && !newEncoder.canEncode(sz3Var.charAt(i17))) {
                                                char charAt5 = sz3Var.charAt(i17);
                                                throw new p60("Non-encodable character detected: " + charAt5 + " (Unicode: " + ((int) charAt5) + ')');
                                            }
                                            i17++;
                                        }
                                        int i20 = i17 - i9;
                                        if (i20 == 0) {
                                            i20 = 1;
                                        }
                                        byte[] bytes2 = z4 ? null : sz3Var.subSequence(i9, i9 + i20).toString().getBytes(forName);
                                        if (bytes2 != null ? bytes2.length == 1 : i20 == 1) {
                                            if (i10 == 0) {
                                                if (z4) {
                                                    ha8.c(i9, 1, 0, sz3Var, sb);
                                                } else {
                                                    ha8.b(1, 0, sb, bytes2);
                                                }
                                                i9 += i20;
                                            }
                                        }
                                        if (z4) {
                                            ha8.c(i9, i9 + i20, i10, sz3Var, sb);
                                        } else {
                                            ha8.b(bytes2.length, i10, sb, bytes2);
                                        }
                                        i10 = 1;
                                        i11 = 0;
                                        i9 += i20;
                                    }
                                }
                                parseBoolean = z3;
                                z5 = z4;
                            }
                        }
                        break loop0;
                    }
                    z = parseBoolean;
                } else {
                    z = parseBoolean;
                    sb.append((char) 902);
                    ha8.d(sz3Var, 0, length, sb);
                }
                String sb2 = sb.toString();
                int length5 = sb2.length();
                float f2 = 0.0f;
                int[] iArr2 = null;
                int i21 = 2;
                int i22 = 2;
                while (true) {
                    if (i21 > 30) {
                        i21 = i22;
                        break;
                    }
                    int i23 = length5 + 1 + i8;
                    int i24 = i23 / i21;
                    int i25 = i24 + 1;
                    if (i21 * i25 < i23 + i21) {
                        i24 = i25;
                    }
                    if (i24 < 2) {
                        break;
                    }
                    if (i24 <= 30) {
                        float f3 = (((i21 * 17) + 69) * 0.357f) / (i24 * 2.0f);
                        if (iArr2 == null || Math.abs(f3 - 3.0f) <= Math.abs(f2 - 3.0f)) {
                            iArr2 = new int[]{i21, i24};
                            f2 = f3;
                        }
                    }
                    i22 = i21;
                    i21++;
                }
                if (iArr2 == null) {
                    int i26 = length5 + 1 + i8;
                    int i27 = i26 / i21;
                    int i28 = i27 + 1;
                    if (i21 * i28 < i26 + i21) {
                        i27 = i28;
                    }
                    if (i27 < 2) {
                        c2 = 0;
                        c3 = 1;
                        iArr2 = new int[]{2, 2};
                        if (iArr2 != null) {
                            throw new p60("Unable to fit message in columns");
                        }
                        int i29 = iArr2[c2];
                        int i30 = iArr2[c3];
                        int i31 = (i29 * i30) - i8 > length5 + 1 ? (r5 - length5) - 1 : 0;
                        if (length5 + i8 + 1 > 929) {
                            throw new p60("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
                        }
                        int i32 = length5 + i31 + 1;
                        StringBuilder sb3 = new StringBuilder(i32);
                        sb3.append((char) i32);
                        sb3.append(sb2);
                        for (int i33 = 0; i33 < i31; i33++) {
                            sb3.append((char) 900);
                        }
                        String sb4 = sb3.toString();
                        if (parseInt2 < 0 || parseInt2 > 8) {
                            to6.k("Error correction level must be between 0 and 8!");
                            return null;
                        }
                        char[] cArr = new char[i8];
                        int length6 = sb4.length();
                        for (int i34 = 0; i34 < length6; i34++) {
                            int i35 = i8 - 1;
                            int charAt6 = (sb4.charAt(i34) + cArr[i35]) % 929;
                            while (true) {
                                iArr = l3e.a;
                                if (i35 >= 1) {
                                    cArr[i35] = (char) ((cArr[i35 - 1] + (929 - ((iArr[parseInt2][i35] * charAt6) % 929))) % 929);
                                    i35--;
                                }
                            }
                            cArr[0] = (char) ((929 - ((charAt6 * iArr[parseInt2][0]) % 929)) % 929);
                        }
                        StringBuilder sb5 = new StringBuilder(i8);
                        for (int i36 = i8 - 1; i36 >= 0; i36--) {
                            char c5 = cArr[i36];
                            if (c5 != 0) {
                                cArr[i36] = (char) (929 - c5);
                            }
                            sb5.append(cArr[i36]);
                        }
                        String sb6 = sb5.toString();
                        xh0 xh0Var = new xh0();
                        xh0Var.d = new yh0[i30];
                        for (int i37 = 0; i37 < i30; i37++) {
                            ((yh0[]) xh0Var.d)[i37] = new yh0(((i29 + 4) * 17) + 1);
                        }
                        xh0Var.c = i29 * 17;
                        xh0Var.b = i30;
                        xh0Var.a = -1;
                        String concat = sb4.concat(sb6);
                        int i38 = 0;
                        for (int i39 = 0; i39 < i30; i39++) {
                            int i40 = i39 % 3;
                            xh0Var.a++;
                            k3e.a(130728, 17, xh0Var.b());
                            if (i40 == 0) {
                                int i41 = (i39 / 3) * 30;
                                i2 = k09.h(i30, 1, 3, i41);
                                i3 = (i29 - 1) + i41;
                            } else if (i40 == 1) {
                                int i42 = (i39 / 3) * 30;
                                int i43 = i30 - 1;
                                int i44 = (parseInt2 * 3) + i42 + (i43 % 3);
                                int i45 = i42 + (i43 / 3);
                                i2 = i44;
                                i3 = i45;
                            } else {
                                int i46 = (i39 / 3) * 30;
                                i2 = (i29 - 1) + i46;
                                i3 = (parseInt2 * 3) + i46 + ((i30 - 1) % 3);
                            }
                            int[][] iArr3 = k3e.a;
                            k3e.a(iArr3[i40][i2], 17, xh0Var.b());
                            for (int i47 = 0; i47 < i29; i47++) {
                                k3e.a(iArr3[i40][concat.charAt(i38)], 17, xh0Var.b());
                                i38++;
                            }
                            if (z) {
                                k3e.a(260649, 1, xh0Var.b());
                            } else {
                                k3e.a(iArr3[i40][i3], 17, xh0Var.b());
                                k3e.a(260649, 18, xh0Var.b());
                            }
                        }
                        byte[][] d2 = xh0Var.d(1, 4);
                        if (d2[0].length < d2.length) {
                            d2 = P3(d2);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int min = Math.min(0 / d2[0].length, 0 / d2.length);
                        if (min <= 1) {
                            return K(d2, parseInt);
                        }
                        byte[][] d3 = xh0Var.d(min, min << 2);
                        if (z2) {
                            d3 = P3(d3);
                        }
                        return K(d3, parseInt);
                    }
                }
                c2 = 0;
                c3 = 1;
                if (iArr2 != null) {
                }
            }
            i = 0;
            ha4Var = ha4.f;
            if (enumMap.containsKey(ha4Var)) {
            }
        }
        i = 1;
        ha4Var = ha4.f;
        if (enumMap.containsKey(ha4Var)) {
        }
    }

    @Override // wf2
    public final void p1(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void q() {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void q0(dg2 dg2Var, long j) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void q1(dg2 dg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        k31.u(dg2Var.getContext(), str);
    }

    @Override // gd4
    public final byte[] r(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // wf2
    public final boolean r0(dg2 dg2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void r1(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final String s(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // wf2
    public final int s0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // wf2
    public final boolean s1() {
        byte b2 = this.a;
        return false;
    }

    @Override // gd4
    public final void t(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // wf2
    public final void t1(dg2 dg2Var, gt0 gt0Var) {
        byte b2 = this.a;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        return Tasks.forResult(Boolean.TRUE);
    }

    @Override // u0d
    public final boolean u() {
        i70 i70Var = d7c.X4;
        if (i70Var == null) {
            i70Var = new i70();
            d7c.X4 = i70Var;
        }
        return i70Var.i != null;
    }

    @Override // wf2
    public final void v(dg2 dg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // kv2
    public final Object w(pq2 pq2Var) {
        switch (this.a) {
            case 1:
                Object g = pq2Var.g(new eh9(og6.class, Executor.class));
                g.getClass();
                return new pc4((Executor) g);
            default:
                return new ske((rt7) pq2Var.a(rt7.class));
        }
    }

    @Override // wf2
    public final boolean w0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void w1() {
        byte b2 = this.a;
    }

    @Override // gd4
    public final ed4 x(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override // zn0
    public final int x0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // wf2
    public final boolean x1(co coVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void y(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void z(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void z0(dg2 dg2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // yqe
    public final Object zza() {
        pr6 pr6Var = p8g.n;
        pr6 pr6Var2 = lg1.l;
        rjf.e("Must be called from the main thread.");
        lg1 lg1Var = lg1.n;
        rjf.h(lg1Var);
        rjf.e("Must be called from the main thread.");
        return lg1Var.e.a;
    }

    private final void D0() {
    }

    private final void J3() {
    }

    private final void K3() {
    }

    private final void M0() {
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

    private final void t0() {
    }

    private final void u0() {
    }

    private final void x2() {
    }

    private final void y2() {
    }

    @Override // q95
    public final void m() {
    }

    @Override // gd4
    public final void release() {
    }

    private final void A0(dg2 dg2Var) {
    }

    private final void C0(dg2 dg2Var) {
    }

    private final void C1(nh7 nh7Var) {
    }

    private final void E1(nh7 nh7Var) {
    }

    private final void H2(dg2 dg2Var) {
    }

    private final void I2(dg2 dg2Var) {
    }

    private final void J1(dg2 dg2Var) {
    }

    private final void L1(dg2 dg2Var) {
    }

    private final void L3(int i) {
    }

    private final void M3(int i) {
    }

    private final void N2(dg2 dg2Var) {
    }

    private final void O2(dg2 dg2Var) {
    }

    private final void P1(dg2 dg2Var) {
    }

    private final void P2(dg2 dg2Var) {
    }

    private final void Q2(dg2 dg2Var) {
    }

    private final void Q3(qh7 qh7Var) {
    }

    private final void R2(dg2 dg2Var) {
    }

    private final void R3(qh7 qh7Var) {
    }

    private final void S2(dg2 dg2Var) {
    }

    private final void T0(dg2 dg2Var) {
    }

    private final void U1(dg2 dg2Var) {
    }

    private final void V0(dg2 dg2Var) {
    }

    private final void V2(dg2 dg2Var) {
    }

    private final void W2(dg2 dg2Var) {
    }

    private final void Y1(dg2 dg2Var) {
    }

    private final void a1(dg2 dg2Var) {
    }

    private final void c2(dg2 dg2Var) {
    }

    private final void f3(String str) {
    }

    private final void g3(String str) {
    }

    private final void h1(dg2 dg2Var) {
    }

    private final void l3(dg2 dg2Var) {
    }

    private final void m3(dg2 dg2Var) {
    }

    private final void p2(dg2 dg2Var) {
    }

    private final void p3(dg2 dg2Var) {
    }

    private final void q2(dg2 dg2Var) {
    }

    private final void q3(dg2 dg2Var) {
    }

    private final void r2(dg2 dg2Var) {
    }

    private final void r3(qh7 qh7Var) {
    }

    private final void s2(dg2 dg2Var) {
    }

    private final void s3(qh7 qh7Var) {
    }

    private final void t3(dg2 dg2Var) {
    }

    private final void u3(dg2 dg2Var) {
    }

    private final void v0(dg2 dg2Var) {
    }

    private final void x3(dg2 dg2Var) {
    }

    private final void y0(dg2 dg2Var) {
    }

    private final void y1(dg2 dg2Var) {
    }

    private final void y3(dg2 dg2Var) {
    }

    private final void z1(dg2 dg2Var) {
    }

    @Override // gd4
    public final void e(bw6 bw6Var) {
    }

    @Override // gd4
    public final void p(byte[] bArr) {
    }

    private final void B3(dg2 dg2Var, boolean z) {
    }

    private final void D3(dg2 dg2Var, boolean z) {
    }

    private final void F3(dg2 dg2Var, boolean z) {
    }

    private final void J2(String str, String str2) {
    }

    private final void K2(String str, String str2) {
    }

    private final void N1(dg2 dg2Var, gt0 gt0Var) {
    }

    private final void O1(dg2 dg2Var, gt0 gt0Var) {
    }

    private final void W1(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void X0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void X1(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void Z0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void e0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void g0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void h3(dg2 dg2Var, long j) {
    }

    private final void i3(dg2 dg2Var, long j) {
    }

    private final void l2(dg2 dg2Var, int i) {
    }

    private final void m2(dg2 dg2Var, int i) {
    }

    private final void n2(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void o2(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void v2(dg2 dg2Var, int i) {
    }

    private final void v3(dg2 dg2Var, mj8 mj8Var) {
    }

    private final void w2(dg2 dg2Var, int i) {
    }

    private final void w3(dg2 dg2Var, mj8 mj8Var) {
    }

    private final void z3(dg2 dg2Var, boolean z) {
    }

    @Override // gd4
    public final void C(byte[] bArr, jw8 jw8Var) {
    }

    @Override // q95
    public final void G0(s95 s95Var, long j) {
    }

    private final void A2(dg2 dg2Var, float f2, float f3) {
    }

    private final void A3(dg2 dg2Var, boolean z, boolean z2) {
    }

    private final void C3(dg2 dg2Var, boolean z, boolean z2) {
    }

    private final void E3(dg2 dg2Var, boolean z, boolean z2) {
    }

    private final void G3(dg2 dg2Var, boolean z, boolean z2) {
    }

    private final void L2(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void M2(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void T2(dg2 dg2Var, float f2, float f3) {
    }

    private final void U2(dg2 dg2Var, float f2, float f3) {
    }

    private final void Y(dg2 dg2Var, float f2, float f3) {
    }

    private final void Z(dg2 dg2Var, float f2, float f3) {
    }

    private final void Z2(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void a3(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void j2(dg2 dg2Var, int i, int i2) {
    }

    private final void k2(dg2 dg2Var, int i, int i2) {
    }

    private final void n3(dg2 dg2Var, float f2, float f3) {
    }

    private final void o3(dg2 dg2Var, float f2, float f3) {
    }

    private final void u1(dg2 dg2Var, TLObject tLObject, boolean z) {
    }

    private final void v1(dg2 dg2Var, TLObject tLObject, boolean z) {
    }

    private final void z2(dg2 dg2Var, float f2, float f3) {
    }

    private final void B2(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void C2(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void b3(dg2 dg2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void c3(dg2 dg2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void d3(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void e3(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void t2(dg2 dg2Var, float f2, float f3, boolean z) {
    }

    private final void u2(dg2 dg2Var, float f2, float f3, boolean z) {
    }

    private final void D2(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void E2(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void F2(dg2 dg2Var, int i, float f2, float f3, boolean z) {
    }

    private final void G2(dg2 dg2Var, int i, float f2, float f3, boolean z) {
    }

    private final void j3(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void k3(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void j1(dg2 dg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void m1(dg2 dg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void H3(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void I3(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
