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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class nm5 implements zz2, pk9, zg8, xfc, im0, y40, kvc, rd2, r40, s43, vh6 {
    public static nm5 F;
    public final /* synthetic */ byte a;
    public static final /* synthetic */ nm5 b = new nm5(1);
    public static final /* synthetic */ nm5 c = new nm5(2);
    public static final nm5 d = new nm5(3);
    public static final /* synthetic */ nm5 e = new nm5(4);
    public static final /* synthetic */ nm5 f = new nm5(5);
    public static final nm5 h = new nm5(6);
    public static final nm5 n = new nm5(7);
    public static final nm5 r = new nm5(8);
    public static final nm5 s = new nm5(9);
    public static final nm5 w = new nm5(10);
    public static final nm5 x = new nm5(11);
    public static final nm5 y = new nm5(12);
    public static final /* synthetic */ nm5 E = new nm5(13);

    public /* synthetic */ nm5(byte b2) {
        this.a = b2;
    }

    @Override // rd2
    public final boolean A0(yd2 yd2Var) {
        return false;
    }

    @Override // rd2
    public final int B0() {
        return 0;
    }

    @Override // rd2
    public final void D1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        s11.u(yd2Var.getContext(), str);
    }

    @Override // rd2
    public final boolean E(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // rd2
    public final boolean F1() {
        return false;
    }

    @Override // rd2
    public final boolean G0(long j) {
        return false;
    }

    @Override // im0
    public final int H0() {
        return 0;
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

    @Override // im0
    public final int P0() {
        return 0;
    }

    @Override // im0
    public final int P1() {
        return 0;
    }

    @Override // rd2
    public final boolean Q0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // r40
    public final void S(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        shortBuffer2.put(shortBuffer);
    }

    @Override // im0
    public final float S0() {
        return -1.0f;
    }

    @Override // im0
    public final float T0() {
        return -1.0f;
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

    @Override // vh6
    public final void a() {
        synchronized (gwd.a) {
            Object obj = gwd.b;
            synchronized (obj) {
                try {
                    if (gwd.c) {
                        return;
                    }
                    long b2 = gwd.b();
                    synchronized (obj) {
                        SystemClock.elapsedRealtime();
                        gwd.d = b2;
                        gwd.c = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // pk9
    public final void accept(Object obj, Object obj2) {
        ql6 ql6Var = fyd.H;
        ((cqd) ((n0g) obj).k()).Z();
        ((TaskCompletionSource) obj2).setResult(null);
    }

    @Override // xfc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // rd2
    public final boolean b() {
        return false;
    }

    public final void d(l64 l64Var) {
        l64Var.a(scf.class, gre.a);
        l64Var.a(gkf.class, k2f.a);
        l64Var.a(vcf.class, lre.a);
        l64Var.a(idf.class, vre.a);
        l64Var.a(adf.class, rre.a);
        l64Var.a(lja.class, ase.a);
        l64Var.a(a8f.class, bne.a);
        l64Var.a(u7f.class, vme.a);
        l64Var.a(oaf.class, upe.a);
        l64Var.a(std.class, n0f.a);
        l64Var.a(r7f.class, pme.a);
        l64Var.a(m7f.class, jme.a);
        l64Var.a(uef.class, pue.a);
        l64Var.a(fmf.class, ioe.a);
        l64Var.a(w9f.class, voe.a);
        l64Var.a(f9f.class, coe.a);
        l64Var.a(zef.class, uue.a);
        l64Var.a(kjf.class, zze.a);
        l64Var.a(ojf.class, f0f.a);
        l64Var.a(yif.class, tze.a);
        l64Var.a(kpb.class, jte.a);
        l64Var.a(dmf.class, khe.a);
        l64Var.a(fef.class, pte.a);
        l64Var.a(eff.class, ave.a);
        l64Var.a(ngf.class, ewe.a);
        l64Var.a(egf.class, yve.a);
        l64Var.a(tff.class, rve.a);
        l64Var.a(ehf.class, cxe.a);
        l64Var.a(hhf.class, ixe.a);
        l64Var.a(ohf.class, uxe.a);
        l64Var.a(khf.class, oxe.a);
        l64Var.a(wdf.class, ete.a);
        l64Var.a(rhf.class, zxe.a);
        l64Var.a(uhf.class, dye.a);
        l64Var.a(xhf.class, hye.a);
        l64Var.a(cif.class, nye.a);
        l64Var.a(uif.class, lze.a);
        l64Var.a(rif.class, qze.a);
        l64Var.a(ppc.class, iwe.a);
        l64Var.a(pbf.class, yqe.a);
        l64Var.a(ugf.class, qwe.a);
        l64Var.a(qgf.class, mwe.a);
        l64Var.a(ygf.class, vwe.a);
        l64Var.a(qjf.class, j0f.a);
        l64Var.a(qkf.class, d3f.a);
        l64Var.a(y4f.class, bje.a);
        l64Var.a(q4f.class, mie.a);
        l64Var.a(m4f.class, fie.a);
        l64Var.a(u4f.class, sie.a);
        l64Var.a(f5f.class, mje.a);
        l64Var.a(d5f.class, gje.a);
        l64Var.a(j5f.class, sje.a);
        l64Var.a(m5f.class, xje.a);
        l64Var.a(g6f.class, ele.a);
        l64Var.a(o6f.class, jle.a);
        l64Var.a(r6f.class, nle.a);
        l64Var.a(do2.class, pge.a);
        l64Var.a(kbe.class, ahe.a);
        l64Var.a(gbe.class, uge.a);
        l64Var.a(yaf.class, mqe.a);
        l64Var.a(g8f.class, ine.a);
        l64Var.a(g5e.class, ube.a);
        l64Var.a(y9.class, bce.a);
        l64Var.a(w8f.class, sne.a);
        l64Var.a(q5e.class, tce.a);
        l64Var.a(l5e.class, zce.a);
        l64Var.a(q7e.class, aee.a);
        l64Var.a(i7e.class, gee.a);
        l64Var.a(b6e.class, fde.a);
        l64Var.a(w5e.class, mde.a);
        l64Var.a(r8e.class, lee.a);
        l64Var.a(f8e.class, pee.a);
        l64Var.a(e9e.class, uee.a);
        l64Var.a(y8e.class, yee.a);
        l64Var.a(zae.class, ige.a);
        l64Var.a(tae.class, mge.a);
        l64Var.a(o9e.class, dfe.a);
        l64Var.a(k9e.class, ife.a);
        l64Var.a(z9e.class, nfe.a);
        l64Var.a(v9e.class, rfe.a);
        l64Var.a(ilf.class, m1f.a);
        l64Var.a(skf.class, nne.a);
        l64Var.a(blf.class, wse.a);
        l64Var.a(zkf.class, rse.a);
        l64Var.a(ukf.class, qoe.a);
        l64Var.a(flf.class, f1f.a);
        l64Var.a(ake.class, c1f.a);
        l64Var.a(mlf.class, s1f.a);
        l64Var.a(xkf.class, aqe.a);
        l64Var.a(ulf.class, m3f.a);
        l64Var.a(rlf.class, r3f.a);
        l64Var.a(olf.class, j3f.a);
        l64Var.a(vjf.class, w1f.a);
        l64Var.a(saf.class, gqe.a);
        l64Var.a(ubf.class, cre.a);
        l64Var.a(g4f.class, qhe.a);
        l64Var.a(aaf.class, npe.a);
        l64Var.a(lbf.class, rqe.a);
        l64Var.a(a9f.class, xne.a);
        l64Var.a(sdf.class, lse.a);
        l64Var.a(mdf.class, gse.a);
        l64Var.a(x4e.class, qbe.a);
        l64Var.a(jkf.class, q2f.a);
        l64Var.a(okf.class, z2f.a);
        l64Var.a(lkf.class, v2f.a);
        l64Var.a(b4f.class, dhe.a);
        l64Var.a(g7f.class, cme.a);
        l64Var.a(c7f.class, yle.a);
        l64Var.a(w6f.class, ule.a);
        l64Var.a(ief.class, vte.a);
        l64Var.a(qef.class, lue.a);
        l64Var.a(avb.class, bue.a);
        l64Var.a(e7e.class, rde.a);
        l64Var.a(y6e.class, vde.a);
        l64Var.a(fif.class, sye.a);
        l64Var.a(qif.class, hze.a);
        l64Var.a(jif.class, xye.a);
        l64Var.a(nif.class, cze.a);
        l64Var.a(mae.class, wfe.a);
        l64Var.a(gae.class, bge.a);
        l64Var.a(akf.class, f2f.a);
        l64Var.a(xjf.class, a2f.a);
    }

    public hvc e(Class cls) {
        switch (this.a) {
            case 21:
                return new ai6();
            default:
                return j5f.a(cls);
        }
    }

    @Override // rd2
    public final boolean e0() {
        return false;
    }

    @Override // rd2
    public final boolean e2(fc7 fc7Var) {
        return true;
    }

    public hvc f(Class cls, t43 t43Var) {
        switch (this.a) {
            case 21:
                t43Var.getClass();
                break;
            default:
                t43Var.getClass();
                break;
        }
        return e(cls);
    }

    @Override // rd2
    public final CharacterStyle f0(yd2 yd2Var) {
        return null;
    }

    @Override // kvc
    public final hvc g(uk2 uk2Var, t43 t43Var) {
        switch (this.a) {
            case 21:
                return m0c.a(this, uk2Var, t43Var);
            default:
                t43Var.getClass();
                Class a = uk2Var.a();
                a.getClass();
                return f(a, t43Var);
        }
    }

    @Override // y40
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            y40.o.h(shortBuffer, i, shortBuffer2, i2, i3);
            return;
        }
        if (i > i2) {
            y40.m.h(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            vi6.i("Illegal use of PassThroughAudioResampler");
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
        return true;
    }

    @Override // im0
    public final int j() {
        return 0;
    }

    @Override // rd2
    public final boolean j2(yd2 yd2Var) {
        return false;
    }

    @Override // rd2
    public final boolean p0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override // rd2
    public final boolean q1() {
        return false;
    }

    @Override // im0
    public final int r0() {
        return 0;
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

    @Override // zg8
    public final Object x(cp9 cp9Var) {
        return Integer.valueOf(((qle) cp9Var).b);
    }

    @Override // rd2
    public final boolean x0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // im0
    public final float x1() {
        return 0.0f;
    }

    @Override // rd2
    public final ryb x2() {
        return null;
    }

    @Override // im0
    public final int y1() {
        return 0;
    }

    @Override // rd2
    public final void J1() {
    }

    @Override // rd2
    public final void a1() {
    }

    @Override // vh6
    public final void c() {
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

    @Override // rd2
    public final void C(yd2 yd2Var) {
    }

    @Override // rd2
    public final void E1(yd2 yd2Var) {
    }

    @Override // rd2
    public final void H(yd2 yd2Var) {
    }

    @Override // rd2
    public final void L0(yd2 yd2Var) {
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

    @Override // rd2
    public final void k0(String str) {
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

    @Override // rd2
    public final void v1(cc7 cc7Var) {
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

    @Override // rd2
    public final void l0(yd2 yd2Var, int i) {
    }

    @Override // rd2
    public final void q0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // rd2
    public final void t1(yd2 yd2Var, boolean z) {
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

    @Override // rd2
    public final void O(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // rd2
    public final void Q1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override // rd2
    public final void V0(yd2 yd2Var, float f2, float f3) {
    }

    @Override // r40
    public final int i1(int i, int i2, int i3) {
        return i;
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

    @Override // rd2
    public final void f2(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // rd2
    public final void C1(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
