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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pvf implements ju2, a63, qp9, tlc, spe, j85, zm0, SuccessContinuation, cc4, vjb, vzc, apd, a8b, ve2, o98 {
    public static pvf b;
    public final /* synthetic */ byte a;
    public static final pvf c = new pvf(1);
    public static final pvf d = new pvf(2);
    public static final pvf e = new pvf(3);
    public static final /* synthetic */ pvf f = new pvf(4);
    public static final pvf h = new pvf(5);
    public static final pvf n = new pvf(6);
    public static final /* synthetic */ pvf r = new pvf(7);
    public static final pvf s = new pvf(8);
    public static final pvf w = new pvf(9);
    public static final pvf x = new pvf(10);
    public static final /* synthetic */ pvf y = new pvf(11);
    public static final pvf H = new pvf(12);
    public static final /* synthetic */ pvf I = new pvf(13);

    public /* synthetic */ pvf(byte b2) {
        this.a = b2;
    }

    public static ml0 L(byte[][] bArr, int i) {
        int i2 = i << 1;
        ml0 ml0Var = new ml0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = ml0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (ml0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    ml0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return ml0Var;
    }

    public static byte[][] U3(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static void X3(String str) {
        if (str == null || str.length() == 0) {
            throw new q60("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
        }
        if (str.startsWith("sk_")) {
            throw new q60("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
    }

    public static synchronized void a4() {
        synchronized (pvf.class) {
            if (b == null) {
                b = new pvf((byte) 0);
            }
        }
    }

    @Override // ve2
    public final boolean A(bf2 bf2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override // vzc
    public final void B(boolean z, float[] fArr) {
        i60 i60Var = j6c.X4;
        if (i60Var == null) {
            i60Var = new i60();
            j6c.X4 = i60Var;
        }
        i60Var.d(z, fArr);
    }

    @Override // ve2
    public final void B0(bf2 bf2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // cc4
    public final int C() {
        return 1;
    }

    @Override // zm0
    public final int C1() {
        byte b2 = this.a;
        return 0;
    }

    @Override // ve2
    public final void D(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void D0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void D1(bf2 bf2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void E(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void E1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // cc4
    public final boolean G(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // zm0
    public final int G0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // ve2
    public final void G1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void H(bf2 bf2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final boolean H0(bf2 bf2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final qt8 H1() {
        byte b2 = this.a;
        return null;
    }

    @Override // ve2
    public final boolean I() {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final void I0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void J(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // zm0
    public final float J0() {
        byte b2 = this.a;
        return -1.0f;
    }

    @Override // ve2
    public final void J1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override // zm0
    public final float K0() {
        byte b2 = this.a;
        return -1.0f;
    }

    @Override // ve2
    public final boolean K1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final void L0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    public final void M(h94 h94Var) {
        h94Var.a(i8f.class, nke.a);
        h94Var.a(cjf.class, cxe.a);
        h94Var.a(j8f.class, rke.a);
        h94Var.a(b9f.class, cle.a);
        h94Var.a(p8f.class, ble.a);
        h94Var.a(x8f.class, lle.a);
        h94Var.a(n3f.class, jge.a);
        h94Var.a(k3f.class, fge.a);
        h94Var.a(k5f.class, mie.a);
        h94Var.a(thf.class, tue.a);
        h94Var.a(j3f.class, zfe.a);
        h94Var.a(b3f.class, tfe.a);
        h94Var.a(taf.class, hne.a);
        h94Var.a(zlf.class, uhe.a);
        h94Var.a(r4f.class, gie.a);
        h94Var.a(l4f.class, ohe.a);
        h94Var.a(uaf.class, pne.a);
        h94Var.a(ghf.class, due.a);
        h94Var.a(hhf.class, jue.a);
        h94Var.a(bhf.class, wte.a);
        h94Var.a(s9f.class, nme.a);
        h94Var.a(vlf.class, xbe.a);
        h94Var.a(aaf.class, sme.a);
        h94Var.a(cbf.class, une.a);
        h94Var.a(qbf.class, foe.a);
        h94Var.a(ibf.class, doe.a);
        h94Var.a(hbf.class, vne.a);
        h94Var.a(nef.class, wpe.a);
        h94Var.a(oef.class, bqe.a);
        h94Var.a(bff.class, nqe.a);
        h94Var.a(xef.class, hqe.a);
        h94Var.a(r9f.class, jme.a);
        h94Var.a(cff.class, sqe.a);
        h94Var.a(mff.class, zre.a);
        h94Var.a(rff.class, ese.a);
        h94Var.a(sff.class, ose.a);
        h94Var.a(sgf.class, kte.a);
        h94Var.a(rgf.class, qte.a);
        h94Var.a(ief.class, loe.a);
        h94Var.a(n6f.class, bke.a);
        h94Var.a(idf.class, hpe.a);
        h94Var.a(fcf.class, ape.a);
        h94Var.a(ydf.class, npe.a);
        h94Var.a(ohf.class, oue.a);
        h94Var.a(ojf.class, yxe.a);
        h94Var.a(a0f.class, vce.a);
        h94Var.a(nze.class, lce.a);
        h94Var.a(hze.class, gce.a);
        h94Var.a(sze.class, qce.a);
        h94Var.a(l0f.class, yde.a);
        h94Var.a(f0f.class, sde.a);
        h94Var.a(r0f.class, dee.a);
        h94Var.a(c1f.class, lee.a);
        h94Var.a(h1f.class, qee.a);
        h94Var.a(l1f.class, uee.a);
        h94Var.a(v1f.class, afe.a);
        h94Var.a(m4e.class, fbe.a);
        h94Var.a(y4e.class, nbe.a);
        h94Var.a(r4e.class, lbe.a);
        h94Var.a(u5f.class, pje.a);
        h94Var.a(s3f.class, qge.a);
        h94Var.a(k0e.class, h5e.a);
        h94Var.a(c0e.class, m5e.a);
        h94Var.a(z3f.class, bhe.a);
        h94Var.a(v0e.class, r5e.a);
        h94Var.a(q0e.class, w5e.a);
        h94Var.a(l2e.class, a8e.a);
        h94Var.a(f2e.class, g8e.a);
        h94Var.a(e1e.class, a6e.a);
        h94Var.a(z0e.class, g6e.a);
        h94Var.a(v2e.class, k8e.a);
        h94Var.a(o2e.class, p8e.a);
        h94Var.a(c3e.class, y8e.a);
        h94Var.a(a3e.class, c9e.a);
        h94Var.a(j4e.class, tae.a);
        h94Var.a(g4e.class, zae.a);
        h94Var.a(n3e.class, i9e.a);
        h94Var.a(h3e.class, q9e.a);
        h94Var.a(u3e.class, y9e.a);
        h94Var.a(r3e.class, eae.a);
        h94Var.a(alf.class, mve.a);
        h94Var.a(wjf.class, uge.a);
        h94Var.a(nkf.class, eme.a);
        h94Var.a(jkf.class, zle.a);
        h94Var.a(akf.class, zhe.a);
        h94Var.a(vkf.class, eve.a);
        h94Var.a(okf.class, yue.a);
        h94Var.a(blf.class, rve.a);
        h94Var.a(bkf.class, qie.a);
        h94Var.a(mlf.class, hye.a);
        h94Var.a(llf.class, nye.a);
        h94Var.a(ilf.class, gye.a);
        h94Var.a(uhf.class, jwe.a);
        h94Var.a(p5f.class, xie.a);
        h94Var.a(v6f.class, hke.a);
        h94Var.a(cze.class, bce.a);
        h94Var.a(w4f.class, lie.a);
        h94Var.a(z5f.class, vje.a);
        h94Var.a(f4f.class, hhe.a);
        h94Var.a(l9f.class, ule.a);
        h94Var.a(c9f.class, qle.a);
        h94Var.a(wzd.class, e5e.a);
        h94Var.a(djf.class, ixe.a);
        h94Var.a(njf.class, uxe.a);
        h94Var.a(kjf.class, nxe.a);
        h94Var.a(wye.class, rbe.a);
        h94Var.a(v2f.class, mfe.a);
        h94Var.a(o2f.class, gfe.a);
        h94Var.a(w1f.class, ffe.a);
        h94Var.a(faf.class, wme.a);
        h94Var.a(oaf.class, dne.a);
        h94Var.a(gaf.class, cne.a);
        h94Var.a(b2e.class, n7e.a);
        h94Var.a(w1e.class, t7e.a);
        h94Var.a(bgf.class, pse.a);
        h94Var.a(mgf.class, ete.a);
        h94Var.a(fgf.class, tse.a);
        h94Var.a(ggf.class, dte.a);
        h94Var.a(c4e.class, kae.a);
        h94Var.a(x3e.class, qae.a);
        h94Var.a(pif.class, wwe.a);
        h94Var.a(lif.class, qwe.a);
    }

    @Override // ve2
    public final void M0(bf2 bf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void M1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // zm0
    public final int O() {
        byte b2 = this.a;
        return 0;
    }

    @Override // ve2
    public final boolean O1(ug7 ug7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // ve2
    public final int P() {
        byte b2 = this.a;
        return 0;
    }

    @Override // ve2
    public final String P0(bf2 bf2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // ve2
    public final void P1(bf2 bf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void Q(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void Q0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void Q1(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final int R(bf2 bf2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // ve2
    public final boolean R0(bf2 bf2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final boolean R1(bf2 bf2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final void S(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void S0() {
        byte b2 = this.a;
    }

    @Override // ve2
    public final jx1 T() {
        byte b2 = this.a;
        return null;
    }

    @Override // ve2
    public final void T0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void U(ug7 ug7Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void U0(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final boolean U1(bf2 bf2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final void V(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void W(bf2 bf2Var, lb8 lb8Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void W0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void W1(bf2 bf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void X(bf2 bf2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void X1() {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void Y(int i) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void Y0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void Y1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override // cc4
    public final Map a(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // ve2
    public final CharacterStyle a0(bf2 bf2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // ve2
    public final void a1(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void a2(bf2 bf2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // qp9
    public final void accept(Object obj, Object obj2) {
        jq6 jq6Var = c5e.H;
        exd exdVar = (exd) ((l7g) obj).k();
        exdVar.W(exdVar.R(), 19);
        ((TaskCompletionSource) obj2).setResult(Boolean.TRUE);
    }

    @Override // tlc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // ve2
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final boolean b2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // cc4
    public final bc4 c() {
        throw new IllegalStateException();
    }

    @Override // ve2
    public final boolean c0() {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final boolean c2(bf2 bf2Var, ug7 ug7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // vjb
    public final Exception d(Status status) {
        int i = status.a;
        int i2 = status.a;
        String str = status.b;
        if (i == 8) {
            if (str == null) {
                str = rpe.a(i2);
            }
            return new p50(str);
        }
        if (str == null) {
            str = rpe.a(i2);
        }
        return new wp4(str);
    }

    @Override // ve2
    public final void d0(ug7 ug7Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void d2() {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void e0(String str) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final l4c e2() {
        byte b2 = this.a;
        return null;
    }

    @Override // vzc
    public final boolean f() {
        i60 i60Var = j6c.X4;
        if (i60Var == null) {
            i60Var = new i60();
            j6c.X4 = i60Var;
        }
        return i60Var.i != null;
    }

    @Override // ve2
    public final void f0(bf2 bf2Var, int i) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void f1(bf2 bf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void f2(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // a8b
    public final StackTraceElement[] g(StackTraceElement[] stackTraceElementArr) {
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

    @Override // ve2
    public final void g1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void h0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final boolean h1() {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final boolean i() {
        byte b2 = this.a;
        return true;
    }

    @Override // ve2
    public final /* synthetic */ boolean i1(ug7 ug7Var) {
        byte b2 = this.a;
        return fr1.a(ug7Var);
    }

    @Override // zm0
    public final int j() {
        byte b2 = this.a;
        return 0;
    }

    @Override // ve2
    public final boolean j0(bf2 bf2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final boolean j1(bf2 bf2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final void k() {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void k0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void k1(bf2 bf2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // cc4
    public final qz4 l(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // ve2
    public final void l0(bf2 bf2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void l1(rg7 rg7Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void m(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final boolean m0(bf2 bf2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // cc4
    public final byte[] n() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // zm0
    public final float n1() {
        byte b2 = this.a;
        return 0.0f;
    }

    @Override // cc4
    public final void o(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // ve2
    public final void o0(bf2 bf2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // zm0
    public final int o1() {
        byte b2 = this.a;
        return 0;
    }

    @Override // ve2
    public final void p(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void p0() {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void p1(bf2 bf2Var, int i) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final boolean q0(bf2 bf2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final void q1(bf2 bf2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void r() {
        byte b2 = this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0547  */
    @Override // apd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ml0 r0(String str, vg0 vg0Var, EnumMap enumMap) {
        int i;
        c94 c94Var;
        my3 my3Var;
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
        if (vg0Var != vg0.c) {
            nn6.j(vg0Var, "Can only encode PDF_417, but got ");
            return null;
        }
        c94 c94Var2 = c94.d;
        boolean parseBoolean = enumMap.containsKey(c94Var2) ? Boolean.parseBoolean(enumMap.get(c94Var2).toString()) : false;
        c94 c94Var3 = c94.e;
        if (enumMap.containsKey(c94Var3)) {
            String obj = enumMap.get(c94Var3).toString();
            if (obj == null) {
                ild.c("Name is null");
            } else if (!obj.equals("AUTO")) {
                if (obj.equals("TEXT")) {
                    i = 2;
                } else if (obj.equals("BYTE")) {
                    i = 3;
                } else if (obj.equals("NUMERIC")) {
                    i = 4;
                } else {
                    nn6.k("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                }
                c94Var = c94.f;
                if (enumMap.containsKey(c94Var)) {
                    enumMap.get(c94Var).getClass();
                    nhc.g();
                    return null;
                }
                c94 c94Var4 = c94.c;
                int parseInt = enumMap.containsKey(c94Var4) ? Integer.parseInt(enumMap.get(c94Var4).toString()) : 30;
                c94 c94Var5 = c94.a;
                int parseInt2 = enumMap.containsKey(c94Var5) ? Integer.parseInt(enumMap.get(c94Var5).toString()) : 2;
                c94 c94Var6 = c94.b;
                Charset forName = enumMap.containsKey(c94Var6) ? Charset.forName(enumMap.get(c94Var6).toString()) : null;
                c94 c94Var7 = c94.h;
                boolean z5 = enumMap.containsKey(c94Var7) && Boolean.parseBoolean(enumMap.get(c94Var7).toString());
                if (parseInt2 < 0 || parseInt2 > 8) {
                    nn6.k("Error correction level must be between 0 and 8!");
                    return null;
                }
                int i8 = 1 << (parseInt2 + 1);
                byte[] bArr = p98.a;
                if (str.isEmpty()) {
                    throw new p50("Empty message not allowed");
                }
                if (2 == i) {
                    p98.a(v18.K1, str, "Consider specifying Compaction.AUTO instead of Compaction.TEXT");
                }
                if (forName == null && !z5) {
                    p98.a(v18.d4, str, "Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
                }
                StringBuilder sb = new StringBuilder(str.length());
                if (z5) {
                    my3Var = new ye1(str, forName);
                } else {
                    cv3 cv3Var = new cv3((byte) 1);
                    cv3Var.b = str;
                    Charset charset = p98.e;
                    if (forName == null) {
                        forName = charset;
                        my3Var = cv3Var;
                    } else {
                        my3Var = cv3Var;
                        if (!charset.equals(forName)) {
                            rm1 a = rm1.a(forName);
                            my3Var = cv3Var;
                            if (a != null) {
                                p98.f(a.a[0], sb);
                                my3Var = cv3Var;
                            }
                        }
                    }
                }
                int length = my3Var.length();
                int F = wz8.F(i);
                if (F == 1) {
                    z = parseBoolean;
                    p98.e(0, length, 0, my3Var, sb);
                } else if (F == 2) {
                    z = parseBoolean;
                    if (z5) {
                        p98.c(0, my3Var.length(), 0, my3Var, sb);
                    } else {
                        byte[] bytes = my3Var.toString().getBytes(forName);
                        p98.b(bytes.length, 1, sb, bytes);
                    }
                } else if (F != 3) {
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    loop0: while (i9 < length) {
                        while (i9 < length) {
                            if (my3Var.b(i9)) {
                                p98.f(my3Var.a(i9), sb);
                                i9++;
                            } else {
                                int length2 = my3Var.length();
                                char c4 = '0';
                                if (i9 < length2) {
                                    int i12 = i9;
                                    int i13 = 0;
                                    while (i12 < length2 && !my3Var.b(i12)) {
                                        char charAt3 = my3Var.charAt(i12);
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
                                    p98.d(my3Var, i9, i4, sb);
                                    i9 += i4;
                                    z3 = parseBoolean;
                                    z4 = z5;
                                    i10 = 2;
                                    i11 = 0;
                                } else {
                                    int length3 = my3Var.length();
                                    int i15 = i9;
                                    while (true) {
                                        z3 = parseBoolean;
                                        if (i15 >= length3) {
                                            z4 = z5;
                                            break;
                                        }
                                        int i16 = 0;
                                        while (i16 < i14 && i15 < length3 && !my3Var.b(i15)) {
                                            char charAt4 = my3Var.charAt(i15);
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
                                            if (my3Var.b(i15) || ((charAt2 = my3Var.charAt(i15)) != '\t' && charAt2 != '\n' && charAt2 != '\r' && (charAt2 < ' ' || charAt2 > '~'))) {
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
                                        int e2 = p98.e(i9, i5, i6, my3Var, sb);
                                        i9 += i5;
                                        i11 = e2;
                                    } else {
                                        Charset charset2 = z4 ? null : forName;
                                        CharsetEncoder newEncoder = charset2 == null ? null : charset2.newEncoder();
                                        int length4 = my3Var.length();
                                        int i17 = i9;
                                        while (i17 < length4) {
                                            int i18 = i17;
                                            int i19 = 0;
                                            while (i19 < 13 && !my3Var.b(i18) && (charAt = my3Var.charAt(i18)) >= '0' && charAt <= '9' && (i18 = i17 + (i19 = i19 + 1)) < length4) {
                                            }
                                            if (i19 >= 13) {
                                                break;
                                            }
                                            if (newEncoder != null && !newEncoder.canEncode(my3Var.charAt(i17))) {
                                                char charAt5 = my3Var.charAt(i17);
                                                throw new p50("Non-encodable character detected: " + charAt5 + " (Unicode: " + ((int) charAt5) + ')');
                                            }
                                            i17++;
                                        }
                                        int i20 = i17 - i9;
                                        if (i20 == 0) {
                                            i20 = 1;
                                        }
                                        byte[] bytes2 = z4 ? null : my3Var.subSequence(i9, i9 + i20).toString().getBytes(forName);
                                        if (bytes2 != null ? bytes2.length == 1 : i20 == 1) {
                                            if (i10 == 0) {
                                                if (z4) {
                                                    p98.c(i9, 1, 0, my3Var, sb);
                                                } else {
                                                    p98.b(1, 0, sb, bytes2);
                                                }
                                                i9 += i20;
                                            }
                                        }
                                        if (z4) {
                                            p98.c(i9, i9 + i20, i10, my3Var, sb);
                                        } else {
                                            p98.b(bytes2.length, i10, sb, bytes2);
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
                    p98.d(my3Var, 0, length, sb);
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
                            throw new p50("Unable to fit message in columns");
                        }
                        int i29 = iArr2[c2];
                        int i30 = iArr2[c3];
                        int i31 = (i29 * i30) - i8 > length5 + 1 ? (r5 - length5) - 1 : 0;
                        if (length5 + i8 + 1 > 929) {
                            throw new p50("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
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
                            nn6.k("Error correction level must be between 0 and 8!");
                            return null;
                        }
                        char[] cArr = new char[i8];
                        int length6 = sb4.length();
                        for (int i34 = 0; i34 < length6; i34++) {
                            int i35 = i8 - 1;
                            int charAt6 = (sb4.charAt(i34) + cArr[i35]) % 929;
                            while (true) {
                                iArr = f2e.a;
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
                        wg0 wg0Var = new wg0();
                        wg0Var.d = new xg0[i30];
                        for (int i37 = 0; i37 < i30; i37++) {
                            ((xg0[]) wg0Var.d)[i37] = new xg0(((i29 + 4) * 17) + 1);
                        }
                        wg0Var.c = i29 * 17;
                        wg0Var.b = i30;
                        wg0Var.a = -1;
                        String concat = sb4.concat(sb6);
                        int i38 = 0;
                        for (int i39 = 0; i39 < i30; i39++) {
                            int i40 = i39 % 3;
                            wg0Var.a++;
                            c2e.a(130728, 17, wg0Var.b());
                            if (i40 == 0) {
                                int i41 = (i39 / 3) * 30;
                                i2 = wz8.g(i30, 1, 3, i41);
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
                            int[][] iArr3 = c2e.a;
                            c2e.a(iArr3[i40][i2], 17, wg0Var.b());
                            for (int i47 = 0; i47 < i29; i47++) {
                                c2e.a(iArr3[i40][concat.charAt(i38)], 17, wg0Var.b());
                                i38++;
                            }
                            if (z) {
                                c2e.a(260649, 1, wg0Var.b());
                            } else {
                                c2e.a(iArr3[i40][i3], 17, wg0Var.b());
                                c2e.a(260649, 18, wg0Var.b());
                            }
                        }
                        byte[][] d2 = wg0Var.d(1, 4);
                        if (d2[0].length < d2.length) {
                            d2 = U3(d2);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int min = Math.min(0 / d2[0].length, 0 / d2.length);
                        if (min <= 1) {
                            return L(d2, parseInt);
                        }
                        byte[][] d3 = wg0Var.d(min, min << 2);
                        if (z2) {
                            d3 = U3(d3);
                        }
                        return L(d3, parseInt);
                    }
                }
                c2 = 0;
                c3 = 1;
                if (iArr2 != null) {
                }
            }
            i = 0;
            c94Var = c94.f;
            if (enumMap.containsKey(c94Var)) {
            }
        }
        i = 1;
        c94Var = c94.f;
        if (enumMap.containsKey(c94Var)) {
        }
    }

    @Override // ve2
    public final void r1(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // cc4
    public final byte[] s(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // ve2
    public final void s1(bf2 bf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        l21.u(bf2Var.getContext(), str);
    }

    @Override // ve2
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // ve2
    public final void t0(bf2 bf2Var, long j) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void t1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        return Tasks.forResult(Boolean.TRUE);
    }

    @Override // cc4
    public final void u(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // ve2
    public final boolean u0(bf2 bf2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final boolean u1() {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final void v(bf2 bf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final int v0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // ve2
    public final void v1(bf2 bf2Var, hs0 hs0Var) {
        byte b2 = this.a;
    }

    @Override // cc4
    public final ac4 w(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override // ju2
    public final Object x(pp2 pp2Var) {
        switch (this.a) {
            case 1:
                Object i = pp2Var.i(new kg9(if6.class, Executor.class));
                i.getClass();
                return new lb4((Executor) i);
            default:
                return new lje((ts7) pp2Var.b(ts7.class));
        }
    }

    @Override // ve2
    public final void y(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final void y1() {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void z(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // zm0
    public final int z0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // ve2
    public final boolean z1(cn cnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // spe
    public final Object zza() {
        jq6 jq6Var = m7g.n;
        jq6 jq6Var2 = nf1.l;
        mif.e("Must be called from the main thread.");
        nf1 nf1Var = nf1.n;
        mif.h(nf1Var);
        mif.e("Must be called from the main thread.");
        return nf1Var.e.a;
    }

    private final void A0() {
    }

    private final void C2() {
    }

    private final void D2() {
    }

    private final void O3() {
    }

    private final void P3() {
    }

    private final void S3() {
    }

    private final void T3() {
    }

    private final void V0() {
    }

    private final void X0() {
    }

    private final void Y3() {
    }

    private final void Z3() {
    }

    private final void c3() {
    }

    private final void d3() {
    }

    private final void x0() {
    }

    @Override // j85
    public final void h() {
    }

    @Override // cc4
    public final void release() {
    }

    private final void C3(bf2 bf2Var) {
    }

    private final void D3(bf2 bf2Var) {
    }

    private final void E0(bf2 bf2Var) {
    }

    private final void F0(bf2 bf2Var) {
    }

    private final void L1(bf2 bf2Var) {
    }

    private final void M2(bf2 bf2Var) {
    }

    private final void N0(bf2 bf2Var) {
    }

    private final void N1(bf2 bf2Var) {
    }

    private final void N2(bf2 bf2Var) {
    }

    private final void O0(bf2 bf2Var) {
    }

    private final void Q3(int i) {
    }

    private final void R3(int i) {
    }

    private final void S1(rg7 rg7Var) {
    }

    private final void S2(bf2 bf2Var) {
    }

    private final void T1(rg7 rg7Var) {
    }

    private final void T2(bf2 bf2Var) {
    }

    private final void U2(bf2 bf2Var) {
    }

    private final void V1(bf2 bf2Var) {
    }

    private final void V2(bf2 bf2Var) {
    }

    private final void V3(ug7 ug7Var) {
    }

    private final void W2(bf2 bf2Var) {
    }

    private final void W3(ug7 ug7Var) {
    }

    private final void X2(bf2 bf2Var) {
    }

    private final void Z1(bf2 bf2Var) {
    }

    private final void a3(bf2 bf2Var) {
    }

    private final void b1(bf2 bf2Var) {
    }

    private final void b3(bf2 bf2Var) {
    }

    private final void c1(bf2 bf2Var) {
    }

    private final void i2(bf2 bf2Var) {
    }

    private final void j2(bf2 bf2Var) {
    }

    private final void k3(String str) {
    }

    private final void l3(String str) {
    }

    private final void m2(bf2 bf2Var) {
    }

    private final void n2(bf2 bf2Var) {
    }

    private final void q3(bf2 bf2Var) {
    }

    private final void r3(bf2 bf2Var) {
    }

    private final void u2(bf2 bf2Var) {
    }

    private final void u3(bf2 bf2Var) {
    }

    private final void v2(bf2 bf2Var) {
    }

    private final void v3(bf2 bf2Var) {
    }

    private final void w1(bf2 bf2Var) {
    }

    private final void w2(bf2 bf2Var) {
    }

    private final void w3(ug7 ug7Var) {
    }

    private final void x1(bf2 bf2Var) {
    }

    private final void x2(bf2 bf2Var) {
    }

    private final void x3(ug7 ug7Var) {
    }

    private final void y3(bf2 bf2Var) {
    }

    private final void z3(bf2 bf2Var) {
    }

    @Override // cc4
    public final void e(uu6 uu6Var) {
    }

    @Override // cc4
    public final void q(byte[] bArr) {
    }

    private final void A2(bf2 bf2Var, int i) {
    }

    private final void A3(bf2 bf2Var, lb8 lb8Var) {
    }

    private final void B2(bf2 bf2Var, int i) {
    }

    private final void B3(bf2 bf2Var, lb8 lb8Var) {
    }

    private final void E3(bf2 bf2Var, boolean z) {
    }

    private final void G3(bf2 bf2Var, boolean z) {
    }

    private final void I3(bf2 bf2Var, boolean z) {
    }

    private final void K3(bf2 bf2Var, boolean z) {
    }

    private final void O2(String str, String str2) {
    }

    private final void P2(String str, String str2) {
    }

    private final void e1(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void g2(bf2 bf2Var, hs0 hs0Var) {
    }

    private final void h2(bf2 bf2Var, hs0 hs0Var) {
    }

    private final void i0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void k2(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void l2(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void m1(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void m3(bf2 bf2Var, long j) {
    }

    private final void n3(bf2 bf2Var, long j) {
    }

    private final void q2(bf2 bf2Var, int i) {
    }

    private final void r2(bf2 bf2Var, int i) {
    }

    private final void s2(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void t2(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void w0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // cc4
    public final void F(byte[] bArr, wv8 wv8Var) {
    }

    @Override // j85
    public final void Z0(l85 l85Var, long j) {
    }

    private final void E2(bf2 bf2Var, float f2, float f3) {
    }

    private final void F1(bf2 bf2Var, TLObject tLObject, boolean z) {
    }

    private final void F2(bf2 bf2Var, float f2, float f3) {
    }

    private final void F3(bf2 bf2Var, boolean z, boolean z2) {
    }

    private final void H3(bf2 bf2Var, boolean z, boolean z2) {
    }

    private final void I1(bf2 bf2Var, TLObject tLObject, boolean z) {
    }

    private final void J3(bf2 bf2Var, boolean z, boolean z2) {
    }

    private final void L3(bf2 bf2Var, boolean z, boolean z2) {
    }

    private final void N(bf2 bf2Var, float f2, float f3) {
    }

    private final void Q2(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void R2(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void Y2(bf2 bf2Var, float f2, float f3) {
    }

    private final void Z2(bf2 bf2Var, float f2, float f3) {
    }

    private final void e3(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void f3(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void g0(bf2 bf2Var, float f2, float f3) {
    }

    private final void o2(bf2 bf2Var, int i, int i2) {
    }

    private final void p2(bf2 bf2Var, int i, int i2) {
    }

    private final void s3(bf2 bf2Var, float f2, float f3) {
    }

    private final void t3(bf2 bf2Var, float f2, float f3) {
    }

    private final void G2(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void H2(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void g3(bf2 bf2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void h3(bf2 bf2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void i3(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void j3(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void y2(bf2 bf2Var, float f2, float f3, boolean z) {
    }

    private final void z2(bf2 bf2Var, float f2, float f3, boolean z) {
    }

    private final void I2(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void J2(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void K2(bf2 bf2Var, int i, float f2, float f3, boolean z) {
    }

    private final void L2(bf2 bf2Var, int i, float f2, float f3, boolean z) {
    }

    private final void o3(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void p3(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void A1(bf2 bf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void B1(bf2 bf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void M3(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void N3(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
