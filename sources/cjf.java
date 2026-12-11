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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class cjf implements ss2, yva, ebc, v61, ts2, d9a, rja, x40, m93, ps6, na4, nd2, d2a, ry7, jm1 {
    public static cjf F;
    public static cjf b;
    public final /* synthetic */ byte a;
    public static final cjf c = new cjf(1);
    public static final cjf d = new cjf(2);
    public static final /* synthetic */ cjf e = new cjf(3);
    public static final /* synthetic */ cjf f = new cjf(4);
    public static final cjf h = new cjf(5);
    public static final cjf n = new cjf(6);
    public static final cjf r = new cjf(7);
    public static final /* synthetic */ cjf s = new cjf(8);
    public static final cjf w = new cjf(9);
    public static final cjf x = new cjf(10);
    public static final cjf y = new cjf(11);
    public static final cjf E = new cjf(12);

    public /* synthetic */ cjf(byte b2) {
        this.a = b2;
    }

    public static synchronized void B0() {
        synchronized (cjf.class) {
            if (b == null) {
                b = new cjf((byte) 0);
            }
        }
    }

    public static String t0() {
        UUID randomUUID = UUID.randomUUID();
        ByteBuffer wrap = ByteBuffer.wrap(new byte[17]);
        wrap.putLong(randomUUID.getMostSignificantBits());
        wrap.putLong(randomUUID.getLeastSignificantBits());
        byte[] array = wrap.array();
        byte b2 = array[0];
        array[16] = b2;
        array[0] = (byte) ((15 & b2) | ru7.w1);
        return new String(Base64.encode(array, 11), Charset.defaultCharset()).substring(0, 22);
    }

    public static aja w0(wcf wcfVar) {
        boolean z = false;
        return new aja(System.currentTimeMillis() + 3600000, new o40(8), new r10(true, z, z), 10.0d, 1.2d, 60);
    }

    public static String y0(vn5 vn5Var) {
        String str = vn5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) vn5Var.a().get("alt");
            return (str2 == null || str2.length() == 0) ? "￼" : str2;
        }
        if ("iframe".equals(str)) {
            return " ";
        }
        return null;
    }

    @Override // ry7
    public final q6a C() {
        return new yd0(-9223372036854775807L);
    }

    @Override // nd2
    public final boolean D(td2 td2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // nd2
    public final boolean D1(an anVar) {
        return false;
    }

    @Override // nd2
    public final boolean G0(td2 td2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // nd2
    public final boolean J() {
        return false;
    }

    @Override // nd2
    public final ul8 J1() {
        return null;
    }

    @Override // ps6
    public final boolean K(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // nd2
    public final boolean L1(long j) {
        return false;
    }

    @Override // nd2
    public final boolean M() {
        return false;
    }

    @Override // nd2
    public final int N() {
        return 0;
    }

    @Override // nd2
    public final String O0(td2 td2Var) {
        return null;
    }

    @Override // nd2
    public final int P(td2 td2Var) {
        return 0;
    }

    @Override // nd2
    public final qw1 R() {
        return null;
    }

    @Override // nd2
    public final boolean R1(ca7 ca7Var) {
        return true;
    }

    @Override // nd2
    public final boolean S0(td2 td2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // ps6
    public final int U() {
        return MediaCodecList.getCodecCount();
    }

    @Override // nd2
    public final boolean V1(td2 td2Var, TLRPC.User user) {
        return false;
    }

    @Override // nd2
    public final boolean W1(td2 td2Var) {
        return false;
    }

    @Override // nd2
    public final boolean Y() {
        return false;
    }

    @Override // nd2
    public final CharacterStyle Z(td2 td2Var) {
        return null;
    }

    @Override // jm1
    public final long a() {
        return 0L;
    }

    @Override // ebc
    public final Object apply(Object obj) {
        nhf nhfVar = (nhf) obj;
        try {
            int i = nhfVar.i();
            byte[] bArr = new byte[i];
            urf urfVar = new urf(i, bArr);
            guf a = duf.c.a(nhf.class);
            r6d r6dVar = urfVar.a;
            if (r6dVar == null) {
                r6dVar = new r6d(urfVar);
            }
            a.g(nhfVar, r6dVar);
            if (i - urfVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            odc.g(ah4.y("Serializing ", nhfVar.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    @Override // nd2
    public final boolean b() {
        return false;
    }

    @Override // nd2
    public final boolean b0() {
        return false;
    }

    @Override // jm1
    public final long c() {
        return 0L;
    }

    @Override // m93
    public final o93 createDataSource() {
        return new fe4(false);
    }

    @Override // ps6
    public final MediaCodecInfo d(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // ss2
    public final Object d0(ao2 ao2Var) {
        switch (this.a) {
            case 1:
                Object f2 = ao2Var.f(new i89(yl0.class, Executor.class));
                f2.getClass();
                return new x74((Executor) f2);
            case 2:
            default:
                return new z0e((z6e) ao2Var.a(z6e.class), (y74) ao2Var.a(y74.class));
            case 3:
                return new a7e((zl7) ao2Var.a(zl7.class));
        }
    }

    @Override // ts2
    public final List e(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (es2 es2Var : componentRegistrar.getComponents()) {
            String str = es2Var.a;
            if (str != null) {
                l92 l92Var = new l92((Object) str, (Object) es2Var, (byte) 9);
                Set set = es2Var.b;
                Set set2 = es2Var.c;
                byte b2 = es2Var.d;
                boolean z = es2Var.e;
                es2Var = new es2(str, set, set2, b2, z ? 1 : 0, l92Var, es2Var.g);
            }
            arrayList.add(es2Var);
        }
        return arrayList;
    }

    @Override // jm1
    public final boolean e0(mm1 mm1Var, float f2, float f3) {
        return false;
    }

    @Override // nd2, jm1
    public final boolean f() {
        byte b2 = this.a;
        return true;
    }

    @Override // v61
    public final byte[] i(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // nd2
    public final boolean i2(int i) {
        return false;
    }

    @Override // nd2
    public final boolean j0(td2 td2Var, boolean z) {
        return false;
    }

    @Override // nd2
    public final boolean j2(td2 td2Var, ca7 ca7Var) {
        return false;
    }

    @Override // ps6
    public final boolean l0() {
        return false;
    }

    @Override // nd2
    public final mub l2() {
        return null;
    }

    @Override // nd2
    public final boolean m1() {
        return false;
    }

    @Override // nd2
    public final boolean n0(td2 td2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // nd2
    public final /* synthetic */ boolean n1(ca7 ca7Var) {
        return kq1.a(ca7Var);
    }

    @Override // ry7
    public final long o(kd3 kd3Var) {
        return -1L;
    }

    @Override // na4
    public final dac o0(int i, int i2) {
        return new yq3();
    }

    @Override // nd2
    public final boolean o1(td2 td2Var, int i) {
        return false;
    }

    @Override // x40
    public final void r(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            ih6.i("Illegal use of DownsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            ih6.i(gp9.k(i3, "Illegal use of DownsampleAudioResampler. Channels:"));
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

    @Override // nd2
    public final boolean r0(td2 td2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // ps6
    public final boolean s(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // nd2
    public final String t(long j) {
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return "NoDeclaredBrand";
            default:
                return super.toString();
        }
    }

    @Override // nd2
    public final boolean u0(td2 td2Var) {
        return false;
    }

    @Override // jm1
    public final e v() {
        return null;
    }

    @Override // nd2
    public final int v0() {
        return 0;
    }

    @Override // nd2
    public final boolean x0(long j) {
        return false;
    }

    @Override // nd2
    public final void x1(td2 td2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(td2Var.getContext(), str);
    }

    @Override // rja
    public final aja z0(wcf wcfVar, JSONObject jSONObject) {
        return w0(wcfVar);
    }

    @Override // nd2
    public final boolean z1() {
        return false;
    }

    @Override // na4
    public final void B() {
    }

    @Override // nd2
    public final void C1() {
    }

    @Override // nd2
    public final void T0() {
    }

    @Override // nd2
    public final void d2() {
    }

    @Override // nd2
    public final void g() {
    }

    @Override // nd2
    public final void k2() {
    }

    @Override // nd2
    public final void q() {
    }

    @Override // nd2
    public final void q0() {
    }

    @Override // nd2
    public final void C0(td2 td2Var) {
    }

    @Override // nd2
    public final void F(td2 td2Var) {
    }

    @Override // jm1
    public final void H(long j) {
    }

    @Override // nd2
    public final void H1(td2 td2Var) {
    }

    @Override // jm1
    public final void I(mm1 mm1Var) {
    }

    @Override // nd2
    public final void I1(td2 td2Var) {
    }

    @Override // nd2
    public final void K0(td2 td2Var) {
    }

    @Override // nd2
    public final void N1(td2 td2Var) {
    }

    @Override // nd2
    public final void O(td2 td2Var) {
    }

    @Override // nd2
    public final void P0(td2 td2Var) {
    }

    @Override // nd2
    public final void Q(td2 td2Var) {
    }

    @Override // na4
    public final void Q0(q6a q6aVar) {
    }

    @Override // nd2
    public final void S(ca7 ca7Var) {
    }

    @Override // jm1
    public final void W(mm1 mm1Var) {
    }

    @Override // nd2
    public final void X(int i) {
    }

    @Override // nd2
    public final void X0(td2 td2Var) {
    }

    @Override // nd2
    public final void b1(td2 td2Var) {
    }

    @Override // nd2
    public final void c0(ca7 ca7Var) {
    }

    @Override // nd2
    public final void d1(td2 td2Var) {
    }

    @Override // nd2
    public final void e2(td2 td2Var) {
    }

    @Override // nd2
    public final void f0(String str) {
    }

    @Override // jm1
    public final void h(mm1 mm1Var) {
    }

    @Override // ry7
    public final void h0(long j) {
    }

    @Override // nd2
    public final void i0(td2 td2Var) {
    }

    @Override // nd2
    public final void k(td2 td2Var) {
    }

    @Override // nd2
    public final void k1(td2 td2Var) {
    }

    @Override // jm1
    public final void m(mm1 mm1Var) {
    }

    @Override // nd2
    public final void m2(td2 td2Var) {
    }

    @Override // nd2
    public final void q1(z97 z97Var) {
    }

    @Override // jm1
    public final void w(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override // nd2
    public final void y1(td2 td2Var) {
    }

    @Override // nd2
    public final void z(td2 td2Var) {
    }

    @Override // jm1
    public final void A(mm1 mm1Var, int i) {
    }

    @Override // nd2
    public final void A0(td2 td2Var, boolean z) {
    }

    @Override // nd2
    public final void B1(td2 td2Var, rr0 rr0Var) {
    }

    @Override // nd2
    public final void I0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // nd2
    public final void K1(String str, String str2) {
    }

    @Override // nd2
    public final void M1(td2 td2Var, cb8 cb8Var) {
    }

    @Override // nd2
    public final void T(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // nd2
    public final void U1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // nd2
    public final void g0(td2 td2Var, int i) {
    }

    @Override // jm1
    public final void j(mm1 mm1Var, String str) {
    }

    @Override // nd2
    public final void k0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // nd2
    public final void p1(td2 td2Var, boolean z) {
    }

    @Override // nd2
    public final void s0(td2 td2Var, long j) {
    }

    @Override // nd2
    public final void u1(td2 td2Var, int i) {
    }

    @Override // nd2
    public final void E(td2 td2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // nd2
    public final void G1(td2 td2Var, TLObject tLObject, boolean z) {
    }

    @Override // nd2
    public final void L(td2 td2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // nd2
    public final void N0(td2 td2Var, float f2, float f3) {
    }

    @Override // jm1
    public final void a0(mm1 mm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // nd2
    public final void a2(td2 td2Var, float f2, float f3) {
    }

    @Override // nd2
    public final void h2(td2 td2Var, boolean z, boolean z2) {
    }

    @Override // nd2
    public final void j1(td2 td2Var, float f2, float f3) {
    }

    @Override // jm1
    public final void l(mm1 mm1Var, int i, int i2) {
    }

    @Override // nd2
    public final void m0(td2 td2Var, int i, int i2) {
    }

    @Override // jm1
    public final void p(mm1 mm1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // nd2
    public final void u(td2 td2Var, float f2, float f3) {
    }

    @Override // nd2
    public final void v1(td2 td2Var, boolean z, boolean z2) {
    }

    @Override // nd2
    public final void V(td2 td2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // nd2
    public final void n(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // d2a
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // d2a
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override // nd2
    public final void p0(td2 td2Var, float f2, float f3, boolean z) {
    }

    @Override // nd2
    public final void y(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // nd2
    public final void G(td2 td2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // nd2
    public final void Y0(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // nd2
    public final void f1(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // jm1
    public final void x(mm1 mm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // nd2
    public final void T1(td2 td2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // nd2
    public final void w1(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
