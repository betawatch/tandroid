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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class rof implements ct2, lza, xfc, v61, dt2, ica, gna, y40, v93, qu6, bb4, rd2, j5a, j18, fm1 {
    public static rof F;
    public static rof b;
    public final /* synthetic */ byte a;
    public static final rof c = new rof(1);
    public static final rof d = new rof(2);
    public static final /* synthetic */ rof e = new rof(3);
    public static final /* synthetic */ rof f = new rof(4);
    public static final rof h = new rof(5);
    public static final rof n = new rof(6);
    public static final rof r = new rof(7);
    public static final /* synthetic */ rof s = new rof(8);
    public static final rof w = new rof(9);
    public static final rof x = new rof(10);
    public static final rof y = new rof(11);
    public static final rof E = new rof(12);

    public /* synthetic */ rof(byte b2) {
        this.a = b2;
    }

    public static synchronized void C0() {
        synchronized (rof.class) {
            if (b == null) {
                b = new rof((byte) 0);
            }
        }
    }

    public static String m0() {
        UUID randomUUID = UUID.randomUUID();
        ByteBuffer wrap = ByteBuffer.wrap(new byte[17]);
        wrap.putLong(randomUUID.getMostSignificantBits());
        wrap.putLong(randomUUID.getLeastSignificantBits());
        byte[] array = wrap.array();
        byte b2 = array[0];
        array[16] = b2;
        array[0] = (byte) ((15 & b2) | xw7.w1);
        return new String(Base64.encode(array, 11), Charset.defaultCharset()).substring(0, 22);
    }

    public static nma o0(lif lifVar) {
        boolean z = false;
        return new nma(System.currentTimeMillis() + 3600000, new p40(8), new r10(true, z, z), 10.0d, 1.2d, 60);
    }

    public static String y0(gp5 gp5Var) {
        String str = gp5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) gp5Var.a().get("alt");
            return (str2 == null || str2.length() == 0) ? "￼" : str2;
        }
        if ("iframe".equals(str)) {
            return " ";
        }
        return null;
    }

    @Override // rd2
    public final boolean A0(yd2 yd2Var) {
        return false;
    }

    @Override // rd2
    public final int B0() {
        return 0;
    }

    @Override // qu6
    public final boolean D(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // rd2
    public final void D1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        s11.u(yd2Var.getContext(), str);
    }

    @Override // rd2
    public final boolean E(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // qu6
    public final int F() {
        return MediaCodecList.getCodecCount();
    }

    @Override // rd2
    public final boolean F1() {
        return false;
    }

    @Override // rd2
    public final boolean G0(long j) {
        return false;
    }

    @Override // ct2
    public final Object K(ko2 ko2Var) {
        switch (this.a) {
            case 1:
                Object j = ko2Var.j(new kb9(xl0.class, Executor.class));
                j.getClass();
                return new l84((Executor) j);
            case 2:
            default:
                return new o6e((nce) ko2Var.b(nce.class), (m84) ko2Var.b(m84.class));
            case 3:
                return new oce((eo7) ko2Var.b(eo7.class));
        }
    }

    @Override // rd2
    public final boolean K1(bn bnVar) {
        return false;
    }

    @Override // rd2
    public final boolean N() {
        return false;
    }

    @Override // rd2
    public final boolean P() {
        return false;
    }

    @Override // rd2
    public final boolean Q0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // fm1
    public final boolean R(im1 im1Var, float f2, float f3) {
        return false;
    }

    @Override // qu6
    public final boolean T() {
        return false;
    }

    @Override // rd2
    public final int U() {
        return 0;
    }

    @Override // rd2
    public final qo8 V1() {
        return null;
    }

    @Override // rd2
    public final int W(yd2 yd2Var) {
        return 0;
    }

    @Override // rd2
    public final String X0(yd2 yd2Var) {
        return null;
    }

    @Override // rd2
    public final boolean X1(long j) {
        return false;
    }

    @Override // rd2
    public final jw1 Y() {
        return null;
    }

    @Override // rd2
    public final boolean Z0(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // fm1
    public final long a() {
        return 0L;
    }

    @Override // xfc
    public final Object apply(Object obj) {
        cnf cnfVar = (cnf) obj;
        try {
            int i = cnfVar.i();
            byte[] bArr = new byte[i];
            jxf jxfVar = new jxf(i, bArr);
            vzf a = szf.c.a(cnf.class);
            yfe yfeVar = jxfVar.a;
            if (yfeVar == null) {
                yfeVar = new yfe();
                Charset charset = gyf.a;
                yfeVar.a = jxfVar;
                jxfVar.a = yfeVar;
            }
            a.g(cnfVar, yfeVar);
            if (i - jxfVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            xhc.h(ho4.x("Serializing ", cnfVar.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    @Override // rd2
    public final boolean b() {
        return false;
    }

    @Override // fm1
    public final long c() {
        return 0L;
    }

    @Override // v93
    public final x93 createDataSource() {
        return new te4(false);
    }

    @Override // qu6
    public final MediaCodecInfo d(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // dt2
    public final List e(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (os2 os2Var : componentRegistrar.getComponents()) {
            String str = os2Var.a;
            if (str != null) {
                g92 g92Var = new g92((Object) str, (Object) os2Var, (byte) 9);
                Set set = os2Var.b;
                Set set2 = os2Var.c;
                byte b2 = os2Var.d;
                boolean z = os2Var.e;
                os2Var = new os2(str, set, set2, b2, z ? 1 : 0, g92Var, os2Var.g);
            }
            arrayList.add(os2Var);
        }
        return arrayList;
    }

    @Override // rd2
    public final boolean e0() {
        return false;
    }

    @Override // rd2
    public final boolean e2(fc7 fc7Var) {
        return true;
    }

    @Override // v61
    public final byte[] f(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // rd2
    public final CharacterStyle f0(yd2 yd2Var) {
        return null;
    }

    @Override // j18
    public final long g(sd3 sd3Var) {
        return -1L;
    }

    @Override // gna
    public final nma g0(lif lifVar, JSONObject jSONObject) {
        return o0(lifVar);
    }

    @Override // y40
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            vi6.i("Illegal use of DownsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            vi6.i(nu9.k(i3, "Illegal use of DownsampleAudioResampler. Channels:"));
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

    @Override // rd2
    public final boolean h0() {
        return false;
    }

    @Override // rd2
    public final boolean h2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    @Override // rd2
    public final boolean i() {
        byte b2 = this.a;
        return true;
    }

    @Override // rd2
    public final boolean j2(yd2 yd2Var) {
        return false;
    }

    @Override // qu6
    public final boolean p(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // rd2
    public final boolean p0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override // fm1
    public final e q() {
        return null;
    }

    @Override // rd2
    public final boolean q1() {
        return false;
    }

    @Override // bb4
    public final wec r0(int i, int i2) {
        return new sr3();
    }

    @Override // rd2
    public final /* synthetic */ boolean r1(fc7 fc7Var) {
        return xr1.a(fc7Var);
    }

    @Override // rd2
    public final boolean s1(yd2 yd2Var, int i) {
        return false;
    }

    @Override // rd2
    public final boolean t0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return "NoDeclaredBrand";
            default:
                return super.toString();
        }
    }

    @Override // rd2
    public final boolean u2(int i) {
        return false;
    }

    @Override // rd2
    public final boolean v2(yd2 yd2Var, fc7 fc7Var) {
        return false;
    }

    @Override // rd2
    public final String w(long j) {
        return null;
    }

    @Override // j18
    public final v9a x() {
        return new zd0(-9223372036854775807L);
    }

    @Override // rd2
    public final boolean x0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // rd2
    public final ryb x2() {
        return null;
    }

    @Override // rd2
    public final void J1() {
    }

    @Override // rd2
    public final void a1() {
    }

    @Override // bb4
    public final void j0() {
    }

    @Override // rd2
    public final void k() {
    }

    @Override // rd2
    public final void q2() {
    }

    @Override // rd2
    public final void t() {
    }

    @Override // rd2
    public final void w0() {
    }

    @Override // rd2
    public final void w2() {
    }

    @Override // fm1
    public final void A(im1 im1Var) {
    }

    @Override // rd2
    public final void C(yd2 yd2Var) {
    }

    @Override // rd2
    public final void E1(yd2 yd2Var) {
    }

    @Override // rd2
    public final void H(yd2 yd2Var) {
    }

    @Override // fm1
    public final void I(im1 im1Var) {
    }

    @Override // fm1
    public final void J(im1 im1Var) {
    }

    @Override // rd2
    public final void L0(yd2 yd2Var) {
    }

    @Override // j18
    public final void S(long j) {
    }

    @Override // rd2
    public final void S1(yd2 yd2Var) {
    }

    @Override // rd2
    public final void U0(yd2 yd2Var) {
    }

    @Override // rd2
    public final void U1(yd2 yd2Var) {
    }

    @Override // rd2
    public final void V(yd2 yd2Var) {
    }

    @Override // rd2
    public final void X(yd2 yd2Var) {
    }

    @Override // rd2
    public final void Y0(yd2 yd2Var) {
    }

    @Override // rd2
    public final void Z(fc7 fc7Var) {
    }

    @Override // rd2
    public final void a2(yd2 yd2Var) {
    }

    @Override // rd2
    public final void b1(yd2 yd2Var) {
    }

    @Override // rd2
    public final void d0(int i) {
    }

    @Override // rd2
    public final void e1(yd2 yd2Var) {
    }

    @Override // rd2
    public final void g1(yd2 yd2Var) {
    }

    @Override // rd2
    public final void i0(fc7 fc7Var) {
    }

    @Override // fm1
    public final void j(im1 im1Var) {
    }

    @Override // rd2
    public final void k0(String str) {
    }

    @Override // fm1
    public final void n(im1 im1Var) {
    }

    @Override // rd2
    public final void n0(yd2 yd2Var) {
    }

    @Override // rd2
    public final void o(yd2 yd2Var) {
    }

    @Override // rd2
    public final void p1(yd2 yd2Var) {
    }

    @Override // rd2
    public final void r2(yd2 yd2Var) {
    }

    @Override // fm1
    public final void s(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override // bb4
    public final void u0(v9a v9aVar) {
    }

    @Override // rd2
    public final void v1(cc7 cc7Var) {
    }

    @Override // fm1
    public final void y(long j) {
    }

    @Override // rd2
    public final void y2(yd2 yd2Var) {
    }

    @Override // rd2
    public final void A1(yd2 yd2Var, int i) {
    }

    @Override // rd2
    public final void G1(yd2 yd2Var, pr0 pr0Var) {
    }

    @Override // rd2
    public final void J0(yd2 yd2Var, boolean z) {
    }

    @Override // rd2
    public final void R0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // rd2
    public final void W1(String str, String str2) {
    }

    @Override // rd2
    public final void a0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // rd2
    public final void b0(yd2 yd2Var, n68 n68Var) {
    }

    @Override // rd2
    public final void g2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // fm1
    public final void l(im1 im1Var, String str) {
    }

    @Override // rd2
    public final void l0(yd2 yd2Var, int i) {
    }

    @Override // rd2
    public final void q0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // rd2
    public final void t1(yd2 yd2Var, boolean z) {
    }

    @Override // fm1
    public final void v(im1 im1Var, int i) {
    }

    @Override // rd2
    public final void z0(yd2 yd2Var, long j) {
    }

    @Override // rd2
    public final void B1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override // rd2
    public final void G(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // fm1
    public final void M(ub2 ub2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // rd2
    public final void O(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // fm1
    public final void Q(im1 im1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // rd2
    public final void Q1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override // rd2
    public final void V0(yd2 yd2Var, float f2, float f3) {
    }

    @Override // fm1
    public final void m(im1 im1Var, int i, int i2) {
    }

    @Override // rd2
    public final void o1(yd2 yd2Var, float f2, float f3) {
    }

    @Override // rd2
    public final void p2(yd2 yd2Var, float f2, float f3) {
    }

    @Override // rd2
    public final void s0(yd2 yd2Var, int i, int i2) {
    }

    @Override // rd2
    public final void t2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override // rd2
    public final void z(yd2 yd2Var, float f2, float f3) {
    }

    @Override // rd2
    public final void B(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // rd2
    public final void c0(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // j5a
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // j5a
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override // rd2
    public final void r(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // rd2
    public final void v0(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    @Override // rd2
    public final void L(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // rd2
    public final void c1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // rd2
    public final void j1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // fm1
    public final void u(im1 im1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // rd2
    public final void f2(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // rd2
    public final void C1(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
