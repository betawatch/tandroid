// default package

import android.graphics.RectF;
import android.os.SystemClock;
import android.text.style.CharacterStyle;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class kj5 implements iz2, cf9, sb8, w8c, yl0, m40, snc, fd2, f40, a43, oe6 {
    public static kj5 F;
    public final /* synthetic */ byte a;
    public static final /* synthetic */ kj5 b = new kj5(1);
    public static final /* synthetic */ kj5 c = new kj5(2);
    public static final kj5 d = new kj5(3);
    public static final /* synthetic */ kj5 e = new kj5(4);
    public static final /* synthetic */ kj5 f = new kj5(5);
    public static final kj5 h = new kj5(6);
    public static final kj5 n = new kj5(7);
    public static final kj5 r = new kj5(8);
    public static final kj5 s = new kj5(9);
    public static final kj5 w = new kj5(10);
    public static final kj5 x = new kj5(11);
    public static final kj5 y = new kj5(12);
    public static final /* synthetic */ kj5 E = new kj5(13);

    public /* synthetic */ kj5(byte b2) {
        this.a = b2;
    }

    @Override // fd2
    public final boolean A1(om omVar) {
        return false;
    }

    @Override // yl0
    public final float B0() {
        return -1.0f;
    }

    @Override // sb8
    public final Object D(tj9 tj9Var) {
        return Integer.valueOf(((vde) tj9Var).b);
    }

    @Override // fd2
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // fd2
    public final boolean G0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // fd2
    public final ij8 J1() {
        return null;
    }

    @Override // fd2
    public final boolean K() {
        return false;
    }

    @Override // fd2
    public final boolean L1(long j) {
        return false;
    }

    @Override // fd2
    public final boolean M() {
        return false;
    }

    @Override // fd2
    public final String M0(ld2 ld2Var) {
        return null;
    }

    @Override // fd2
    public final int N() {
        return 0;
    }

    @Override // fd2
    public final int P(ld2 ld2Var) {
        return 0;
    }

    @Override // fd2
    public final boolean P0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // yl0
    public final int Q1() {
        return 0;
    }

    @Override // fd2
    public final boolean R1(t87 t87Var) {
        return true;
    }

    @Override // fd2
    public final kw1 S() {
        return null;
    }

    @Override // yl0
    public final int V() {
        return 0;
    }

    @Override // fd2
    public final boolean V1(ld2 ld2Var, TLRPC.User user) {
        return false;
    }

    @Override // fd2
    public final boolean W1(ld2 ld2Var) {
        return false;
    }

    @Override // fd2
    public final boolean Z() {
        return false;
    }

    @Override // oe6
    public final void a() {
        synchronized (qod.a) {
            Object obj = qod.b;
            synchronized (obj) {
                try {
                    if (qod.c) {
                        return;
                    }
                    long b2 = qod.b();
                    synchronized (obj) {
                        SystemClock.elapsedRealtime();
                        qod.d = b2;
                        qod.c = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // fd2
    public final CharacterStyle a0(ld2 ld2Var) {
        return null;
    }

    @Override // cf9
    public final void accept(Object obj, Object obj2) {
        ji6 ji6Var = lqd.H;
        ((iid) ((tsf) obj).k()).Z();
        ((TaskCompletionSource) obj2).setResult(null);
    }

    @Override // w8c
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // fd2
    public final boolean b() {
        return false;
    }

    @Override // snc
    public pnc c(Class cls, b43 b43Var) {
        switch (this.a) {
            case 21:
                b43Var.getClass();
                break;
            default:
                b43Var.getClass();
                break;
        }
        return j(cls);
    }

    @Override // fd2
    public final boolean c0() {
        return false;
    }

    @Override // snc
    public final pnc f(zj2 zj2Var, b43 b43Var) {
        switch (this.a) {
            case 21:
                return utb.a(this, zj2Var, b43Var);
            default:
                b43Var.getClass();
                Class a = zj2Var.a();
                a.getClass();
                return c(a, b43Var);
        }
    }

    @Override // fd2
    public final boolean g() {
        return true;
    }

    public final void i(p54 p54Var) {
        p54Var.a(x4f.class, mje.a);
        p54Var.a(mcf.class, que.a);
        p54Var.a(a5f.class, rje.a);
        p54Var.a(n5f.class, bke.a);
        p54Var.a(f5f.class, xje.a);
        p54Var.a(j5f.class, gke.a);
        p54Var.a(f0f.class, gfe.a);
        p54Var.a(zze.class, afe.a);
        p54Var.a(t2f.class, aie.a);
        p54Var.a(acf.class, tse.a);
        p54Var.a(wze.class, uee.a);
        p54Var.a(rze.class, oee.a);
        p54Var.a(z6f.class, vme.a);
        p54Var.a(lef.class, nge.a);
        p54Var.a(b2f.class, ahe.a);
        p54Var.a(k1f.class, hge.a);
        p54Var.a(e7f.class, ane.a);
        p54Var.a(qbf.class, fse.a);
        p54Var.a(ubf.class, lse.a);
        p54Var.a(ebf.class, zre.a);
        p54Var.a(e6f.class, ple.a);
        p54Var.a(jef.class, p9e.a);
        p54Var.a(k6f.class, vle.a);
        p54Var.a(j7f.class, gne.a);
        p54Var.a(t8f.class, koe.a);
        p54Var.a(j8f.class, eoe.a);
        p54Var.a(y7f.class, xne.a);
        p54Var.a(k9f.class, ipe.a);
        p54Var.a(n9f.class, ope.a);
        p54Var.a(u9f.class, aqe.a);
        p54Var.a(q9f.class, upe.a);
        p54Var.a(b6f.class, kle.a);
        p54Var.a(x9f.class, fqe.a);
        p54Var.a(aaf.class, jqe.a);
        p54Var.a(daf.class, nqe.a);
        p54Var.a(iaf.class, tqe.a);
        p54Var.a(abf.class, rre.a);
        p54Var.a(xaf.class, wre.a);
        p54Var.a(g9f.class, ooe.a);
        p54Var.a(u3f.class, eje.a);
        p54Var.a(a9f.class, woe.a);
        p54Var.a(w8f.class, soe.a);
        p54Var.a(eic.class, bpe.a);
        p54Var.a(wbf.class, pse.a);
        p54Var.a(wcf.class, jve.a);
        p54Var.a(dxe.class, gbe.a);
        p54Var.a(vwe.class, rae.a);
        p54Var.a(rwe.class, kae.a);
        p54Var.a(zwe.class, xae.a);
        p54Var.a(kxe.class, rbe.a);
        p54Var.a(ixe.class, lbe.a);
        p54Var.a(oxe.class, xbe.a);
        p54Var.a(rxe.class, cce.a);
        p54Var.a(lye.class, jde.a);
        p54Var.a(tye.class, ode.a);
        p54Var.a(wye.class, sde.a);
        p54Var.a(k3e.class, u8e.a);
        p54Var.a(q3e.class, f9e.a);
        p54Var.a(kn2.class, z8e.a);
        p54Var.a(d3f.class, sie.a);
        p54Var.a(l0f.class, nfe.a);
        p54Var.a(lxd.class, a4e.a);
        p54Var.a(t9.class, h4e.a);
        p54Var.a(b1f.class, xfe.a);
        p54Var.a(vxd.class, z4e.a);
        p54Var.a(mv5.class, f5e.a);
        p54Var.a(wzd.class, g6e.a);
        p54Var.a(ozd.class, m6e.a);
        p54Var.a(gyd.class, l5e.a);
        p54Var.a(byd.class, s5e.a);
        p54Var.a(x0e.class, r6e.a);
        p54Var.a(l0e.class, v6e.a);
        p54Var.a(k1e.class, a7e.a);
        p54Var.a(e1e.class, e7e.a);
        p54Var.a(f3e.class, n8e.a);
        p54Var.a(z2e.class, r8e.a);
        p54Var.a(u1e.class, j7e.a);
        p54Var.a(q1e.class, o7e.a);
        p54Var.a(f2e.class, t7e.a);
        p54Var.a(b2e.class, x7e.a);
        p54Var.a(odf.class, ste.a);
        p54Var.a(ycf.class, sfe.a);
        p54Var.a(hdf.class, cle.a);
        p54Var.a(fdf.class, xke.a);
        p54Var.a(adf.class, vge.a);
        p54Var.a(ldf.class, lte.a);
        p54Var.a(jdf.class, ite.a);
        p54Var.a(sdf.class, yte.a);
        p54Var.a(ddf.class, gie.a);
        p54Var.a(aef.class, sve.a);
        p54Var.a(xdf.class, xve.a);
        p54Var.a(udf.class, pve.a);
        p54Var.a(bcf.class, cue.a);
        p54Var.a(x2f.class, mie.a);
        p54Var.a(z3f.class, ije.a);
        p54Var.a(lwe.class, v9e.a);
        p54Var.a(f2f.class, the.a);
        p54Var.a(q3f.class, xie.a);
        p54Var.a(f1f.class, cge.a);
        p54Var.a(x5f.class, rke.a);
        p54Var.a(r5f.class, mke.a);
        p54Var.a(bxd.class, w3e.a);
        p54Var.a(pcf.class, wue.a);
        p54Var.a(ucf.class, fve.a);
        p54Var.a(rcf.class, bve.a);
        p54Var.a(gwe.class, i9e.a);
        p54Var.a(lze.class, hee.a);
        p54Var.a(hze.class, dee.a);
        p54Var.a(bze.class, zde.a);
        p54Var.a(n6f.class, bme.a);
        p54Var.a(v6f.class, rme.a);
        p54Var.a(q6f.class, hme.a);
        p54Var.a(kzd.class, x5e.a);
        p54Var.a(ezd.class, b6e.a);
        p54Var.a(laf.class, yqe.a);
        p54Var.a(waf.class, nre.a);
        p54Var.a(paf.class, dre.a);
        p54Var.a(taf.class, ire.a);
        p54Var.a(s2e.class, c8e.a);
        p54Var.a(m2e.class, g8e.a);
        p54Var.a(gcf.class, lue.a);
        p54Var.a(dcf.class, gue.a);
    }

    @Override // f40
    public final void i0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        shortBuffer2.put(shortBuffer);
    }

    @Override // fd2
    public final boolean i1() {
        return false;
    }

    @Override // fd2
    public final boolean i2(int i) {
        return false;
    }

    public pnc j(Class cls) {
        switch (this.a) {
            case 21:
                return new te6();
            default:
                return oxe.a(cls);
        }
    }

    @Override // fd2
    public final /* synthetic */ boolean j1(t87 t87Var) {
        return cq1.a(t87Var);
    }

    @Override // fd2
    public final boolean j2(ld2 ld2Var, t87 t87Var) {
        return false;
    }

    @Override // fd2
    public final boolean k0(ld2 ld2Var, boolean z) {
        return false;
    }

    @Override // fd2
    public final boolean k1(ld2 ld2Var, int i) {
        return false;
    }

    @Override // fd2
    public final asb l2() {
        return null;
    }

    @Override // yl0
    public final int m0() {
        return 0;
    }

    @Override // yl0
    public final float m1() {
        return 0.0f;
    }

    @Override // fd2
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // yl0
    public final int p1() {
        return 0;
    }

    @Override // m40
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            m40.o.s(shortBuffer, i, shortBuffer2, i2, i3);
            return;
        }
        if (i > i2) {
            m40.m.s(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            of6.i("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override // fd2
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // fd2
    public final String u(long j) {
        return null;
    }

    @Override // fd2
    public final void u1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        k11.u(ld2Var.getContext(), str);
    }

    @Override // yl0
    public final int v0() {
        return 0;
    }

    @Override // fd2
    public final boolean w0(ld2 ld2Var) {
        return false;
    }

    @Override // fd2
    public final boolean w1() {
        return false;
    }

    @Override // yl0
    public final float x0() {
        return -1.0f;
    }

    @Override // yl0
    public final int x1() {
        return 0;
    }

    @Override // fd2
    public final boolean y0(long j) {
        return false;
    }

    @Override // fd2
    public final void Q0() {
    }

    @Override // fd2
    public final void d() {
    }

    @Override // fd2
    public final void d2() {
    }

    @Override // oe6
    public final void e() {
    }

    @Override // fd2
    public final void h() {
    }

    @Override // fd2
    public final void k2() {
    }

    @Override // fd2
    public final void r() {
    }

    @Override // fd2
    public final void r0() {
    }

    @Override // fd2
    public final void z1() {
    }

    @Override // fd2
    public final void A(ld2 ld2Var) {
    }

    @Override // fd2
    public final void C0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void G(ld2 ld2Var) {
    }

    @Override // fd2
    public final void G1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void I1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void J0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void N0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void N1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void O(ld2 ld2Var) {
    }

    @Override // fd2
    public final void Q(ld2 ld2Var) {
    }

    @Override // fd2
    public final void T(t87 t87Var) {
    }

    @Override // fd2
    public final void T0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void X0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void Y(int i) {
    }

    @Override // fd2
    public final void Z0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void d0(t87 t87Var) {
    }

    @Override // fd2
    public final void e2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void g0(String str) {
    }

    @Override // fd2
    public final void h1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void j0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void l(ld2 ld2Var) {
    }

    @Override // fd2
    public final void m2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void n1(q87 q87Var) {
    }

    @Override // fd2
    public final void v1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void A0(ld2 ld2Var, boolean z) {
    }

    @Override // fd2
    public final void I0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void K1(String str, String str2) {
    }

    @Override // fd2
    public final void M1(ld2 ld2Var, r88 r88Var) {
    }

    @Override // fd2
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // fd2
    public final void U1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // fd2
    public final void h0(ld2 ld2Var, int i) {
    }

    @Override // fd2
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void l1(ld2 ld2Var, boolean z) {
    }

    @Override // fd2
    public final void q1(ld2 ld2Var, int i) {
    }

    @Override // fd2
    public final void u0(ld2 ld2Var, long j) {
    }

    @Override // fd2
    public final void y1(ld2 ld2Var, fr0 fr0Var) {
    }

    @Override // fd2
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // fd2
    public final void F1(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    @Override // fd2
    public final void K0(ld2 ld2Var, float f2, float f3) {
    }

    @Override // fd2
    public final void L(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // fd2
    public final void a2(ld2 ld2Var, float f2, float f3) {
    }

    @Override // fd2
    public final void f1(ld2 ld2Var, float f2, float f3) {
    }

    @Override // fd2
    public final void h2(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void n0(ld2 ld2Var, int i, int i2) {
    }

    @Override // fd2
    public final void r1(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // f40
    public final int s1(int i, int i2, int i3) {
        return i;
    }

    @Override // fd2
    public final void v(ld2 ld2Var, float f2, float f3) {
    }

    @Override // fd2
    public final void W(ld2 ld2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // fd2
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // fd2
    public final void q0(ld2 ld2Var, float f2, float f3, boolean z) {
    }

    @Override // fd2
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // fd2
    public final void H(ld2 ld2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // fd2
    public final void U0(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // fd2
    public final void b1(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // fd2
    public final void T1(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // fd2
    public final void t1(t87 t87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
