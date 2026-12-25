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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ntf implements kv2, iq9, pmc, p95, zn0, q95, sxb, jy3, g07, tf4, wf2, tba, y68, ao1 {
    public static ntf J;
    public static ntf b;
    public final /* synthetic */ byte a;
    public static final ntf c = new ntf(1);
    public static final ntf d = new ntf(2);
    public static final ntf e = new ntf(3);
    public static final /* synthetic */ ntf f = new ntf(4);
    public static final ntf h = new ntf(5);
    public static final ntf n = new ntf(6);
    public static final ntf r = new ntf(7);
    public static final ntf s = new ntf(8);
    public static final ntf w = new ntf(9);
    public static final ntf x = new ntf(10);
    public static final ntf y = new ntf(11);
    public static final ntf H = new ntf(12);
    public static final /* synthetic */ ntf I = new ntf(13);

    public /* synthetic */ ntf(byte b2) {
        this.a = b2;
    }

    public static String L1(qu5 qu5Var) {
        String str = qu5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) qu5Var.a().get("alt");
            return (str2 == null || str2.length() == 0) ? "￼" : str2;
        }
        if ("iframe".equals(str)) {
            return " ";
        }
        return null;
    }

    public static synchronized void N1() {
        synchronized (ntf.class) {
            if (b == null) {
                b = new ntf((byte) 0);
            }
        }
    }

    public static String j1() {
        UUID randomUUID = UUID.randomUUID();
        ByteBuffer wrap = ByteBuffer.wrap(new byte[17]);
        wrap.putLong(randomUUID.getMostSignificantBits());
        wrap.putLong(randomUUID.getLeastSignificantBits());
        byte[] array = wrap.array();
        byte b2 = array[0];
        array[16] = b2;
        array[0] = (byte) ((15 & b2) | v28.w1);
        return new String(Base64.encode(array, 11), Charset.defaultCharset()).substring(0, 22);
    }

    @Override // wf2
    public final boolean A(dg2 dg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // zn0
    public final int A1() {
        return 0;
    }

    @Override // g07
    public final boolean B(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // jy3
    public final int D0(gx4 gx4Var) {
        return gx4Var.x != null ? 1 : 0;
    }

    @Override // zn0
    public final int E0() {
        return 0;
    }

    @Override // wf2
    public final boolean F0(dg2 dg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // wf2
    public final boolean G() {
        return false;
    }

    @Override // wf2
    public final cu8 G1() {
        return null;
    }

    @Override // wf2
    public final boolean I() {
        return false;
    }

    @Override // zn0
    public final float I0() {
        return -1.0f;
    }

    @Override // wf2
    public final boolean I1(long j) {
        return false;
    }

    @Override // p95
    public final void J() {
        byte b2 = this.a;
    }

    @Override // zn0
    public final float J0() {
        return -1.0f;
    }

    @Override // sxb
    public final uxb M(gx4 gx4Var) {
        String str = gx4Var.t;
        List list = gx4Var.w;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new ov2(list);
                case "application/pgs":
                    return new qqa((byte) 13);
                case "application/x-mp4-vtt":
                    return new sp4((byte) 22);
                case "text/vtt":
                    return new t7b((byte) 9);
                case "application/x-quicktime-tx3g":
                    return new mrc(list);
                case "text/x-ssa":
                    return new k8b(list);
                case "application/vobsub":
                    return new e9d(list);
                case "application/x-subrip":
                    return new hxb();
                case "application/ttml+xml":
                    return new mqc();
            }
        }
        to6.k(y50.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override // wf2
    public final int N() {
        return 0;
    }

    @Override // wf2
    public final String N0(dg2 dg2Var) {
        return null;
    }

    @Override // wf2
    public final int P(dg2 dg2Var) {
        return 0;
    }

    @Override // wf2
    public final boolean P0(dg2 dg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // wf2
    public final boolean Q1(qh7 qh7Var) {
        return true;
    }

    @Override // wf2
    public final gy1 R() {
        return null;
    }

    @Override // p95
    public final void T0() {
        byte b2 = this.a;
    }

    @Override // wf2
    public final boolean T1(dg2 dg2Var, TLRPC.User user) {
        return false;
    }

    @Override // sxb
    public final int V0(gx4 gx4Var) {
        String str = gx4Var.t;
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
        to6.k(y50.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override // wf2
    public final boolean V1(dg2 dg2Var) {
        return false;
    }

    @Override // wf2
    public final boolean W() {
        return false;
    }

    @Override // wf2
    public final CharacterStyle X(dg2 dg2Var) {
        return null;
    }

    @Override // ao1
    public final boolean X0(do1 do1Var, float f2, float f3) {
        return false;
    }

    @Override // p95
    public final void Y(s95 s95Var) {
        byte b2 = this.a;
    }

    @Override // ao1
    public final long a() {
        return 0L;
    }

    @Override // wf2
    public final boolean a0() {
        return false;
    }

    @Override // g07
    public final boolean a1() {
        return false;
    }

    @Override // iq9
    public final void accept(Object obj, Object obj2) {
        zee zeeVar = (zee) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        pc6 pc6Var = new pc6(Long.MAX_VALUE, 0, false, null, null);
        cef cefVar = zeeVar.B;
        ng4 ng4Var = null;
        ng4[] ng4VarArr = cefVar == null ? null : cefVar.b;
        if (ng4VarArr != null) {
            int length = ng4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                ng4 ng4Var2 = ng4VarArr[i];
                if ("get_last_location_with_request".equals(ng4Var2.a)) {
                    ng4Var = ng4Var2;
                    break;
                }
                i++;
            }
            if (ng4Var != null && ng4Var.b() >= 1) {
                duf dufVar = (duf) zeeVar.k();
                qbe qbeVar = new qbe(taskCompletionSource, (byte) 0);
                Parcel R = dufVar.R();
                int i2 = z7e.a;
                R.writeInt(1);
                pc6Var.writeToParcel(R, 0);
                z7e.c(R, qbeVar);
                dufVar.V(R, 82);
                return;
            }
        }
        duf dufVar2 = (duf) zeeVar.k();
        Parcel R2 = dufVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                dufVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) z7e.a(obtain, Location.CREATOR);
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

    @Override // pmc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // wf2
    public final boolean b() {
        return false;
    }

    @Override // ao1
    public final long c() {
        return 0L;
    }

    @Override // wf2
    public final boolean d1() {
        return false;
    }

    @Override // g07
    public final MediaCodecInfo e(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // y68
    public final iga e0() {
        return new kf0(-9223372036854775807L);
    }

    @Override // wf2
    public final /* synthetic */ boolean e1(qh7 qh7Var) {
        return bs1.a(qh7Var);
    }

    @Override // wf2
    public final boolean e2(int i) {
        return false;
    }

    @Override // wf2
    public final boolean f() {
        byte b2 = this.a;
        return true;
    }

    @Override // wf2
    public final boolean f1(dg2 dg2Var, int i) {
        return false;
    }

    @Override // wf2
    public final boolean f2(dg2 dg2Var, qh7 qh7Var) {
        return false;
    }

    @Override // jy3
    public final dy3 g(gy3 gy3Var, gx4 gx4Var) {
        if (gx4Var.x == null) {
            return null;
        }
        return new tb4(new cy3(6001, new huc()));
    }

    @Override // jy3
    public final iy3 h(gy3 gy3Var, gx4 gx4Var) {
        return iy3.t;
    }

    @Override // wf2
    public final boolean h0(dg2 dg2Var, boolean z) {
        return false;
    }

    public final hmf h1(gx4 gx4Var) {
        byte b2;
        byte b3;
        String str = gx4Var.t;
        if (str != null) {
            b2 = 1;
            b3 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new st(b3);
                case "application/x-icy":
                    return new yx5();
                case "application/id3":
                    return new dy5(null);
                case "application/x-emsg":
                    return new st(b2);
                case "application/x-scte35":
                    return new o7b();
            }
        }
        to6.k(y50.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override // wf2
    public final g5c h2() {
        return null;
    }

    @Override // zn0
    public final int i() {
        return 0;
    }

    @Override // zn0
    public final int j0() {
        return 0;
    }

    @Override // zn0
    public final float k1() {
        return 0.0f;
    }

    @Override // wf2
    public final boolean l0(dg2 dg2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // zn0
    public final int l1() {
        return 0;
    }

    @Override // tf4
    public final llc m1(int i, int i2) {
        return new jv3();
    }

    @Override // wf2
    public final boolean o0(dg2 dg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // wf2
    public final void q1(dg2 dg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        k31.u(dg2Var.getContext(), str);
    }

    @Override // wf2
    public final boolean r0(dg2 dg2Var) {
        return false;
    }

    @Override // wf2
    public final String s(long j) {
        return null;
    }

    @Override // wf2
    public final int s0() {
        return 0;
    }

    @Override // wf2
    public final boolean s1() {
        return false;
    }

    @Override // sxb
    public final boolean t(gx4 gx4Var) {
        switch (this.a) {
            case 2:
                String str = gx4Var.t;
                if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-icy".equals(str) && !"application/vnd.dvb.ait".equals(str)) {
                    break;
                }
                break;
            default:
                String str2 = gx4Var.t;
                if (!Objects.equals(str2, "text/x-ssa") && !Objects.equals(str2, "text/vtt") && !Objects.equals(str2, "application/x-mp4-vtt") && !Objects.equals(str2, "application/x-subrip") && !Objects.equals(str2, "application/x-quicktime-tx3g") && !Objects.equals(str2, "application/pgs") && !Objects.equals(str2, "application/vobsub") && !Objects.equals(str2, "application/dvbsubs") && !Objects.equals(str2, "application/ttml+xml")) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // y68
    public final long u(vg3 vg3Var) {
        return -1L;
    }

    @Override // g07
    public final boolean u0(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // g07
    public final int v0() {
        return MediaCodecList.getCodecCount();
    }

    @Override // kv2
    public final Object w(pq2 pq2Var) {
        Object g = pq2Var.g(new eh9(ig0.class, Executor.class));
        g.getClass();
        return new pc4((Executor) g);
    }

    @Override // wf2
    public final boolean w0(long j) {
        return false;
    }

    @Override // ao1
    public final e x() {
        return null;
    }

    @Override // zn0
    public final int x0() {
        return 0;
    }

    @Override // wf2
    public final boolean x1(co coVar) {
        return false;
    }

    private final void E1() {
    }

    private final void J1() {
    }

    private final void u1() {
    }

    private final void v1() {
    }

    @Override // wf2
    public final void Q0() {
    }

    @Override // tf4
    public final void Z() {
    }

    @Override // wf2
    public final void a2() {
    }

    @Override // jy3
    public final void d() {
    }

    @Override // wf2
    public final void g2() {
    }

    @Override // wf2
    public final void j() {
    }

    @Override // q95
    public final void m() {
    }

    @Override // wf2
    public final void n0() {
    }

    @Override // wf2
    public final void q() {
    }

    @Override // jy3
    public final void release() {
    }

    @Override // wf2
    public final void w1() {
    }

    private final void C1(s95 s95Var) {
    }

    private final void y1(s95 s95Var) {
    }

    @Override // ao1
    public final void A0(do1 do1Var) {
    }

    @Override // wf2
    public final void B0(dg2 dg2Var) {
    }

    @Override // ao1
    public final void C(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override // wf2
    public final void D1(dg2 dg2Var) {
    }

    @Override // wf2
    public final void E(dg2 dg2Var) {
    }

    @Override // wf2
    public final void F1(dg2 dg2Var) {
    }

    @Override // wf2
    public final void K0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void M1(dg2 dg2Var) {
    }

    @Override // wf2
    public final void O(dg2 dg2Var) {
    }

    @Override // wf2
    public final void O0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void Q(dg2 dg2Var) {
    }

    @Override // wf2
    public final void R0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void S(qh7 qh7Var) {
    }

    @Override // wf2
    public final void U0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void V(int i) {
    }

    @Override // wf2
    public final void W0(dg2 dg2Var) {
    }

    @Override // y68
    public final void Z0(long j) {
    }

    @Override // wf2
    public final void b0(qh7 qh7Var) {
    }

    @Override // wf2
    public final void b2(dg2 dg2Var) {
    }

    @Override // wf2
    public final void c0(String str) {
    }

    @Override // wf2
    public final void c1(dg2 dg2Var) {
    }

    @Override // wf2
    public final void f0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void i1(nh7 nh7Var) {
    }

    @Override // wf2
    public final void i2(dg2 dg2Var) {
    }

    @Override // wf2
    public final void k(dg2 dg2Var) {
    }

    @Override // ao1
    public final void l(do1 do1Var) {
    }

    @Override // ao1
    public final void p0(long j) {
    }

    @Override // ao1
    public final void r(do1 do1Var) {
    }

    @Override // wf2
    public final void r1(dg2 dg2Var) {
    }

    @Override // ao1
    public final void t0(do1 do1Var) {
    }

    @Override // ao1
    public final void y0(do1 do1Var) {
    }

    @Override // wf2
    public final void z(dg2 dg2Var) {
    }

    @Override // tf4
    public final void z1(iga igaVar) {
    }

    @Override // q95
    public final void G0(s95 s95Var, long j) {
    }

    @Override // wf2
    public final void H0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // wf2
    public final void H1(String str, String str2) {
    }

    @Override // wf2
    public final void K1(dg2 dg2Var, mj8 mj8Var) {
    }

    @Override // ao1
    public final void L(do1 do1Var, int i) {
    }

    @Override // wf2
    public final void S1(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // wf2
    public final void T(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // wf2
    public final void d0(dg2 dg2Var, int i) {
    }

    @Override // jy3
    public final void g0(Looper looper, jw8 jw8Var) {
    }

    @Override // wf2
    public final void g1(dg2 dg2Var, boolean z) {
    }

    @Override // wf2
    public final void i0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ao1
    public final void n(do1 do1Var, String str) {
    }

    @Override // wf2
    public final void n1(dg2 dg2Var, int i) {
    }

    @Override // wf2
    public final void q0(dg2 dg2Var, long j) {
    }

    @Override // wf2
    public final void t1(dg2 dg2Var, gt0 gt0Var) {
    }

    @Override // wf2
    public final void z0(dg2 dg2Var, boolean z) {
    }

    @Override // wf2
    public final void B1(dg2 dg2Var, TLObject tLObject, boolean z) {
    }

    @Override // ao1
    public final void C0(yd2 yd2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // wf2
    public final void D(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // wf2
    public final void H(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // wf2
    public final void L0(dg2 dg2Var, float f2, float f3) {
    }

    @Override // ao1
    public final void M0(do1 do1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // wf2
    public final void Z1(dg2 dg2Var, float f2, float f3) {
    }

    @Override // wf2
    public final void b1(dg2 dg2Var, float f2, float f3) {
    }

    @Override // wf2
    public final void d2(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override // wf2
    public final void k0(dg2 dg2Var, int i, int i2) {
    }

    @Override // wf2
    public final void o1(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override // ao1
    public final void p(do1 do1Var, int i, int i2) {
    }

    @Override // wf2
    public final void v(dg2 dg2Var, float f2, float f3) {
    }

    @Override // wf2
    public final void U(dg2 dg2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // wf2
    public final void m0(dg2 dg2Var, float f2, float f3, boolean z) {
    }

    @Override // wf2
    public final void o(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // tba
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // tba
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override // wf2
    public final void y(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // wf2
    public final void F(dg2 dg2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // ao1
    public final void K(do1 do1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // wf2
    public final void S0(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // wf2
    public final void Y0(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // wf2
    public final void R1(dg2 dg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // wf2
    public final void p1(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
