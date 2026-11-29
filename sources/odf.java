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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class odf implements zr2, qqa, z5c, m61, as2, f4a, rea, p40, n83, to6, j94, vc2, hx9, qt7, am1 {
    public static odf F;
    public static odf b;
    public final /* synthetic */ byte a;
    public static final odf c = new odf(1);
    public static final odf d = new odf(2);
    public static final /* synthetic */ odf e = new odf(3);
    public static final /* synthetic */ odf f = new odf(4);
    public static final odf h = new odf(5);
    public static final odf n = new odf(6);
    public static final odf r = new odf(7);
    public static final /* synthetic */ odf s = new odf(8);
    public static final odf w = new odf(9);
    public static final odf x = new odf(10);
    public static final odf y = new odf(11);
    public static final odf E = new odf(12);

    public /* synthetic */ odf(byte b2) {
        this.a = b2;
    }

    public static String B0(dk5 dk5Var) {
        String str = dk5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) dk5Var.a().get("alt");
            return (str2 == null || str2.length() == 0) ? "￼" : str2;
        }
        if ("iframe".equals(str)) {
            return " ";
        }
        return null;
    }

    public static synchronized void D0() {
        synchronized (odf.class) {
            if (b == null) {
                b = new odf((byte) 0);
            }
        }
    }

    public static String x0() {
        UUID randomUUID = UUID.randomUUID();
        ByteBuffer wrap = ByteBuffer.wrap(new byte[17]);
        wrap.putLong(randomUUID.getMostSignificantBits());
        wrap.putLong(randomUUID.getLeastSignificantBits());
        byte[] array = wrap.array();
        byte b2 = array[0];
        array[16] = b2;
        array[0] = (byte) ((15 & b2) | op7.w1);
        return new String(Base64.encode(array, 11), Charset.defaultCharset()).substring(0, 22);
    }

    public static aea z0(i7f i7fVar) {
        boolean z = false;
        return new aea(System.currentTimeMillis() + 3600000, new g40(8), new j10(true, z, z), 10.0d, 1.2d, 60);
    }

    @Override // vc2
    public final boolean A1(hn hnVar) {
        return false;
    }

    @Override // qt7
    public final s1a D() {
        return new qd0(-9223372036854775807L);
    }

    @Override // vc2
    public final boolean E(bd2 bd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // vc2
    public final boolean G0(bd2 bd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // vc2
    public final og8 J1() {
        return null;
    }

    @Override // vc2
    public final boolean K() {
        return false;
    }

    @Override // vc2
    public final boolean L1(long j) {
        return false;
    }

    @Override // vc2
    public final boolean M() {
        return false;
    }

    @Override // vc2
    public final String M0(bd2 bd2Var) {
        return null;
    }

    @Override // vc2
    public final int N() {
        return 0;
    }

    @Override // vc2
    public final int P(bd2 bd2Var) {
        return 0;
    }

    @Override // vc2
    public final boolean P0(bd2 bd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // to6
    public final boolean R(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // vc2
    public final boolean R1(s67 s67Var) {
        return true;
    }

    @Override // vc2
    public final iw1 S() {
        return null;
    }

    @Override // to6
    public final int V() {
        return MediaCodecList.getCodecCount();
    }

    @Override // vc2
    public final boolean V1(bd2 bd2Var, TLRPC.User user) {
        return false;
    }

    @Override // vc2
    public final boolean W1(bd2 bd2Var) {
        return false;
    }

    @Override // vc2
    public final boolean Z() {
        return false;
    }

    @Override // am1
    public final long a() {
        return 0L;
    }

    @Override // vc2
    public final CharacterStyle a0(bd2 bd2Var) {
        return null;
    }

    @Override // z5c
    public final Object apply(Object obj) {
        ybf ybfVar = (ybf) obj;
        try {
            int i = ybfVar.i();
            byte[] bArr = new byte[i];
            gmf gmfVar = new gmf(i, bArr);
            sof a = pof.c.a(ybf.class);
            zee zeeVar = gmfVar.a;
            if (zeeVar == null) {
                zeeVar = new zee();
                Charset charset = dnf.a;
                zeeVar.a = gmfVar;
                gmfVar.a = zeeVar;
            }
            a.e(ybfVar, zeeVar);
            if (i - gmfVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            okb.h(te4.y("Serializing ", ybfVar.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    @Override // vc2
    public final boolean b() {
        return false;
    }

    @Override // zr2
    public final Object b0(hn2 hn2Var) {
        switch (this.a) {
            case 1:
                Object g = hn2Var.g(new z29(ol0.class, Executor.class));
                g.getClass();
                return new t64((Executor) g);
            case 2:
            default:
                return new kvd((k1e) hn2Var.a(k1e.class), (u64) hn2Var.a(u64.class));
            case 3:
                return new l1e((ni7) hn2Var.a(ni7.class));
        }
    }

    @Override // am1
    public final long c() {
        return 0L;
    }

    @Override // vc2
    public final boolean c0() {
        return false;
    }

    @Override // n83
    public final p83 createDataSource() {
        return new zb4(false);
    }

    @Override // to6
    public final MediaCodecInfo e(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // j94
    public final y4c e0(int i, int i2) {
        return new wp3();
    }

    @Override // as2
    public final List f(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (lr2 lr2Var : componentRegistrar.getComponents()) {
            String str = lr2Var.a;
            if (str != null) {
                t82 t82Var = new t82((Object) str, (Object) lr2Var, (byte) 9);
                Set set = lr2Var.b;
                Set set2 = lr2Var.c;
                byte b2 = lr2Var.d;
                boolean z = lr2Var.e;
                lr2Var = new lr2(str, set, set2, b2, z ? 1 : 0, t82Var, lr2Var.g);
            }
            arrayList.add(lr2Var);
        }
        return arrayList;
    }

    @Override // m61
    public final byte[] g(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // vc2
    public final boolean h() {
        byte b2 = this.a;
        return true;
    }

    @Override // am1
    public final boolean i0(dm1 dm1Var, float f2, float f3) {
        return false;
    }

    @Override // vc2
    public final boolean i1() {
        return false;
    }

    @Override // vc2
    public final boolean i2(int i) {
        return false;
    }

    @Override // vc2
    public final /* synthetic */ boolean j1(s67 s67Var) {
        return bq1.a(s67Var);
    }

    @Override // vc2
    public final boolean j2(bd2 bd2Var, s67 s67Var) {
        return false;
    }

    @Override // vc2
    public final boolean k0(bd2 bd2Var, boolean z) {
        return false;
    }

    @Override // vc2
    public final boolean k1(bd2 bd2Var, int i) {
        return false;
    }

    @Override // vc2
    public final dpb l2() {
        return null;
    }

    @Override // vc2
    public final boolean o0(bd2 bd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // qt7
    public final long p(kc3 kc3Var) {
        return -1L;
    }

    @Override // p40
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            no5.i("Illegal use of DownsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            no5.i(mk9.k(i3, "Illegal use of DownsampleAudioResampler. Channels:"));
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

    @Override // vc2
    public final boolean s0(bd2 bd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // vc2
    public final String t(long j) {
        return null;
    }

    @Override // rea
    public final aea t0(i7f i7fVar, JSONObject jSONObject) {
        return z0(i7fVar);
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return "NoDeclaredBrand";
            default:
                return super.toString();
        }
    }

    @Override // vc2
    public final void u1(bd2 bd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m11.u(bd2Var.getContext(), str);
    }

    @Override // to6
    public final boolean v(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // to6
    public final boolean v0() {
        return false;
    }

    @Override // am1
    public final e w() {
        return null;
    }

    @Override // vc2
    public final boolean w0(bd2 bd2Var) {
        return false;
    }

    @Override // vc2
    public final boolean w1() {
        return false;
    }

    @Override // vc2
    public final boolean y0(long j) {
        return false;
    }

    @Override // j94
    public final void B() {
    }

    @Override // vc2
    public final void Q0() {
    }

    @Override // vc2
    public final void d() {
    }

    @Override // vc2
    public final void d2() {
    }

    @Override // vc2
    public final void i() {
    }

    @Override // vc2
    public final void k2() {
    }

    @Override // vc2
    public final void q() {
    }

    @Override // vc2
    public final void r0() {
    }

    @Override // vc2
    public final void z1() {
    }

    @Override // vc2
    public final void A(bd2 bd2Var) {
    }

    @Override // vc2
    public final void C0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void G(bd2 bd2Var) {
    }

    @Override // vc2
    public final void G1(bd2 bd2Var) {
    }

    @Override // am1
    public final void I(long j) {
    }

    @Override // vc2
    public final void I1(bd2 bd2Var) {
    }

    @Override // am1
    public final void J(dm1 dm1Var) {
    }

    @Override // vc2
    public final void J0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void N0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void N1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void O(bd2 bd2Var) {
    }

    @Override // vc2
    public final void Q(bd2 bd2Var) {
    }

    @Override // vc2
    public final void T(s67 s67Var) {
    }

    @Override // vc2
    public final void T0(bd2 bd2Var) {
    }

    @Override // am1
    public final void X(dm1 dm1Var) {
    }

    @Override // vc2
    public final void X0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void Y(int i) {
    }

    @Override // vc2
    public final void Z0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void d0(s67 s67Var) {
    }

    @Override // vc2
    public final void e2(bd2 bd2Var) {
    }

    @Override // vc2
    public final void g0(String str) {
    }

    @Override // vc2
    public final void h1(bd2 bd2Var) {
    }

    @Override // am1
    public final void j(dm1 dm1Var) {
    }

    @Override // vc2
    public final void j0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void k(bd2 bd2Var) {
    }

    @Override // j94
    public final void m0(s1a s1aVar) {
    }

    @Override // vc2
    public final void m2(bd2 bd2Var) {
    }

    @Override // vc2
    public final void n1(p67 p67Var) {
    }

    @Override // am1
    public final void o(dm1 dm1Var) {
    }

    @Override // qt7
    public final void p0(long j) {
    }

    @Override // vc2
    public final void v1(bd2 bd2Var) {
    }

    @Override // am1
    public final void x(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override // vc2
    public final void A0(bd2 bd2Var, boolean z) {
    }

    @Override // am1
    public final void C(dm1 dm1Var, int i) {
    }

    @Override // vc2
    public final void I0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // vc2
    public final void K1(String str, String str2) {
    }

    @Override // vc2
    public final void M1(bd2 bd2Var, z58 z58Var) {
    }

    @Override // vc2
    public final void U(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // vc2
    public final void U1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // vc2
    public final void h0(bd2 bd2Var, int i) {
    }

    @Override // am1
    public final void l(dm1 dm1Var, String str) {
    }

    @Override // vc2
    public final void l0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // vc2
    public final void l1(bd2 bd2Var, boolean z) {
    }

    @Override // vc2
    public final void q1(bd2 bd2Var, int i) {
    }

    @Override // vc2
    public final void u0(bd2 bd2Var, long j) {
    }

    @Override // vc2
    public final void y1(bd2 bd2Var, ir0 ir0Var) {
    }

    @Override // vc2
    public final void F(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // vc2
    public final void F1(bd2 bd2Var, TLObject tLObject, boolean z) {
    }

    @Override // vc2
    public final void K0(bd2 bd2Var, float f2, float f3) {
    }

    @Override // vc2
    public final void L(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // vc2
    public final void a2(bd2 bd2Var, float f2, float f3) {
    }

    @Override // am1
    public final void f0(dm1 dm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // vc2
    public final void f1(bd2 bd2Var, float f2, float f3) {
    }

    @Override // vc2
    public final void h2(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override // am1
    public final void n(dm1 dm1Var, int i, int i2) {
    }

    @Override // vc2
    public final void n0(bd2 bd2Var, int i, int i2) {
    }

    @Override // am1
    public final void r(dm1 dm1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // vc2
    public final void r1(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override // vc2
    public final void u(bd2 bd2Var, float f2, float f3) {
    }

    @Override // vc2
    public final void W(bd2 bd2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // vc2
    public final void m(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // hx9
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // hx9
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override // vc2
    public final void q0(bd2 bd2Var, float f2, float f3, boolean z) {
    }

    @Override // vc2
    public final void z(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // vc2
    public final void H(bd2 bd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // vc2
    public final void U0(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // vc2
    public final void b1(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // am1
    public final void y(dm1 dm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // vc2
    public final void T1(bd2 bd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // vc2
    public final void t1(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
