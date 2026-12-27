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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nch implements dv2, dq9, p5e, k95, wn0, l95, lxb, ey3, zz6, nf4, of2, mba, t68, vn1 {
    public static nch J;
    public static nch b;
    public final /* synthetic */ byte a;
    public static final nch c = new nch(1);
    public static final nch d = new nch(2);
    public static final nch e = new nch(3);
    public static final /* synthetic */ nch f = new nch(4);
    public static final nch h = new nch(5);
    public static final nch n = new nch(6);
    public static final nch r = new nch(7);
    public static final nch s = new nch(8);
    public static final nch w = new nch(9);
    public static final nch x = new nch(10);
    public static final nch y = new nch(11);
    public static final nch H = new nch(12);
    public static final /* synthetic */ nch I = new nch(13);

    public /* synthetic */ nch(byte b2) {
        this.a = b2;
    }

    public static String F1(ju5 ju5Var) {
        String str = ju5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) ju5Var.a().get("alt");
            return (str2 == null || str2.length() == 0) ? "￼" : str2;
        }
        if ("iframe".equals(str)) {
            return " ";
        }
        return null;
    }

    public static synchronized void H1() {
        synchronized (nch.class) {
            if (b == null) {
                b = new nch((byte) 0);
            }
        }
    }

    public static String d1() {
        UUID randomUUID = UUID.randomUUID();
        ByteBuffer wrap = ByteBuffer.wrap(new byte[17]);
        wrap.putLong(randomUUID.getMostSignificantBits());
        wrap.putLong(randomUUID.getLeastSignificantBits());
        byte[] array = wrap.array();
        byte b2 = array[0];
        array[16] = b2;
        array[0] = (byte) ((15 & b2) | q28.w1);
        return new String(Base64.encode(array, 11), Charset.defaultCharset()).substring(0, 22);
    }

    @Override // of2
    public final boolean A1(ao aoVar) {
        return false;
    }

    @Override // ey3
    public final int B0(bx4 bx4Var) {
        return bx4Var.x != null ? 1 : 0;
    }

    @Override // k95
    public final void C() {
        byte b2 = this.a;
    }

    @Override // nf4
    public final m4e D0(int i, int i2) {
        return new ev3();
    }

    @Override // wn0
    public final int D1() {
        return 0;
    }

    @Override // wn0
    public final int F0() {
        return 0;
    }

    @Override // t68
    public final bga I() {
        return new if0(-9223372036854775807L);
    }

    @Override // wn0
    public final float I0() {
        return -1.0f;
    }

    @Override // of2
    public final boolean J() {
        return false;
    }

    @Override // wn0
    public final float J0() {
        return -1.0f;
    }

    @Override // of2
    public final yt8 J1() {
        return null;
    }

    @Override // of2
    public final boolean L() {
        return false;
    }

    @Override // of2
    public final boolean L1(long j) {
        return false;
    }

    @Override // k95
    public final void M(n95 n95Var) {
        byte b2 = this.a;
    }

    @Override // k95
    public final void M0() {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean N0(vf2 vf2Var, i8c i8cVar) {
        return false;
    }

    @Override // of2
    public final int O() {
        return 0;
    }

    @Override // of2
    public final String O0(vf2 vf2Var) {
        return null;
    }

    @Override // of2
    public final int Q(vf2 vf2Var) {
        return 0;
    }

    @Override // of2
    public final boolean Q0(vf2 vf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // of2
    public final boolean S1(hh7 hh7Var) {
        return true;
    }

    @Override // of2
    public final ay1 T() {
        return null;
    }

    @Override // lxb
    public final int U0(bx4 bx4Var) {
        String str = bx4Var.t;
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
        no6.j(w50.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override // of2
    public final boolean W1(vf2 vf2Var, TLRPC.User user) {
        return false;
    }

    @Override // lxb
    public final nxb X(bx4 bx4Var) {
        String str = bx4Var.t;
        List list = bx4Var.w;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new hv2(list);
                case "application/pgs":
                    return new e4f((byte) 13);
                case "application/x-mp4-vtt":
                    return new yo4((byte) 20);
                case "text/vtt":
                    return new m7b((byte) 9);
                case "application/x-quicktime-tx3g":
                    return new nae(list);
                case "text/x-ssa":
                    return new d8b(list);
                case "application/vobsub":
                    return new hse(list);
                case "application/x-subrip":
                    return new axb();
                case "application/ttml+xml":
                    return new n9e();
            }
        }
        no6.j(w50.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override // vn1
    public final boolean X0(yn1 yn1Var, float f2, float f3) {
        return false;
    }

    @Override // of2
    public final boolean Y1(vf2 vf2Var) {
        return false;
    }

    @Override // of2
    public final boolean Z() {
        return false;
    }

    @Override // vn1
    public final long a() {
        return 0L;
    }

    @Override // of2
    public final CharacterStyle a0(vf2 vf2Var) {
        return null;
    }

    @Override // dq9
    public final void accept(Object obj, Object obj2) {
        zxf zxfVar = (zxf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        ic6 ic6Var = new ic6(Long.MAX_VALUE, 0, false, null, null);
        cxg cxgVar = zxfVar.B;
        hg4 hg4Var = null;
        hg4[] hg4VarArr = cxgVar == null ? null : cxgVar.b;
        if (hg4VarArr != null) {
            int length = hg4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                hg4 hg4Var2 = hg4VarArr[i];
                if ("get_last_location_with_request".equals(hg4Var2.a)) {
                    hg4Var = hg4Var2;
                    break;
                }
                i++;
            }
            if (hg4Var != null && hg4Var.b() >= 1) {
                edh edhVar = (edh) zxfVar.k();
                ruf rufVar = new ruf(taskCompletionSource, (byte) 0);
                Parcel R = edhVar.R();
                int i2 = arf.a;
                R.writeInt(1);
                ic6Var.writeToParcel(R, 0);
                arf.c(R, rufVar);
                edhVar.V(R, 82);
                return;
            }
        }
        edh edhVar2 = (edh) zxfVar.k();
        Parcel R2 = edhVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                edhVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) arf.a(obtain, Location.CREATOR);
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

    @Override // p5e
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // of2
    public final boolean b() {
        return false;
    }

    @Override // zz6
    public final boolean b1() {
        return false;
    }

    @Override // vn1
    public final long c() {
        return 0L;
    }

    @Override // of2
    public final boolean c0() {
        return false;
    }

    public final n5h c1(bx4 bx4Var) {
        byte b2;
        byte b3;
        String str = bx4Var.t;
        if (str != null) {
            b2 = 1;
            b3 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new qt(b3);
                case "application/x-icy":
                    return new rx5();
                case "application/id3":
                    return new wx5(null);
                case "application/x-emsg":
                    return new qt(b2);
                case "application/x-scte35":
                    return new h7b();
            }
        }
        no6.j(w50.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override // zz6
    public final MediaCodecInfo e(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // ey3
    public final yx3 f(by3 by3Var, bx4 bx4Var) {
        if (bx4Var.x == null) {
            return null;
        }
        return new ob4(new xx3(6001, new jde()));
    }

    @Override // ey3
    public final dy3 g(by3 by3Var, bx4 bx4Var) {
        return dy3.t;
    }

    @Override // of2
    public final boolean g1(vf2 vf2Var, i8c i8cVar, boolean z) {
        return false;
    }

    @Override // of2
    public final boolean h1() {
        return false;
    }

    @Override // of2
    public final boolean i() {
        byte b2 = this.a;
        return true;
    }

    @Override // zz6
    public final boolean i0(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // of2
    public final /* synthetic */ boolean i1(hh7 hh7Var) {
        return wr1.a(hh7Var);
    }

    @Override // of2
    public final boolean i2(int i) {
        return false;
    }

    @Override // of2
    public final boolean j0(vf2 vf2Var, boolean z) {
        return false;
    }

    @Override // of2
    public final boolean j1(vf2 vf2Var, int i) {
        return false;
    }

    @Override // of2
    public final boolean j2(vf2 vf2Var, hh7 hh7Var) {
        return false;
    }

    @Override // wn0
    public final int l() {
        return 0;
    }

    @Override // wn0
    public final int l0() {
        return 0;
    }

    @Override // of2
    public final iod l2() {
        return null;
    }

    @Override // of2
    public final boolean n0(vf2 vf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // wn0
    public final float n1() {
        return 0.0f;
    }

    @Override // wn0
    public final int o1() {
        return 0;
    }

    @Override // of2
    public final boolean q0(vf2 vf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // zz6
    public final int r0() {
        return MediaCodecList.getCodecCount();
    }

    @Override // t68
    public final long s(og3 og3Var) {
        return -1L;
    }

    @Override // lxb
    public final boolean t(bx4 bx4Var) {
        switch (this.a) {
            case 2:
                String str = bx4Var.t;
                if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-icy".equals(str) && !"application/vnd.dvb.ait".equals(str)) {
                    break;
                }
                break;
            default:
                String str2 = bx4Var.t;
                if (!Objects.equals(str2, "text/x-ssa") && !Objects.equals(str2, "text/vtt") && !Objects.equals(str2, "application/x-mp4-vtt") && !Objects.equals(str2, "application/x-subrip") && !Objects.equals(str2, "application/x-quicktime-tx3g") && !Objects.equals(str2, "application/pgs") && !Objects.equals(str2, "application/vobsub") && !Objects.equals(str2, "application/dvbsubs") && !Objects.equals(str2, "application/ttml+xml")) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // of2
    public final boolean t0(vf2 vf2Var) {
        return false;
    }

    @Override // of2
    public final String u(long j) {
        return null;
    }

    @Override // of2
    public final int u0() {
        return 0;
    }

    @Override // of2
    public final void u1(vf2 vf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        f31.u(vf2Var.getContext(), str);
    }

    @Override // zz6
    public final boolean v(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // of2
    public final boolean w1() {
        return false;
    }

    @Override // dv2
    public final Object x(iq2 iq2Var) {
        Object g = iq2Var.g(new zg9(fg0.class, Executor.class));
        g.getClass();
        return new jc4((Executor) g);
    }

    @Override // of2
    public final boolean x0(long j) {
        return false;
    }

    @Override // vn1
    public final e y() {
        return null;
    }

    @Override // wn0
    public final int y0() {
        return 0;
    }

    private final void B1() {
    }

    private final void C1() {
    }

    private final void m1() {
    }

    private final void p1() {
    }

    @Override // of2
    public final void R0() {
    }

    @Override // nf4
    public final void S() {
    }

    @Override // ey3
    public final void d() {
    }

    @Override // of2
    public final void d2() {
    }

    @Override // l95
    public final void h() {
    }

    @Override // of2
    public final void j() {
    }

    @Override // of2
    public final void k2() {
    }

    @Override // of2
    public final void p0() {
    }

    @Override // of2
    public final void r() {
    }

    @Override // ey3
    public final void release() {
    }

    @Override // of2
    public final void z1() {
    }

    private final void s1(n95 n95Var) {
    }

    private final void y1(n95 n95Var) {
    }

    @Override // of2
    public final void B(vf2 vf2Var) {
    }

    @Override // of2
    public final void C0(vf2 vf2Var) {
    }

    @Override // nf4
    public final void E0(bga bgaVar) {
    }

    @Override // of2
    public final void F(vf2 vf2Var) {
    }

    @Override // of2
    public final void G1(vf2 vf2Var) {
    }

    @Override // of2
    public final void I1(vf2 vf2Var) {
    }

    @Override // of2
    public final void K0(vf2 vf2Var) {
    }

    @Override // of2
    public final void P(vf2 vf2Var) {
    }

    @Override // of2
    public final void P0(vf2 vf2Var) {
    }

    @Override // of2
    public final void P1(vf2 vf2Var) {
    }

    @Override // of2
    public final void R(vf2 vf2Var) {
    }

    @Override // of2
    public final void S0(vf2 vf2Var) {
    }

    @Override // of2
    public final void U(hh7 hh7Var) {
    }

    @Override // of2
    public final void V0(vf2 vf2Var) {
    }

    @Override // of2
    public final void Y(int i) {
    }

    @Override // of2
    public final void Y0(vf2 vf2Var) {
    }

    @Override // t68
    public final void Z0(long j) {
    }

    @Override // vn1
    public final void b0(long j) {
    }

    @Override // of2
    public final void d0(hh7 hh7Var) {
    }

    @Override // of2
    public final void e0(String str) {
    }

    @Override // of2
    public final void e2(vf2 vf2Var) {
    }

    @Override // of2
    public final void f1(vf2 vf2Var) {
    }

    @Override // vn1
    public final void g0(yn1 yn1Var) {
    }

    @Override // of2
    public final void h0(vf2 vf2Var) {
    }

    @Override // vn1
    public final void k(yn1 yn1Var) {
    }

    @Override // of2
    public final void l1(eh7 eh7Var) {
    }

    @Override // of2
    public final void m2(vf2 vf2Var) {
    }

    @Override // of2
    public final void n(vf2 vf2Var) {
    }

    @Override // vn1
    public final void p(yn1 yn1Var) {
    }

    @Override // vn1
    public final void v0(yn1 yn1Var) {
    }

    @Override // of2
    public final void v1(vf2 vf2Var) {
    }

    @Override // vn1
    public final void w0(yn1 yn1Var) {
    }

    @Override // vn1
    public final void z(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override // of2
    public final void A0(vf2 vf2Var, boolean z) {
    }

    @Override // vn1
    public final void G(yn1 yn1Var, int i) {
    }

    @Override // l95
    public final void G0(n95 n95Var, long j) {
    }

    @Override // of2
    public final void H0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // of2
    public final void K1(String str, String str2) {
    }

    @Override // ey3
    public final void N(Looper looper, ew8 ew8Var) {
    }

    @Override // of2
    public final void N1(vf2 vf2Var, hj8 hj8Var) {
    }

    @Override // of2
    public final void V(vf2 vf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // of2
    public final void V1(vf2 vf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // of2
    public final void f0(vf2 vf2Var, int i) {
    }

    @Override // of2
    public final void k0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // of2
    public final void k1(vf2 vf2Var, boolean z) {
    }

    @Override // vn1
    public final void m(yn1 yn1Var, String str) {
    }

    @Override // of2
    public final void q1(vf2 vf2Var, int i) {
    }

    @Override // of2
    public final void s0(vf2 vf2Var, long j) {
    }

    @Override // of2
    public final void x1(vf2 vf2Var, ct0 ct0Var) {
    }

    @Override // of2
    public final void E(vf2 vf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // of2
    public final void E1(vf2 vf2Var, TLObject tLObject, boolean z) {
    }

    @Override // of2
    public final void K(vf2 vf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // of2
    public final void L0(vf2 vf2Var, float f2, float f3) {
    }

    @Override // vn1
    public final void W0(yn1 yn1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // of2
    public final void c2(vf2 vf2Var, float f2, float f3) {
    }

    @Override // of2
    public final void e1(vf2 vf2Var, float f2, float f3) {
    }

    @Override // of2
    public final void h2(vf2 vf2Var, boolean z, boolean z2) {
    }

    @Override // of2
    public final void m0(vf2 vf2Var, int i, int i2) {
    }

    @Override // vn1
    public final void o(yn1 yn1Var, int i, int i2) {
    }

    @Override // of2
    public final void r1(vf2 vf2Var, boolean z, boolean z2) {
    }

    @Override // of2
    public final void w(vf2 vf2Var, float f2, float f3) {
    }

    @Override // vn1
    public final void z0(qd2 qd2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // of2
    public final void A(vf2 vf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // of2
    public final void W(vf2 vf2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // of2
    public final void o0(vf2 vf2Var, float f2, float f3, boolean z) {
    }

    @Override // mba
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // mba
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override // of2
    public final void q(vf2 vf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // vn1
    public final void D(yn1 yn1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // of2
    public final void H(vf2 vf2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // of2
    public final void T0(vf2 vf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // of2
    public final void a1(vf2 vf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // of2
    public final void U1(vf2 vf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // of2
    public final void t1(hh7 hh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
