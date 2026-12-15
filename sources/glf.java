// default package

import android.graphics.RectF;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.style.CharacterStyle;
import android.util.Base64;
import com.google.firebase.components.ComponentRegistrar;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class glf implements et2, lxa, gdc, y61, ft2, maa, fla, y40, aa3, nt6, eb4, sd2, n3a, uz7, im1 {
    public static glf F;
    public static glf b;
    public final /* synthetic */ byte a;
    public static final glf c = new glf(1);
    public static final glf d = new glf(2);
    public static final /* synthetic */ glf e = new glf(3);
    public static final /* synthetic */ glf f = new glf(4);
    public static final glf h = new glf(5);
    public static final glf n = new glf(6);
    public static final glf r = new glf(7);
    public static final /* synthetic */ glf s = new glf(8);
    public static final glf w = new glf(9);
    public static final glf x = new glf(10);
    public static final glf y = new glf(11);
    public static final glf E = new glf(12);

    public /* synthetic */ glf(byte b2) {
        this.a = b2;
    }

    public static String V() {
        UUID randomUUID = UUID.randomUUID();
        ByteBuffer wrap = ByteBuffer.wrap(new byte[17]);
        wrap.putLong(randomUUID.getMostSignificantBits());
        wrap.putLong(randomUUID.getLeastSignificantBits());
        byte[] array = wrap.array();
        byte b2 = array[0];
        array[16] = b2;
        array[0] = (byte) ((15 & b2) | sv7.w1);
        return new String(Base64.encode(array, 11), Charset.defaultCharset()).substring(0, 22);
    }

    public static oka i0(aff affVar) {
        boolean z = false;
        return new oka(System.currentTimeMillis() + 3600000, new p40(8), new r10(true, z, z), 10.0d, 1.2d, 60);
    }

    public static String j0(to5 to5Var) {
        String str = to5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) to5Var.a().get("alt");
            return (str2 == null || str2.length() == 0) ? "￼" : str2;
        }
        if ("iframe".equals(str)) {
            return " ";
        }
        return null;
    }

    public static synchronized void p0() {
        synchronized (glf.class) {
            if (b == null) {
                b = new glf((byte) 0);
            }
        }
    }

    @Override // sd2
    public final /* synthetic */ boolean A1(bb7 bb7Var) {
        return ds1.a(bb7Var);
    }

    @Override // sd2
    public final boolean B1(yd2 yd2Var, int i) {
        return false;
    }

    @Override // sd2
    public final iwb B2() {
        return null;
    }

    @Override // sd2
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // sd2
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // et2
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 1:
                Object l = mo2Var.l(new n99(yl0.class, Executor.class));
                l.getClass();
                return new o84((Executor) l);
            case 2:
            default:
                return new d3e((d9e) mo2Var.a(d9e.class), (p84) mo2Var.a(p84.class));
            case 3:
                return new e9e((an7) mo2Var.a(an7.class));
        }
    }

    @Override // sd2
    public final boolean H0(yd2 yd2Var) {
        return false;
    }

    @Override // sd2
    public final int I0() {
        return 0;
    }

    @Override // sd2
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(yd2Var.getContext(), str);
    }

    @Override // sd2
    public final boolean M1() {
        return false;
    }

    @Override // sd2
    public final boolean N0(long j) {
        return false;
    }

    @Override // sd2
    public final boolean P() {
        return false;
    }

    @Override // sd2
    public final boolean R() {
        return false;
    }

    @Override // im1
    public final boolean S(lm1 lm1Var, float f2, float f3) {
        return false;
    }

    @Override // sd2
    public final boolean S1(bn bnVar) {
        return false;
    }

    @Override // nt6
    public final boolean U() {
        return false;
    }

    @Override // sd2
    public final int W() {
        return 0;
    }

    @Override // sd2
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // sd2
    public final int Y(yd2 yd2Var) {
        return 0;
    }

    @Override // sd2
    public final ym8 Y1() {
        return null;
    }

    @Override // im1
    public final long a() {
        return 0L;
    }

    @Override // sd2
    public final qw1 a0() {
        return null;
    }

    @Override // gdc
    public final Object apply(Object obj) {
        rjf rjfVar = (rjf) obj;
        try {
            int i = rjfVar.i();
            byte[] bArr = new byte[i];
            ztf ztfVar = new ztf(i, bArr);
            lwf a = iwf.c.a(rjf.class);
            tle tleVar = ztfVar.a;
            if (tleVar == null) {
                tleVar = new tle();
                Charset charset = wuf.a;
                tleVar.a = ztfVar;
                ztfVar.a = tleVar;
            }
            a.g(rjfVar, tleVar);
            if (i - ztfVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            pfc.h(jo4.x("Serializing ", rjfVar.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    @Override // sd2
    public final boolean b() {
        return false;
    }

    @Override // sd2
    public final boolean b2(long j) {
        return false;
    }

    @Override // im1
    public final long c() {
        return 0L;
    }

    @Override // aa3
    public final ca3 createDataSource() {
        return new we4(false);
    }

    @Override // nt6
    public final MediaCodecInfo d(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // ft2
    public final List e(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (qs2 qs2Var : componentRegistrar.getComponents()) {
            String str = qs2Var.a;
            if (str != null) {
                l92 l92Var = new l92((Object) str, (Object) qs2Var, (byte) 9);
                Set set = qs2Var.b;
                Set set2 = qs2Var.c;
                byte b2 = qs2Var.d;
                boolean z = qs2Var.e;
                qs2Var = new qs2(str, set, set2, b2, z ? 1 : 0, l92Var, qs2Var.g);
            }
            arrayList.add(qs2Var);
        }
        return arrayList;
    }

    @Override // sd2
    public final String e1(yd2 yd2Var) {
        return null;
    }

    @Override // y61
    public final byte[] f(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // sd2
    public final boolean f0() {
        return false;
    }

    @Override // sd2
    public final boolean f2(bb7 bb7Var) {
        return true;
    }

    @Override // uz7
    public final long g(yd3 yd3Var) {
        return -1L;
    }

    @Override // sd2
    public final CharacterStyle g0(yd2 yd2Var) {
        return null;
    }

    @Override // y40
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            hi6.j("Illegal use of DownsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            hi6.j(qs9.j(i3, "Illegal use of DownsampleAudioResampler. Channels:"));
            return;
        }
        int remaining = shortBuffer.remaining() / i3;
        int ceil = (int) Math.ceil((i2 / i) * remaining);
        int i4 = remaining - ceil;
        float f2 = ceil;
        float f3 = f2 / f2;
        float f4 = i4;
        float f5 = f4 / f4;
        while (ceil > 0 && i4 > 0) {
            if (f3 >= f5) {
                shortBuffer2.put(shortBuffer.get());
                if (i3 == 2) {
                    shortBuffer2.put(shortBuffer.get());
                }
                ceil--;
                f3 = ceil / f2;
            } else {
                shortBuffer.position(shortBuffer.position() + i3);
                i4--;
                f5 = i4 / f4;
            }
        }
    }

    @Override // fla
    public final oka h0(aff affVar, JSONObject jSONObject) {
        return i0(affVar);
    }

    @Override // nt6
    public final boolean i(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // uz7
    public final y7a j() {
        return new zd0(-9223372036854775807L);
    }

    @Override // sd2
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // sd2
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    @Override // nt6
    public final boolean k(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // sd2
    public final boolean k0() {
        return false;
    }

    @Override // sd2
    public final boolean k2(yd2 yd2Var) {
        return false;
    }

    @Override // nt6
    public final int l() {
        return MediaCodecList.getCodecCount();
    }

    @Override // sd2
    public final boolean m() {
        byte b2 = this.a;
        return true;
    }

    @Override // eb4
    public final fcc m0(int i, int i2) {
        return new pr3();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return "NoDeclaredBrand";
            default:
                return super.toString();
        }
    }

    @Override // sd2
    public final boolean u0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override // im1
    public final e v() {
        return null;
    }

    @Override // sd2
    public final boolean w2(int i) {
        return false;
    }

    @Override // sd2
    public final String x(long j) {
        return null;
    }

    @Override // sd2
    public final boolean y2(yd2 yd2Var, bb7 bb7Var) {
        return false;
    }

    @Override // sd2
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // sd2
    public final boolean z1() {
        return false;
    }

    @Override // eb4
    public final void C() {
    }

    @Override // sd2
    public final void D0() {
    }

    @Override // sd2
    public final void Q1() {
    }

    @Override // sd2
    public final void k1() {
    }

    @Override // sd2
    public final void q() {
    }

    @Override // sd2
    public final void s2() {
    }

    @Override // sd2
    public final void u() {
    }

    @Override // sd2
    public final void z2() {
    }

    @Override // im1
    public final void A(long j) {
    }

    @Override // sd2
    public final void E(yd2 yd2Var) {
    }

    @Override // sd2
    public final void E1(ya7 ya7Var) {
    }

    @Override // sd2
    public final void E2(yd2 yd2Var) {
    }

    @Override // im1
    public final void F(lm1 lm1Var) {
    }

    @Override // im1
    public final void I(lm1 lm1Var) {
    }

    @Override // sd2
    public final void K(yd2 yd2Var) {
    }

    @Override // im1
    public final void L(lm1 lm1Var) {
    }

    @Override // sd2
    public final void L1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void R0(yd2 yd2Var) {
    }

    @Override // uz7
    public final void T(long j) {
    }

    @Override // sd2
    public final void W1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void X(yd2 yd2Var) {
    }

    @Override // sd2
    public final void X1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void Z(yd2 yd2Var) {
    }

    @Override // sd2
    public final void a1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void b0(bb7 bb7Var) {
    }

    @Override // sd2
    public final void d2(yd2 yd2Var) {
    }

    @Override // sd2
    public final void e0(int i) {
    }

    @Override // sd2
    public final void f1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void l0(bb7 bb7Var) {
    }

    @Override // im1
    public final void n(lm1 lm1Var) {
    }

    @Override // sd2
    public final void n0(String str) {
    }

    @Override // sd2
    public final void n1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void p1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void r(yd2 yd2Var) {
    }

    @Override // im1
    public final void s(lm1 lm1Var) {
    }

    @Override // sd2
    public final void s1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void t0(yd2 yd2Var) {
    }

    @Override // sd2
    public final void t2(yd2 yd2Var) {
    }

    @Override // im1
    public final void w(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override // eb4
    public final void w0(y7a y7aVar) {
    }

    @Override // sd2
    public final void y1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void D1(yd2 yd2Var, boolean z) {
    }

    @Override // sd2
    public final void G0(yd2 yd2Var, long j) {
    }

    @Override // sd2
    public final void G1(yd2 yd2Var, int i) {
    }

    @Override // sd2
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
    }

    @Override // sd2
    public final void Q0(yd2 yd2Var, boolean z) {
    }

    @Override // sd2
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sd2
    public final void a2(String str, String str2) {
    }

    @Override // sd2
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // sd2
    public final void c2(yd2 yd2Var, ic8 ic8Var) {
    }

    @Override // sd2
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // im1
    public final void o(lm1 lm1Var, String str) {
    }

    @Override // sd2
    public final void o0(yd2 yd2Var, int i) {
    }

    @Override // sd2
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // im1
    public final void z(lm1 lm1Var, int i) {
    }

    @Override // sd2
    public final void B(yd2 yd2Var, float f2, float f3) {
    }

    @Override // sd2
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override // sd2
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // im1
    public final void M(vb2 vb2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // im1
    public final void O(lm1 lm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // sd2
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // sd2
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override // sd2
    public final void b1(yd2 yd2Var, float f2, float f3) {
    }

    @Override // im1
    public final void p(lm1 lm1Var, int i, int i2) {
    }

    @Override // sd2
    public final void q2(yd2 yd2Var, float f2, float f3) {
    }

    @Override // sd2
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override // sd2
    public final void w1(yd2 yd2Var, float f2, float f3) {
    }

    @Override // sd2
    public final void y0(yd2 yd2Var, int i, int i2) {
    }

    @Override // sd2
    public final void C0(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    @Override // sd2
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // sd2
    public final void d0(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // n3a
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // n3a
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override // sd2
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // sd2
    public final void N(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // sd2
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // sd2
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // im1
    public final void y(lm1 lm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // sd2
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // sd2
    public final void I1(bb7 bb7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
