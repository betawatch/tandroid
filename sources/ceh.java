// default package

import android.graphics.RectF;
import android.location.Location;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Looper;
import android.os.Parcel;
import android.text.style.CharacterStyle;
import android.util.Base64;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ceh implements ev2, cr9, b7e, l95, wn0, m95, syb, fy3, n07, of4, pf2, lca, q78, wn1 {
    public static ceh J;
    public static ceh b;
    public final /* synthetic */ byte a;
    public static final ceh c = new ceh(1);
    public static final ceh d = new ceh(2);
    public static final ceh e = new ceh(3);
    public static final /* synthetic */ ceh f = new ceh(4);
    public static final ceh h = new ceh(5);
    public static final ceh n = new ceh(6);
    public static final ceh r = new ceh(7);
    public static final ceh s = new ceh(8);
    public static final ceh w = new ceh(9);
    public static final ceh x = new ceh(10);
    public static final ceh y = new ceh(11);
    public static final ceh H = new ceh(12);
    public static final /* synthetic */ ceh I = new ceh(13);

    public /* synthetic */ ceh(byte b2) {
        this.a = b2;
    }

    public static String G1(lu5 lu5Var) {
        String str = lu5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) lu5Var.a().get("alt");
            return (str2 == null || str2.length() == 0) ? "￼" : str2;
        }
        if ("iframe".equals(str)) {
            return " ";
        }
        return null;
    }

    public static synchronized void I1() {
        synchronized (ceh.class) {
            if (b == null) {
                b = new ceh((byte) 0);
            }
        }
    }

    public static String e1() {
        UUID randomUUID = UUID.randomUUID();
        ByteBuffer wrap = ByteBuffer.wrap(new byte[17]);
        wrap.putLong(randomUUID.getMostSignificantBits());
        wrap.putLong(randomUUID.getLeastSignificantBits());
        byte[] array = wrap.array();
        byte b2 = array[0];
        array[16] = b2;
        array[0] = (byte) ((15 & b2) | e38.w1);
        return new String(Base64.encode(array, 11), Charset.defaultCharset()).substring(0, 22);
    }

    @Override // pf2
    public final boolean B1(ao aoVar) {
        return false;
    }

    @Override // l95
    public final void C() {
        byte b2 = this.a;
    }

    @Override // fy3
    public final int C0(cx4 cx4Var) {
        return cx4Var.x != null ? 1 : 0;
    }

    @Override // of4
    public final z5e E0(int i, int i2) {
        return new fv3();
    }

    @Override // wn0
    public final int E1() {
        return 0;
    }

    @Override // wn0
    public final int G0() {
        return 0;
    }

    @Override // q78
    public final aha I() {
        return new if0(-9223372036854775807L);
    }

    @Override // pf2
    public final boolean J() {
        return false;
    }

    @Override // wn0
    public final float J0() {
        return -1.0f;
    }

    @Override // wn0
    public final float K0() {
        return -1.0f;
    }

    @Override // pf2
    public final yu8 K1() {
        return null;
    }

    @Override // pf2
    public final boolean L() {
        return false;
    }

    @Override // l95
    public final void M(o95 o95Var) {
        byte b2 = this.a;
    }

    @Override // pf2
    public final boolean M1(long j) {
        return false;
    }

    @Override // l95
    public final void N0() {
        byte b2 = this.a;
    }

    @Override // pf2
    public final int O() {
        return 0;
    }

    @Override // pf2
    public final boolean O0(wf2 wf2Var, q9c q9cVar) {
        return false;
    }

    @Override // pf2
    public final String P0(wf2 wf2Var) {
        return null;
    }

    @Override // pf2
    public final int Q(wf2 wf2Var) {
        return 0;
    }

    @Override // pf2
    public final boolean R0(wf2 wf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // pf2
    public final boolean S1(vh7 vh7Var) {
        return true;
    }

    @Override // pf2
    public final by1 T() {
        return null;
    }

    @Override // syb
    public final int V0(cx4 cx4Var) {
        String str = cx4Var.t;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                    return 1;
                case "application/vobsub":
                    return 2;
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        po6.j(w50.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override // pf2
    public final boolean W1(wf2 wf2Var, TLRPC.User user) {
        return false;
    }

    @Override // syb
    public final uyb Y(cx4 cx4Var) {
        String str = cx4Var.t;
        List list = cx4Var.w;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new iv2(list);
                case "application/pgs":
                    return new t5f((byte) 13);
                case "application/x-mp4-vtt":
                    return new zo4((byte) 20);
                case "text/vtt":
                    return new l8b((byte) 9);
                case "application/x-quicktime-tx3g":
                    return new zbe(list);
                case "text/x-ssa":
                    return new c9b(list);
                case "application/vobsub":
                    return new wte(list);
                case "application/x-subrip":
                    return new gyb();
                case "application/ttml+xml":
                    return new zae();
            }
        }
        po6.j(w50.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override // wn1
    public final boolean Y0(zn1 zn1Var, float f2, float f3) {
        return false;
    }

    @Override // pf2
    public final boolean Y1(wf2 wf2Var) {
        return false;
    }

    @Override // wn1
    public final long a() {
        return 0L;
    }

    @Override // pf2
    public final boolean a0() {
        return false;
    }

    @Override // cr9
    public final void accept(Object obj, Object obj2) {
        ozf ozfVar = (ozf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        kc6 kc6Var = new kc6(Long.MAX_VALUE, 0, false, null, null);
        ryg rygVar = ozfVar.B;
        ig4 ig4Var = null;
        ig4[] ig4VarArr = rygVar == null ? null : rygVar.b;
        if (ig4VarArr != null) {
            int length = ig4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                ig4 ig4Var2 = ig4VarArr[i];
                if ("get_last_location_with_request".equals(ig4Var2.a)) {
                    ig4Var = ig4Var2;
                    break;
                }
                i++;
            }
            if (ig4Var != null && ig4Var.b() >= 1) {
                teh tehVar = (teh) ozfVar.k();
                gwf gwfVar = new gwf(taskCompletionSource, (byte) 0);
                Parcel R = tehVar.R();
                int i2 = psf.a;
                R.writeInt(1);
                kc6Var.writeToParcel(R, 0);
                psf.c(R, gwfVar);
                tehVar.V(R, 82);
                return;
            }
        }
        teh tehVar2 = (teh) ozfVar.k();
        Parcel R2 = tehVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                tehVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) psf.a(obtain, Location.CREATOR);
                obtain.recycle();
                taskCompletionSource.setResult(location);
            } catch (RuntimeException e2) {
                obtain.recycle();
                throw e2;
            }
        } catch (Throwable th) {
            R2.recycle();
            throw th;
        }
    }

    @Override // b7e
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // pf2
    public final boolean b() {
        return false;
    }

    @Override // pf2
    public final CharacterStyle b0(wf2 wf2Var) {
        return null;
    }

    @Override // wn1
    public final long c() {
        return 0L;
    }

    @Override // n07
    public final boolean c1() {
        return false;
    }

    @Override // pf2
    public final boolean d0() {
        return false;
    }

    public final b7h d1(cx4 cx4Var) {
        byte b2;
        byte b3;
        String str = cx4Var.t;
        if (str != null) {
            b2 = 1;
            b3 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new qt(b3);
                case "application/x-icy":
                    return new tx5();
                case "application/id3":
                    return new yx5(null);
                case "application/x-emsg":
                    return new qt(b2);
                case "application/x-scte35":
                    return new g8b();
            }
        }
        po6.j(w50.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override // n07
    public final MediaCodecInfo e(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // fy3
    public final zx3 f(cy3 cy3Var, cx4 cx4Var) {
        if (cx4Var.x == null) {
            return null;
        }
        return new pb4(new yx3(6001, new vee()));
    }

    @Override // fy3
    public final ey3 g(cy3 cy3Var, cx4 cx4Var) {
        return ey3.t;
    }

    @Override // pf2
    public final boolean h1(wf2 wf2Var, q9c q9cVar, boolean z) {
        return false;
    }

    @Override // pf2
    public final boolean i() {
        byte b2 = this.a;
        return true;
    }

    @Override // pf2
    public final boolean i1() {
        return false;
    }

    @Override // pf2
    public final boolean i2(int i) {
        return false;
    }

    @Override // n07
    public final boolean j0(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // pf2
    public final /* synthetic */ boolean j1(vh7 vh7Var) {
        return xr1.a(vh7Var);
    }

    @Override // pf2
    public final boolean j2(wf2 wf2Var, vh7 vh7Var) {
        return false;
    }

    @Override // pf2
    public final boolean k0(wf2 wf2Var, boolean z) {
        return false;
    }

    @Override // pf2
    public final boolean k1(wf2 wf2Var, int i) {
        return false;
    }

    @Override // wn0
    public final int l() {
        return 0;
    }

    @Override // pf2
    public final rpd l2() {
        return null;
    }

    @Override // wn0
    public final int m0() {
        return 0;
    }

    @Override // pf2
    public final boolean o0(wf2 wf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // wn0
    public final float o1() {
        return 0.0f;
    }

    @Override // wn0
    public final int p1() {
        return 0;
    }

    @Override // pf2
    public final boolean r0(wf2 wf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // q78
    public final long s(pg3 pg3Var) {
        return -1L;
    }

    @Override // n07
    public final int s0() {
        return MediaCodecList.getCodecCount();
    }

    @Override // syb
    public final boolean t(cx4 cx4Var) {
        switch (this.a) {
            case 2:
                String str = cx4Var.t;
                if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-icy".equals(str) && !"application/vnd.dvb.ait".equals(str)) {
                    break;
                }
                break;
            default:
                String str2 = cx4Var.t;
                if (!Objects.equals(str2, "text/x-ssa") && !Objects.equals(str2, "text/vtt") && !Objects.equals(str2, "application/x-mp4-vtt") && !Objects.equals(str2, "application/x-subrip") && !Objects.equals(str2, "application/x-quicktime-tx3g") && !Objects.equals(str2, "application/pgs") && !Objects.equals(str2, "application/vobsub") && !Objects.equals(str2, "application/dvbsubs") && !Objects.equals(str2, "application/ttml+xml")) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // pf2
    public final String u(long j) {
        return null;
    }

    @Override // pf2
    public final boolean u0(wf2 wf2Var) {
        return false;
    }

    @Override // n07
    public final boolean v(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // pf2
    public final int v0() {
        return 0;
    }

    @Override // pf2
    public final void v1(wf2 wf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        g31.u(wf2Var.getContext(), str);
    }

    @Override // ev2
    public final Object x(jq2 jq2Var) {
        Object g = jq2Var.g(new yh9(fg0.class, Executor.class));
        g.getClass();
        return new kc4((Executor) g);
    }

    @Override // pf2
    public final boolean x1() {
        return false;
    }

    @Override // wn1
    public final e y() {
        return null;
    }

    @Override // pf2
    public final boolean y0(long j) {
        return false;
    }

    @Override // wn0
    public final int z0() {
        return 0;
    }

    private final void C1() {
    }

    private final void D1() {
    }

    private final void n1() {
    }

    private final void q1() {
    }

    @Override // pf2
    public final void A1() {
    }

    @Override // of4
    public final void S() {
    }

    @Override // pf2
    public final void S0() {
    }

    @Override // fy3
    public final void d() {
    }

    @Override // pf2
    public final void d2() {
    }

    @Override // m95
    public final void h() {
    }

    @Override // pf2
    public final void j() {
    }

    @Override // pf2
    public final void k2() {
    }

    @Override // pf2
    public final void q0() {
    }

    @Override // pf2
    public final void r() {
    }

    @Override // fy3
    public final void release() {
    }

    private final void t1(o95 o95Var) {
    }

    private final void z1(o95 o95Var) {
    }

    @Override // pf2
    public final void B(wf2 wf2Var) {
    }

    @Override // pf2
    public final void D0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void F(wf2 wf2Var) {
    }

    @Override // of4
    public final void F0(aha ahaVar) {
    }

    @Override // pf2
    public final void H1(wf2 wf2Var) {
    }

    @Override // pf2
    public final void J1(wf2 wf2Var) {
    }

    @Override // pf2
    public final void L0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void P(wf2 wf2Var) {
    }

    @Override // pf2
    public final void P1(wf2 wf2Var) {
    }

    @Override // pf2
    public final void Q0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void R(wf2 wf2Var) {
    }

    @Override // pf2
    public final void T0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void U(vh7 vh7Var) {
    }

    @Override // pf2
    public final void W0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void Z(int i) {
    }

    @Override // pf2
    public final void Z0(wf2 wf2Var) {
    }

    @Override // q78
    public final void a1(long j) {
    }

    @Override // wn1
    public final void c0(long j) {
    }

    @Override // pf2
    public final void e0(vh7 vh7Var) {
    }

    @Override // pf2
    public final void e2(wf2 wf2Var) {
    }

    @Override // pf2
    public final void f0(String str) {
    }

    @Override // pf2
    public final void g1(wf2 wf2Var) {
    }

    @Override // wn1
    public final void h0(zn1 zn1Var) {
    }

    @Override // pf2
    public final void i0(wf2 wf2Var) {
    }

    @Override // wn1
    public final void k(zn1 zn1Var) {
    }

    @Override // pf2
    public final void m1(sh7 sh7Var) {
    }

    @Override // pf2
    public final void m2(wf2 wf2Var) {
    }

    @Override // pf2
    public final void n(wf2 wf2Var) {
    }

    @Override // wn1
    public final void p(zn1 zn1Var) {
    }

    @Override // wn1
    public final void w0(zn1 zn1Var) {
    }

    @Override // pf2
    public final void w1(wf2 wf2Var) {
    }

    @Override // wn1
    public final void x0(zn1 zn1Var) {
    }

    @Override // wn1
    public final void z(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override // pf2
    public final void B0(wf2 wf2Var, boolean z) {
    }

    @Override // wn1
    public final void G(zn1 zn1Var, int i) {
    }

    @Override // m95
    public final void H0(o95 o95Var, long j) {
    }

    @Override // pf2
    public final void I0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // pf2
    public final void L1(String str, String str2) {
    }

    @Override // fy3
    public final void N(Looper looper, ex8 ex8Var) {
    }

    @Override // pf2
    public final void V(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // pf2
    public final void V1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // pf2
    public final void W(wf2 wf2Var, vc8 vc8Var) {
    }

    @Override // pf2
    public final void g0(wf2 wf2Var, int i) {
    }

    @Override // pf2
    public final void l0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // pf2
    public final void l1(wf2 wf2Var, boolean z) {
    }

    @Override // wn1
    public final void m(zn1 zn1Var, String str) {
    }

    @Override // pf2
    public final void r1(wf2 wf2Var, int i) {
    }

    @Override // pf2
    public final void t0(wf2 wf2Var, long j) {
    }

    @Override // pf2
    public final void y1(wf2 wf2Var, ct0 ct0Var) {
    }

    @Override // wn1
    public final void A0(rd2 rd2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // pf2
    public final void E(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // pf2
    public final void F1(wf2 wf2Var, TLObject tLObject, boolean z) {
    }

    @Override // pf2
    public final void K(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // pf2
    public final void M0(wf2 wf2Var, float f2, float f3) {
    }

    @Override // wn1
    public final void X0(zn1 zn1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // pf2
    public final void c2(wf2 wf2Var, float f2, float f3) {
    }

    @Override // pf2
    public final void f1(wf2 wf2Var, float f2, float f3) {
    }

    @Override // pf2
    public final void h2(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override // pf2
    public final void n0(wf2 wf2Var, int i, int i2) {
    }

    @Override // wn1
    public final void o(zn1 zn1Var, int i, int i2) {
    }

    @Override // pf2
    public final void s1(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override // pf2
    public final void w(wf2 wf2Var, float f2, float f3) {
    }

    @Override // pf2
    public final void A(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // pf2
    public final void X(wf2 wf2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // lca
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // lca
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override // pf2
    public final void p0(wf2 wf2Var, float f2, float f3, boolean z) {
    }

    @Override // pf2
    public final void q(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // wn1
    public final void D(zn1 zn1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // pf2
    public final void H(wf2 wf2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // pf2
    public final void U0(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // pf2
    public final void b1(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // pf2
    public final void U1(wf2 wf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // pf2
    public final void u1(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
