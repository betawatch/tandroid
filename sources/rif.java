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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rif implements os2, iva, qac, q61, ps2, q8a, dja, s40, j93, lr6, ka4, kd2, r1a, zx7, hm1 {
    public static rif F;
    public static rif b;
    public final /* synthetic */ byte a;
    public static final rif c = new rif(1);
    public static final rif d = new rif(2);
    public static final /* synthetic */ rif e = new rif(3);
    public static final /* synthetic */ rif f = new rif(4);
    public static final rif h = new rif(5);
    public static final rif n = new rif(6);
    public static final rif r = new rif(7);
    public static final /* synthetic */ rif s = new rif(8);
    public static final rif w = new rif(9);
    public static final rif x = new rif(10);
    public static final rif y = new rif(11);
    public static final rif E = new rif(12);

    public /* synthetic */ rif(byte b2) {
        this.a = b2;
    }

    public static synchronized void C0() {
        synchronized (rif.class) {
            if (b == null) {
                b = new rif((byte) 0);
            }
        }
    }

    public static String u0() {
        UUID randomUUID = UUID.randomUUID();
        ByteBuffer wrap = ByteBuffer.wrap(new byte[17]);
        wrap.putLong(randomUUID.getMostSignificantBits());
        wrap.putLong(randomUUID.getLeastSignificantBits());
        byte[] array = wrap.array();
        byte b2 = array[0];
        array[16] = b2;
        array[0] = (byte) ((15 & b2) | yt7.w1);
        return new String(Base64.encode(array, 11), Charset.defaultCharset()).substring(0, 22);
    }

    public static mia w0(lcf lcfVar) {
        boolean z = false;
        return new mia(System.currentTimeMillis() + 3600000, new j40(8), new n10(true, z, z), 10.0d, 1.2d, 60);
    }

    public static String y0(sm5 sm5Var) {
        String str = sm5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) sm5Var.a().get("alt");
            return (str2 == null || str2.length() == 0) ? "￼" : str2;
        }
        if ("iframe".equals(str)) {
            return " ";
        }
        return null;
    }

    @Override // dja
    public final mia A0(lcf lcfVar, JSONObject jSONObject) {
        return w0(lcfVar);
    }

    @Override // zx7
    public final c6a C() {
        return new td0(-9223372036854775807L);
    }

    @Override // kd2
    public final boolean C1(um umVar) {
        return false;
    }

    @Override // kd2
    public final boolean E(qd2 qd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // kd2
    public final boolean F0(qd2 qd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // kd2
    public final xk8 I1() {
        return null;
    }

    @Override // kd2
    public final boolean J() {
        return false;
    }

    @Override // kd2
    public final boolean K1(long j) {
        return false;
    }

    @Override // kd2
    public final boolean L() {
        return false;
    }

    @Override // kd2
    public final int M() {
        return 0;
    }

    @Override // kd2
    public final String N0(qd2 qd2Var) {
        return null;
    }

    @Override // kd2
    public final int O(qd2 qd2Var) {
        return 0;
    }

    @Override // lr6
    public final boolean Q(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // kd2
    public final boolean Q1(k97 k97Var) {
        return true;
    }

    @Override // kd2
    public final pw1 R() {
        return null;
    }

    @Override // kd2
    public final boolean R0(qd2 qd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // lr6
    public final int U() {
        return MediaCodecList.getCodecCount();
    }

    @Override // kd2
    public final boolean U1(qd2 qd2Var, TLRPC.User user) {
        return false;
    }

    @Override // kd2
    public final boolean V1(qd2 qd2Var) {
        return false;
    }

    @Override // kd2
    public final boolean Y() {
        return false;
    }

    @Override // kd2
    public final CharacterStyle Z(qd2 qd2Var) {
        return null;
    }

    @Override // hm1
    public final long a() {
        return 0L;
    }

    @Override // ka4
    public final p9c a0(int i, int i2) {
        return new wq3();
    }

    @Override // qac
    public final Object apply(Object obj) {
        chf chfVar = (chf) obj;
        try {
            int i = chfVar.i();
            byte[] bArr = new byte[i];
            jrf jrfVar = new jrf(i, bArr);
            vtf a = stf.c.a(chf.class);
            crd crdVar = jrfVar.a;
            if (crdVar == null) {
                crdVar = new crd();
                Charset charset = gsf.a;
                crdVar.a = jrfVar;
                jrfVar.a = crdVar;
            }
            a.c(chfVar, crdVar);
            if (i - jrfVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            lec.g(xg4.y("Serializing ", chfVar.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    @Override // kd2
    public final boolean b() {
        return false;
    }

    @Override // kd2
    public final boolean b0() {
        return false;
    }

    @Override // hm1
    public final long c() {
        return 0L;
    }

    @Override // j93
    public final l93 createDataSource() {
        return new ce4(false);
    }

    @Override // lr6
    public final MediaCodecInfo d(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // os2
    public final Object d0(vn2 vn2Var) {
        switch (this.a) {
            case 1:
                Object j = vn2Var.j(new l79(sl0.class, Executor.class));
                j.getClass();
                return new u74((Executor) j);
            case 2:
            default:
                return new n0e((n6e) vn2Var.b(n6e.class), (v74) vn2Var.b(v74.class));
            case 3:
                return new o6e((gl7) vn2Var.b(gl7.class));
        }
    }

    @Override // ps2
    public final List e(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (as2 as2Var : componentRegistrar.getComponents()) {
            String str = as2Var.a;
            if (str != null) {
                j92 j92Var = new j92((Object) str, (Object) as2Var, (byte) 9);
                Set set = as2Var.b;
                Set set2 = as2Var.c;
                byte b2 = as2Var.d;
                boolean z = as2Var.e;
                as2Var = new as2(str, set, set2, b2, z ? 1 : 0, j92Var, as2Var.g);
            }
            arrayList.add(as2Var);
        }
        return arrayList;
    }

    @Override // kd2
    public final boolean f() {
        byte b2 = this.a;
        return true;
    }

    @Override // hm1
    public final boolean h0(km1 km1Var, float f2, float f3) {
        return false;
    }

    @Override // kd2
    public final boolean h2(int i) {
        return false;
    }

    @Override // q61
    public final byte[] i(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // kd2
    public final boolean i2(qd2 qd2Var, k97 k97Var) {
        return false;
    }

    @Override // kd2
    public final boolean j0(qd2 qd2Var, boolean z) {
        return false;
    }

    @Override // kd2
    public final utb k2() {
        return null;
    }

    @Override // kd2
    public final boolean l1() {
        return false;
    }

    @Override // kd2
    public final /* synthetic */ boolean m1(k97 k97Var) {
        return iq1.a(k97Var);
    }

    @Override // kd2
    public final boolean n0(qd2 qd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // kd2
    public final boolean n1(qd2 qd2Var, int i) {
        return false;
    }

    @Override // zx7
    public final long o(hd3 hd3Var) {
        return -1L;
    }

    @Override // s40
    public final void r(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            eg6.i("Illegal use of DownsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            eg6.i(to9.k(i3, "Illegal use of DownsampleAudioResampler. Channels:"));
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

    @Override // kd2
    public final boolean r0(qd2 qd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // lr6
    public final boolean s(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // lr6
    public final boolean s0() {
        return false;
    }

    @Override // kd2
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

    @Override // hm1
    public final e v() {
        return null;
    }

    @Override // kd2
    public final boolean v0(qd2 qd2Var) {
        return false;
    }

    @Override // kd2
    public final void w1(qd2 qd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        q11.u(qd2Var.getContext(), str);
    }

    @Override // kd2
    public final boolean x0(long j) {
        return false;
    }

    @Override // kd2
    public final boolean y1() {
        return false;
    }

    @Override // ka4
    public final void B() {
    }

    @Override // kd2
    public final void B1() {
    }

    @Override // kd2
    public final void S0() {
    }

    @Override // kd2
    public final void c2() {
    }

    @Override // kd2
    public final void g() {
    }

    @Override // kd2
    public final void j2() {
    }

    @Override // kd2
    public final void q() {
    }

    @Override // kd2
    public final void q0() {
    }

    @Override // kd2
    public final void A(qd2 qd2Var) {
    }

    @Override // kd2
    public final void B0(qd2 qd2Var) {
    }

    @Override // hm1
    public final void D(long j) {
    }

    @Override // kd2
    public final void F1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void G(qd2 qd2Var) {
    }

    @Override // kd2
    public final void H1(qd2 qd2Var) {
    }

    @Override // hm1
    public final void I(km1 km1Var) {
    }

    @Override // kd2
    public final void J0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void M1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void N(qd2 qd2Var) {
    }

    @Override // kd2
    public final void O0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void P(qd2 qd2Var) {
    }

    @Override // kd2
    public final void S(k97 k97Var) {
    }

    @Override // hm1
    public final void W(km1 km1Var) {
    }

    @Override // kd2
    public final void W0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void X(int i) {
    }

    @Override // kd2
    public final void a1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void c0(k97 k97Var) {
    }

    @Override // kd2
    public final void c1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void d2(qd2 qd2Var) {
    }

    @Override // kd2
    public final void f0(String str) {
    }

    @Override // hm1
    public final void h(km1 km1Var) {
    }

    @Override // kd2
    public final void i0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void j1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void k(qd2 qd2Var) {
    }

    @Override // ka4
    public final void l0(c6a c6aVar) {
    }

    @Override // kd2
    public final void l2(qd2 qd2Var) {
    }

    @Override // hm1
    public final void n(km1 km1Var) {
    }

    @Override // zx7
    public final void o0(long j) {
    }

    @Override // kd2
    public final void p1(h97 h97Var) {
    }

    @Override // hm1
    public final void w(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override // kd2
    public final void x1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void A1(qd2 qd2Var, lr0 lr0Var) {
    }

    @Override // kd2
    public final void H0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // kd2
    public final void J1(String str, String str2) {
    }

    @Override // kd2
    public final void L1(qd2 qd2Var, ga8 ga8Var) {
    }

    @Override // kd2
    public final void T(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // kd2
    public final void T1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // kd2
    public final void g0(qd2 qd2Var, int i) {
    }

    @Override // hm1
    public final void j(km1 km1Var, String str) {
    }

    @Override // kd2
    public final void k0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // kd2
    public final void o1(qd2 qd2Var, boolean z) {
    }

    @Override // kd2
    public final void t0(qd2 qd2Var, long j) {
    }

    @Override // kd2
    public final void t1(qd2 qd2Var, int i) {
    }

    @Override // hm1
    public final void y(km1 km1Var, int i) {
    }

    @Override // kd2
    public final void z0(qd2 qd2Var, boolean z) {
    }

    @Override // kd2
    public final void E1(qd2 qd2Var, TLObject tLObject, boolean z) {
    }

    @Override // kd2
    public final void F(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // kd2
    public final void K(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // kd2
    public final void M0(qd2 qd2Var, float f2, float f3) {
    }

    @Override // kd2
    public final void Z1(qd2 qd2Var, float f2, float f3) {
    }

    @Override // hm1
    public final void e0(km1 km1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // kd2
    public final void g2(qd2 qd2Var, boolean z, boolean z2) {
    }

    @Override // kd2
    public final void i1(qd2 qd2Var, float f2, float f3) {
    }

    @Override // hm1
    public final void l(km1 km1Var, int i, int i2) {
    }

    @Override // kd2
    public final void m0(qd2 qd2Var, int i, int i2) {
    }

    @Override // hm1
    public final void p(km1 km1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // kd2
    public final void u(qd2 qd2Var, float f2, float f3) {
    }

    @Override // kd2
    public final void u1(qd2 qd2Var, boolean z, boolean z2) {
    }

    @Override // kd2
    public final void V(qd2 qd2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // kd2
    public final void m(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // r1a
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // r1a
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override // kd2
    public final void p0(qd2 qd2Var, float f2, float f3, boolean z) {
    }

    @Override // kd2
    public final void z(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // kd2
    public final void H(qd2 qd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // kd2
    public final void X0(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // kd2
    public final void e1(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // hm1
    public final void x(km1 km1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // kd2
    public final void S1(qd2 qd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // kd2
    public final void v1(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
