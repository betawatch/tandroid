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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class sh5 implements wx2, hd9, x98, w6c, bl0, p30, plc, zb2, i30, n23, wc6 {
    public static sh5 F;
    public final /* synthetic */ byte a;
    public static final /* synthetic */ sh5 b = new sh5(1);
    public static final /* synthetic */ sh5 c = new sh5(2);
    public static final sh5 d = new sh5(3);
    public static final /* synthetic */ sh5 e = new sh5(4);
    public static final /* synthetic */ sh5 f = new sh5(5);
    public static final sh5 h = new sh5(6);
    public static final sh5 n = new sh5(7);
    public static final sh5 r = new sh5(8);
    public static final sh5 s = new sh5(9);
    public static final sh5 w = new sh5(10);
    public static final sh5 x = new sh5(11);
    public static final sh5 y = new sh5(12);
    public static final /* synthetic */ sh5 E = new sh5(13);

    public /* synthetic */ sh5(byte b2) {
        this.a = b2;
    }

    @Override // zb2
    public final boolean A1(hm hmVar) {
        return false;
    }

    @Override // bl0
    public final float B0() {
        return -1.0f;
    }

    @Override // bl0
    public final float D0() {
        return -1.0f;
    }

    @Override // zb2
    public final boolean E(fc2 fc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // zb2
    public final boolean G0(fc2 fc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // zb2
    public final nh8 J1() {
        return null;
    }

    @Override // zb2
    public final boolean K() {
        return false;
    }

    @Override // zb2
    public final boolean L1(long j) {
        return false;
    }

    @Override // zb2
    public final boolean M() {
        return false;
    }

    @Override // zb2
    public final String M0(fc2 fc2Var) {
        return null;
    }

    @Override // zb2
    public final int N() {
        return 0;
    }

    @Override // zb2
    public final int P(fc2 fc2Var) {
        return 0;
    }

    @Override // zb2
    public final boolean P0(fc2 fc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // bl0
    public final int Q1() {
        return 0;
    }

    @Override // zb2
    public final boolean R1(a77 a77Var) {
        return true;
    }

    @Override // zb2
    public final lv1 S() {
        return null;
    }

    @Override // x98
    public final Object V(zh9 zh9Var) {
        return Integer.valueOf(((tbe) zh9Var).b);
    }

    @Override // zb2
    public final boolean V1(fc2 fc2Var, TLRPC.User user) {
        return false;
    }

    @Override // zb2
    public final boolean W1(fc2 fc2Var) {
        return false;
    }

    @Override // bl0
    public final int X() {
        return 0;
    }

    @Override // zb2
    public final boolean Z() {
        return false;
    }

    @Override // wc6
    public final void a() {
        synchronized (lmd.a) {
            Object obj = lmd.b;
            synchronized (obj) {
                try {
                    if (lmd.c) {
                        return;
                    }
                    long b2 = lmd.b();
                    synchronized (obj) {
                        SystemClock.elapsedRealtime();
                        lmd.d = b2;
                        lmd.c = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // zb2
    public final CharacterStyle a0(fc2 fc2Var) {
        return null;
    }

    @Override // hd9
    public final void accept(Object obj, Object obj2) {
        rg6 rg6Var = god.H;
        ((fgd) ((qqf) obj).k()).Z();
        ((TaskCompletionSource) obj2).setResult(null);
    }

    @Override // w6c
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // zb2
    public final boolean b() {
        return false;
    }

    @Override // zb2
    public final boolean c0() {
        return false;
    }

    public final void e(y34 y34Var) {
        y34Var.a(w2f.class, khe.a);
        y34Var.a(jaf.class, ose.a);
        y34Var.a(z2f.class, phe.a);
        y34Var.a(m3f.class, zhe.a);
        y34Var.a(e3f.class, vhe.a);
        y34Var.a(i3f.class, eie.a);
        y34Var.a(eye.class, ede.a);
        y34Var.a(yxe.class, yce.a);
        y34Var.a(s0f.class, xfe.a);
        y34Var.a(x9f.class, rqe.a);
        y34Var.a(vxe.class, sce.a);
        y34Var.a(qxe.class, mce.a);
        y34Var.a(x4f.class, tke.a);
        y34Var.a(icf.class, lee.a);
        y34Var.a(a0f.class, yee.a);
        y34Var.a(jze.class, fee.a);
        y34Var.a(c5f.class, yke.a);
        y34Var.a(n9f.class, dqe.a);
        y34Var.a(r9f.class, jqe.a);
        y34Var.a(b9f.class, xpe.a);
        y34Var.a(c4f.class, nje.a);
        y34Var.a(gcf.class, m7e.a);
        y34Var.a(i4f.class, tje.a);
        y34Var.a(h5f.class, ele.a);
        y34Var.a(q6f.class, ime.a);
        y34Var.a(h6f.class, cme.a);
        y34Var.a(w5f.class, vle.a);
        y34Var.a(h7f.class, gne.a);
        y34Var.a(k7f.class, mne.a);
        y34Var.a(r7f.class, yne.a);
        y34Var.a(n7f.class, sne.a);
        y34Var.a(chb.class, ije.a);
        y34Var.a(u7f.class, doe.a);
        y34Var.a(x7f.class, hoe.a);
        y34Var.a(a8f.class, loe.a);
        y34Var.a(f8f.class, roe.a);
        y34Var.a(x8f.class, ppe.a);
        y34Var.a(u8f.class, upe.a);
        y34Var.a(d7f.class, mme.a);
        y34Var.a(t1f.class, che.a);
        y34Var.a(x6f.class, ume.a);
        y34Var.a(t6f.class, qme.a);
        y34Var.a(a7f.class, zme.a);
        y34Var.a(ujd.class, nqe.a);
        y34Var.a(taf.class, ite.a);
        y34Var.a(cve.class, e9e.a);
        y34Var.a(uue.class, p8e.a);
        y34Var.a(que.class, i8e.a);
        y34Var.a(yue.class, v8e.a);
        y34Var.a(jve.class, p9e.a);
        y34Var.a(hve.class, j9e.a);
        y34Var.a(nve.class, v9e.a);
        y34Var.a(qve.class, aae.a);
        y34Var.a(kwe.class, hbe.a);
        y34Var.a(swe.class, mbe.a);
        y34Var.a(vwe.class, qbe.a);
        y34Var.a(dm2.class, r6e.a);
        y34Var.a(n1e.class, c7e.a);
        y34Var.a(j1e.class, w6e.a);
        y34Var.a(c1f.class, qge.a);
        y34Var.a(kye.class, lde.a);
        y34Var.a(hvd.class, x1e.a);
        y34Var.a(t9.class, e2e.a);
        y34Var.a(aze.class, vde.a);
        y34Var.a(rvd.class, w2e.a);
        y34Var.a(ut5.class, c3e.a);
        y34Var.a(txd.class, d4e.a);
        y34Var.a(lxd.class, j4e.a);
        y34Var.a(cwd.class, i3e.a);
        y34Var.a(xvd.class, p3e.a);
        y34Var.a(uyd.class, o4e.a);
        y34Var.a(iyd.class, s4e.a);
        y34Var.a(hzd.class, x4e.a);
        y34Var.a(bzd.class, b5e.a);
        y34Var.a(c1e.class, k6e.a);
        y34Var.a(w0e.class, o6e.a);
        y34Var.a(rzd.class, g5e.a);
        y34Var.a(nzd.class, l5e.a);
        y34Var.a(c0e.class, q5e.a);
        y34Var.a(yzd.class, u5e.a);
        y34Var.a(lbf.class, qre.a);
        y34Var.a(vaf.class, qde.a);
        y34Var.a(dae.class, aje.a);
        y34Var.a(cbf.class, vie.a);
        y34Var.a(xaf.class, tee.a);
        y34Var.a(ibf.class, jre.a);
        y34Var.a(gbf.class, gre.a);
        y34Var.a(pbf.class, wre.a);
        y34Var.a(abf.class, dge.a);
        y34Var.a(xbf.class, rte.a);
        y34Var.a(ubf.class, wte.a);
        y34Var.a(rbf.class, ote.a);
        y34Var.a(y9f.class, ase.a);
        y34Var.a(w0f.class, kge.a);
        y34Var.a(y1f.class, ghe.a);
        y34Var.a(kue.class, s7e.a);
        y34Var.a(e0f.class, qfe.a);
        y34Var.a(p1f.class, vge.a);
        y34Var.a(eze.class, aee.a);
        y34Var.a(v3f.class, pie.a);
        y34Var.a(q3f.class, kie.a);
        y34Var.a(yud.class, t1e.a);
        y34Var.a(maf.class, vse.a);
        y34Var.a(raf.class, ete.a);
        y34Var.a(oaf.class, ate.a);
        y34Var.a(fue.class, f7e.a);
        y34Var.a(kxe.class, fce.a);
        y34Var.a(gxe.class, bce.a);
        y34Var.a(axe.class, xbe.a);
        y34Var.a(imb.class, zje.a);
        y34Var.a(t4f.class, pke.a);
        y34Var.a(o4f.class, fke.a);
        y34Var.a(gxd.class, u3e.a);
        y34Var.a(axd.class, y3e.a);
        y34Var.a(i8f.class, woe.a);
        y34Var.a(t8f.class, lpe.a);
        y34Var.a(m8f.class, bpe.a);
        y34Var.a(q8f.class, gpe.a);
        y34Var.a(p0e.class, z5e.a);
        y34Var.a(j0e.class, d6e.a);
        y34Var.a(daf.class, jse.a);
        y34Var.a(aaf.class, ese.a);
    }

    public mlc f(Class cls, o23 o23Var) {
        switch (this.a) {
            case 21:
                o23Var.getClass();
                break;
            default:
                o23Var.getClass();
                break;
        }
        return g(cls);
    }

    public mlc g(Class cls) {
        switch (this.a) {
            case 21:
                return new bd6();
            default:
                return jve.a(cls);
        }
    }

    @Override // zb2
    public final boolean h() {
        return true;
    }

    @Override // zb2
    public final boolean i1() {
        return false;
    }

    @Override // zb2
    public final boolean i2(int i) {
        return false;
    }

    @Override // plc
    public final mlc j(ti2 ti2Var, o23 o23Var) {
        switch (this.a) {
            case 21:
                return irb.a(this, ti2Var, o23Var);
            default:
                o23Var.getClass();
                Class a = ti2Var.a();
                a.getClass();
                return f(a, o23Var);
        }
    }

    @Override // zb2
    public final /* synthetic */ boolean j1(a77 a77Var) {
        return dp1.a(a77Var);
    }

    @Override // zb2
    public final boolean j2(fc2 fc2Var, a77 a77Var) {
        return false;
    }

    @Override // zb2
    public final boolean k0(fc2 fc2Var, boolean z) {
        return false;
    }

    @Override // zb2
    public final boolean k1(fc2 fc2Var, int i) {
        return false;
    }

    @Override // zb2
    public final zpb l2() {
        return null;
    }

    @Override // bl0
    public final float m1() {
        return 0.0f;
    }

    @Override // zb2
    public final boolean o0(fc2 fc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // bl0
    public final int p0() {
        return 0;
    }

    @Override // bl0
    public final int p1() {
        return 0;
    }

    @Override // p30
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            p30.o.s(shortBuffer, i, shortBuffer2, i2, i3);
            return;
        }
        if (i > i2) {
            p30.m.s(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            wd6.i("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override // zb2
    public final boolean s0(fc2 fc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // zb2
    public final String t(long j) {
        return null;
    }

    @Override // i30
    public final void t0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        shortBuffer2.put(shortBuffer);
    }

    @Override // zb2
    public final void u1(fc2 fc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(fc2Var.getContext(), str);
    }

    @Override // zb2
    public final boolean w0(fc2 fc2Var) {
        return false;
    }

    @Override // zb2
    public final boolean w1() {
        return false;
    }

    @Override // bl0
    public final int x0() {
        return 0;
    }

    @Override // bl0
    public final int x1() {
        return 0;
    }

    @Override // zb2
    public final boolean y0(long j) {
        return false;
    }

    @Override // zb2
    public final void Q0() {
    }

    @Override // wc6
    public final void c() {
    }

    @Override // zb2
    public final void d() {
    }

    @Override // zb2
    public final void d2() {
    }

    @Override // zb2
    public final void i() {
    }

    @Override // zb2
    public final void k2() {
    }

    @Override // zb2
    public final void q() {
    }

    @Override // zb2
    public final void r0() {
    }

    @Override // zb2
    public final void z1() {
    }

    @Override // zb2
    public final void A(fc2 fc2Var) {
    }

    @Override // zb2
    public final void C0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void G(fc2 fc2Var) {
    }

    @Override // zb2
    public final void G1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void I1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void J0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void N0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void N1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void O(fc2 fc2Var) {
    }

    @Override // zb2
    public final void Q(fc2 fc2Var) {
    }

    @Override // zb2
    public final void T(a77 a77Var) {
    }

    @Override // zb2
    public final void U0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void Y(int i) {
    }

    @Override // zb2
    public final void Y0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void a1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void d0(a77 a77Var) {
    }

    @Override // zb2
    public final void e2(fc2 fc2Var) {
    }

    @Override // zb2
    public final void g0(String str) {
    }

    @Override // zb2
    public final void h1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void j0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void k(fc2 fc2Var) {
    }

    @Override // zb2
    public final void m2(fc2 fc2Var) {
    }

    @Override // zb2
    public final void n1(x67 x67Var) {
    }

    @Override // zb2
    public final void v1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void A0(fc2 fc2Var, boolean z) {
    }

    @Override // zb2
    public final void I0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // zb2
    public final void K1(String str, String str2) {
    }

    @Override // zb2
    public final void M1(fc2 fc2Var, x68 x68Var) {
    }

    @Override // zb2
    public final void U(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // zb2
    public final void U1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // zb2
    public final void h0(fc2 fc2Var, int i) {
    }

    @Override // zb2
    public final void l0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // zb2
    public final void l1(fc2 fc2Var, boolean z) {
    }

    @Override // zb2
    public final void q1(fc2 fc2Var, int i) {
    }

    @Override // zb2
    public final void u0(fc2 fc2Var, long j) {
    }

    @Override // zb2
    public final void y1(fc2 fc2Var, iq0 iq0Var) {
    }

    @Override // zb2
    public final void F(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // zb2
    public final void F1(fc2 fc2Var, TLObject tLObject, boolean z) {
    }

    @Override // zb2
    public final void K0(fc2 fc2Var, float f2, float f3) {
    }

    @Override // zb2
    public final void L(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // zb2
    public final void a2(fc2 fc2Var, float f2, float f3) {
    }

    @Override // zb2
    public final void f1(fc2 fc2Var, float f2, float f3) {
    }

    @Override // zb2
    public final void h2(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override // zb2
    public final void n0(fc2 fc2Var, int i, int i2) {
    }

    @Override // zb2
    public final void r1(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override // i30
    public final int s1(int i, int i2, int i3) {
        return i;
    }

    @Override // zb2
    public final void u(fc2 fc2Var, float f2, float f3) {
    }

    @Override // zb2
    public final void W(fc2 fc2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // zb2
    public final void m(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // zb2
    public final void q0(fc2 fc2Var, float f2, float f3, boolean z) {
    }

    @Override // zb2
    public final void z(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // zb2
    public final void H(fc2 fc2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // zb2
    public final void V0(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // zb2
    public final void c1(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // zb2
    public final void T1(fc2 fc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // zb2
    public final void t1(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
