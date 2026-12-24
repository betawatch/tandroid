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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
        l64Var.a(rcf.class, gre.a);
        l64Var.a(fkf.class, k2f.a);
        l64Var.a(ucf.class, lre.a);
        l64Var.a(hdf.class, vre.a);
        l64Var.a(zcf.class, rre.a);
        l64Var.a(lja.class, ase.a);
        l64Var.a(z7f.class, bne.a);
        l64Var.a(t7f.class, vme.a);
        l64Var.a(naf.class, upe.a);
        l64Var.a(std.class, n0f.a);
        l64Var.a(q7f.class, pme.a);
        l64Var.a(l7f.class, jme.a);
        l64Var.a(tef.class, pue.a);
        l64Var.a(emf.class, ioe.a);
        l64Var.a(v9f.class, voe.a);
        l64Var.a(e9f.class, coe.a);
        l64Var.a(yef.class, uue.a);
        l64Var.a(jjf.class, zze.a);
        l64Var.a(njf.class, f0f.a);
        l64Var.a(xif.class, tze.a);
        l64Var.a(kpb.class, jte.a);
        l64Var.a(cmf.class, khe.a);
        l64Var.a(eef.class, pte.a);
        l64Var.a(dff.class, ave.a);
        l64Var.a(mgf.class, ewe.a);
        l64Var.a(dgf.class, yve.a);
        l64Var.a(sff.class, rve.a);
        l64Var.a(dhf.class, cxe.a);
        l64Var.a(ghf.class, ixe.a);
        l64Var.a(nhf.class, uxe.a);
        l64Var.a(jhf.class, oxe.a);
        l64Var.a(vdf.class, ete.a);
        l64Var.a(qhf.class, zxe.a);
        l64Var.a(thf.class, dye.a);
        l64Var.a(whf.class, hye.a);
        l64Var.a(bif.class, nye.a);
        l64Var.a(tif.class, lze.a);
        l64Var.a(qif.class, qze.a);
        l64Var.a(ppc.class, iwe.a);
        l64Var.a(obf.class, yqe.a);
        l64Var.a(tgf.class, qwe.a);
        l64Var.a(pgf.class, mwe.a);
        l64Var.a(xgf.class, vwe.a);
        l64Var.a(pjf.class, j0f.a);
        l64Var.a(pkf.class, d3f.a);
        l64Var.a(x4f.class, bje.a);
        l64Var.a(p4f.class, mie.a);
        l64Var.a(l4f.class, fie.a);
        l64Var.a(t4f.class, sie.a);
        l64Var.a(e5f.class, mje.a);
        l64Var.a(c5f.class, gje.a);
        l64Var.a(i5f.class, sje.a);
        l64Var.a(l5f.class, xje.a);
        l64Var.a(f6f.class, ele.a);
        l64Var.a(n6f.class, jle.a);
        l64Var.a(q6f.class, nle.a);
        l64Var.a(do2.class, pge.a);
        l64Var.a(kbe.class, ahe.a);
        l64Var.a(gbe.class, uge.a);
        l64Var.a(xaf.class, mqe.a);
        l64Var.a(f8f.class, ine.a);
        l64Var.a(g5e.class, ube.a);
        l64Var.a(y9.class, bce.a);
        l64Var.a(v8f.class, sne.a);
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
        l64Var.a(hlf.class, m1f.a);
        l64Var.a(rkf.class, nne.a);
        l64Var.a(alf.class, wse.a);
        l64Var.a(ykf.class, rse.a);
        l64Var.a(tkf.class, qoe.a);
        l64Var.a(elf.class, f1f.a);
        l64Var.a(ake.class, c1f.a);
        l64Var.a(llf.class, s1f.a);
        l64Var.a(wkf.class, aqe.a);
        l64Var.a(tlf.class, m3f.a);
        l64Var.a(qlf.class, r3f.a);
        l64Var.a(nlf.class, j3f.a);
        l64Var.a(ujf.class, w1f.a);
        l64Var.a(raf.class, gqe.a);
        l64Var.a(tbf.class, cre.a);
        l64Var.a(f4f.class, qhe.a);
        l64Var.a(z9f.class, npe.a);
        l64Var.a(kbf.class, rqe.a);
        l64Var.a(z8f.class, xne.a);
        l64Var.a(rdf.class, lse.a);
        l64Var.a(ldf.class, gse.a);
        l64Var.a(x4e.class, qbe.a);
        l64Var.a(ikf.class, q2f.a);
        l64Var.a(nkf.class, z2f.a);
        l64Var.a(kkf.class, v2f.a);
        l64Var.a(a4f.class, dhe.a);
        l64Var.a(f7f.class, cme.a);
        l64Var.a(b7f.class, yle.a);
        l64Var.a(v6f.class, ule.a);
        l64Var.a(hef.class, vte.a);
        l64Var.a(pef.class, lue.a);
        l64Var.a(avb.class, bue.a);
        l64Var.a(e7e.class, rde.a);
        l64Var.a(y6e.class, vde.a);
        l64Var.a(eif.class, sye.a);
        l64Var.a(pif.class, hze.a);
        l64Var.a(iif.class, xye.a);
        l64Var.a(mif.class, cze.a);
        l64Var.a(mae.class, wfe.a);
        l64Var.a(gae.class, bge.a);
        l64Var.a(zjf.class, f2f.a);
        l64Var.a(wjf.class, a2f.a);
    }

    public hvc e(Class cls) {
        switch (this.a) {
            case 21:
                return new ai6();
            default:
                return i5f.a(cls);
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
