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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class dl5 implements sz2, vh9, me8, kbc, im0, x40, iqc, pd2, q40, l43, jg6 {
    public static dl5 F;
    public final /* synthetic */ byte a;
    public static final /* synthetic */ dl5 b = new dl5(1);
    public static final /* synthetic */ dl5 c = new dl5(2);
    public static final dl5 d = new dl5(3);
    public static final /* synthetic */ dl5 e = new dl5(4);
    public static final /* synthetic */ dl5 f = new dl5(5);
    public static final dl5 h = new dl5(6);
    public static final dl5 n = new dl5(7);
    public static final dl5 r = new dl5(8);
    public static final dl5 s = new dl5(9);
    public static final dl5 w = new dl5(10);
    public static final dl5 x = new dl5(11);
    public static final dl5 y = new dl5(12);
    public static final /* synthetic */ dl5 E = new dl5(13);

    public /* synthetic */ dl5(byte b2) {
        this.a = b2;
    }

    @Override // me8
    public final Object B(em9 em9Var) {
        return Integer.valueOf(((ige) em9Var).b);
    }

    @Override // im0
    public final int C0() {
        return 0;
    }

    @Override // pd2
    public final boolean C1(bn bnVar) {
        return false;
    }

    @Override // pd2
    public final boolean D(vd2 vd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // im0
    public final int E1() {
        return 0;
    }

    @Override // im0
    public final float G0() {
        return -1.0f;
    }

    @Override // pd2
    public final boolean H0(vd2 vd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // im0
    public final float I0() {
        return -1.0f;
    }

    @Override // pd2
    public final boolean J() {
        return false;
    }

    @Override // pd2
    public final em8 K1() {
        return null;
    }

    @Override // pd2
    public final boolean M() {
        return false;
    }

    @Override // pd2
    public final boolean M1(long j) {
        return false;
    }

    @Override // pd2
    public final int N() {
        return 0;
    }

    @Override // pd2
    public final String N0(vd2 vd2Var) {
        return null;
    }

    @Override // pd2
    public final int P(vd2 vd2Var) {
        return 0;
    }

    @Override // pd2
    public final tw1 R() {
        return null;
    }

    @Override // pd2
    public final boolean R0(vd2 vd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // pd2
    public final boolean S1(pa7 pa7Var) {
        return true;
    }

    @Override // im0
    public final int U() {
        return 0;
    }

    @Override // pd2
    public final boolean W1(vd2 vd2Var, TLRPC.User user) {
        return false;
    }

    @Override // pd2
    public final boolean X1(vd2 vd2Var) {
        return false;
    }

    @Override // pd2
    public final boolean Y() {
        return false;
    }

    @Override // pd2
    public final CharacterStyle Z(vd2 vd2Var) {
        return null;
    }

    @Override // im0
    public final int Z1() {
        return 0;
    }

    @Override // jg6
    public final void a() {
        synchronized (crd.a) {
            Object obj = crd.b;
            synchronized (obj) {
                try {
                    if (crd.c) {
                        return;
                    }
                    long b2 = crd.b();
                    synchronized (obj) {
                        SystemClock.elapsedRealtime();
                        crd.d = b2;
                        crd.c = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // vh9
    public final void accept(Object obj, Object obj2) {
        ek6 ek6Var = xsd.H;
        ((vkd) ((hvf) obj).k()).Z();
        ((TaskCompletionSource) obj2).setResult(null);
    }

    @Override // kbc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // pd2
    public final boolean b() {
        return false;
    }

    @Override // pd2
    public final boolean c0() {
        return false;
    }

    public final void d(y54 y54Var) {
        y54Var.a(l7f.class, zle.a);
        y54Var.a(zef.class, dxe.a);
        y54Var.a(o7f.class, eme.a);
        y54Var.a(b8f.class, ome.a);
        y54Var.a(t7f.class, kme.a);
        y54Var.a(y7f.class, tme.a);
        y54Var.a(t2f.class, the.a);
        y54Var.a(n2f.class, nhe.a);
        y54Var.a(h5f.class, nke.a);
        y54Var.a(oef.class, gve.a);
        y54Var.a(k2f.class, hhe.a);
        y54Var.a(f2f.class, bhe.a);
        y54Var.a(n9f.class, ipe.a);
        y54Var.a(ygf.class, aje.a);
        y54Var.a(p4f.class, nje.a);
        y54Var.a(y3f.class, uie.a);
        y54Var.a(s9f.class, npe.a);
        y54Var.a(def.class, sue.a);
        y54Var.a(hef.class, yue.a);
        y54Var.a(rdf.class, mue.a);
        y54Var.a(t8f.class, coe.a);
        y54Var.a(wgf.class, cce.a);
        y54Var.a(y8f.class, ioe.a);
        y54Var.a(x9f.class, tpe.a);
        y54Var.a(gbf.class, xqe.a);
        y54Var.a(xaf.class, rqe.a);
        y54Var.a(maf.class, kqe.a);
        y54Var.a(xbf.class, vre.a);
        y54Var.a(acf.class, bse.a);
        y54Var.a(hcf.class, nse.a);
        y54Var.a(dcf.class, hse.a);
        y54Var.a(p8f.class, xne.a);
        y54Var.a(kcf.class, sse.a);
        y54Var.a(ncf.class, wse.a);
        y54Var.a(qcf.class, ate.a);
        y54Var.a(vcf.class, gte.a);
        y54Var.a(ndf.class, eue.a);
        y54Var.a(kdf.class, jue.a);
        y54Var.a(ubf.class, bre.a);
        y54Var.a(i6f.class, rle.a);
        y54Var.a(nbf.class, jre.a);
        y54Var.a(jbf.class, fre.a);
        y54Var.a(rbf.class, ore.a);
        y54Var.a(jef.class, cve.a);
        y54Var.a(jff.class, wxe.a);
        y54Var.a(rze.class, tde.a);
        y54Var.a(jze.class, ede.a);
        y54Var.a(fze.class, xce.a);
        y54Var.a(nze.class, kde.a);
        y54Var.a(yze.class, eee.a);
        y54Var.a(wze.class, yde.a);
        y54Var.a(c0f.class, kee.a);
        y54Var.a(f0f.class, pee.a);
        y54Var.a(z0f.class, wfe.a);
        y54Var.a(h1f.class, bge.a);
        y54Var.a(k1f.class, fge.a);
        y54Var.a(x5e.class, hbe.a);
        y54Var.a(d6e.class, sbe.a);
        y54Var.a(tn2.class, mbe.a);
        y54Var.a(r5f.class, fle.a);
        y54Var.a(z2f.class, aie.a);
        y54Var.a(xzd.class, n6e.a);
        y54Var.a(v9.class, u6e.a);
        y54Var.a(p3f.class, kie.a);
        y54Var.a(h0e.class, m7e.a);
        y54Var.a(ex5.class, s7e.a);
        y54Var.a(j2e.class, t8e.a);
        y54Var.a(b2e.class, z8e.a);
        y54Var.a(s0e.class, y7e.a);
        y54Var.a(n0e.class, f8e.a);
        y54Var.a(k3e.class, e9e.a);
        y54Var.a(y2e.class, i9e.a);
        y54Var.a(x3e.class, n9e.a);
        y54Var.a(r3e.class, r9e.a);
        y54Var.a(s5e.class, abe.a);
        y54Var.a(m5e.class, ebe.a);
        y54Var.a(h4e.class, w9e.a);
        y54Var.a(d4e.class, bae.a);
        y54Var.a(s4e.class, gae.a);
        y54Var.a(o4e.class, kae.a);
        y54Var.a(bgf.class, fwe.a);
        y54Var.a(lff.class, fie.a);
        y54Var.a(uff.class, pne.a);
        y54Var.a(sff.class, kne.a);
        y54Var.a(nff.class, ije.a);
        y54Var.a(yff.class, yve.a);
        y54Var.a(xff.class, vve.a);
        y54Var.a(fgf.class, lwe.a);
        y54Var.a(qff.class, tke.a);
        y54Var.a(ngf.class, gye.a);
        y54Var.a(kgf.class, lye.a);
        y54Var.a(hgf.class, dye.a);
        y54Var.a(lod.class, pwe.a);
        y54Var.a(l5f.class, zke.a);
        y54Var.a(n6f.class, vle.a);
        y54Var.a(zye.class, ice.a);
        y54Var.a(t4f.class, gke.a);
        y54Var.a(e6f.class, kle.a);
        y54Var.a(t3f.class, pie.a);
        y54Var.a(l8f.class, ene.a);
        y54Var.a(f8f.class, zme.a);
        y54Var.a(ozd.class, j6e.a);
        y54Var.a(cff.class, jxe.a);
        y54Var.a(hff.class, sxe.a);
        y54Var.a(eff.class, oxe.a);
        y54Var.a(uye.class, vbe.a);
        y54Var.a(z1f.class, uge.a);
        y54Var.a(v1f.class, qge.a);
        y54Var.a(p1f.class, mge.a);
        y54Var.a(b9f.class, ooe.a);
        y54Var.a(j9f.class, epe.a);
        y54Var.a(f9f.class, uoe.a);
        y54Var.a(w1e.class, k8e.a);
        y54Var.a(q1e.class, o8e.a);
        y54Var.a(ycf.class, lte.a);
        y54Var.a(jdf.class, aue.a);
        y54Var.a(cdf.class, qte.a);
        y54Var.a(gdf.class, vte.a);
        y54Var.a(f5e.class, pae.a);
        y54Var.a(z4e.class, tae.a);
        y54Var.a(tef.class, ywe.a);
        y54Var.a(qef.class, twe.a);
    }

    @Override // iqc
    public fqc e(Class cls, m43 m43Var) {
        switch (this.a) {
            case 21:
                m43Var.getClass();
                break;
            default:
                m43Var.getClass();
                break;
        }
        return h(cls);
    }

    @Override // pd2
    public final boolean f() {
        return true;
    }

    public fqc h(Class cls) {
        switch (this.a) {
            case 21:
                return new og6();
            default:
                return f0f.a(cls);
        }
    }

    @Override // iqc
    public final fqc i(ik2 ik2Var, m43 m43Var) {
        switch (this.a) {
            case 21:
                return kwb.a(this, ik2Var, m43Var);
            default:
                m43Var.getClass();
                Class a = ik2Var.a();
                a.getClass();
                return e(a, m43Var);
        }
    }

    @Override // pd2
    public final boolean j2(int i) {
        return false;
    }

    @Override // pd2
    public final boolean k0(vd2 vd2Var, boolean z) {
        return false;
    }

    @Override // pd2
    public final boolean k2(vd2 vd2Var, pa7 pa7Var) {
        return false;
    }

    @Override // pd2
    public final boolean l1() {
        return false;
    }

    @Override // pd2
    public final /* synthetic */ boolean m1(pa7 pa7Var) {
        return nq1.a(pa7Var);
    }

    @Override // pd2
    public final qub m2() {
        return null;
    }

    @Override // pd2
    public final boolean n1(vd2 vd2Var, int i) {
        return false;
    }

    @Override // pd2
    public final boolean o0(vd2 vd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // im0
    public final int p0() {
        return 0;
    }

    @Override // im0
    public final float q1() {
        return 0.0f;
    }

    @Override // x40
    public final void r(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            x40.o.r(shortBuffer, i, shortBuffer2, i2, i3);
            return;
        }
        if (i > i2) {
            x40.m.r(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            jh6.j("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override // im0
    public final int r1() {
        return 0;
    }

    @Override // pd2
    public final boolean s0(vd2 vd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // pd2
    public final String t(long j) {
        return null;
    }

    @Override // q40
    public final void v0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        shortBuffer2.put(shortBuffer);
    }

    @Override // pd2
    public final boolean w0(vd2 vd2Var) {
        return false;
    }

    @Override // pd2
    public final void w1(vd2 vd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(vd2Var.getContext(), str);
    }

    @Override // pd2
    public final boolean y0(long j) {
        return false;
    }

    @Override // pd2
    public final boolean y1() {
        return false;
    }

    @Override // pd2
    public final void B1() {
    }

    @Override // pd2
    public final void S0() {
    }

    @Override // jg6
    public final void c() {
    }

    @Override // pd2
    public final void e2() {
    }

    @Override // pd2
    public final void g() {
    }

    @Override // pd2
    public final void l2() {
    }

    @Override // pd2
    public final void q() {
    }

    @Override // pd2
    public final void r0() {
    }

    @Override // pd2
    public final void D0(vd2 vd2Var) {
    }

    @Override // pd2
    public final void F(vd2 vd2Var) {
    }

    @Override // pd2
    public final void H1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void J1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void K0(vd2 vd2Var) {
    }

    @Override // pd2
    public final void O(vd2 vd2Var) {
    }

    @Override // pd2
    public final void O0(vd2 vd2Var) {
    }

    @Override // pd2
    public final void O1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void Q(vd2 vd2Var) {
    }

    @Override // pd2
    public final void S(pa7 pa7Var) {
    }

    @Override // pd2
    public final void W0(vd2 vd2Var) {
    }

    @Override // pd2
    public final void X(int i) {
    }

    @Override // pd2
    public final void a1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void c1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void d0(pa7 pa7Var) {
    }

    @Override // pd2
    public final void f2(vd2 vd2Var) {
    }

    @Override // pd2
    public final void g0(String str) {
    }

    @Override // pd2
    public final void j0(vd2 vd2Var) {
    }

    @Override // pd2
    public final void j1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void k(vd2 vd2Var) {
    }

    @Override // pd2
    public final void n2(vd2 vd2Var) {
    }

    @Override // pd2
    public final void p1(ma7 ma7Var) {
    }

    @Override // pd2
    public final void x1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void z(vd2 vd2Var) {
    }

    @Override // pd2
    public final void A1(vd2 vd2Var, qr0 qr0Var) {
    }

    @Override // pd2
    public final void B0(vd2 vd2Var, boolean z) {
    }

    @Override // pd2
    public final void J0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // pd2
    public final void L1(String str, String str2) {
    }

    @Override // pd2
    public final void N1(vd2 vd2Var, lb8 lb8Var) {
    }

    @Override // pd2
    public final void T(vd2 vd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // pd2
    public final void V1(vd2 vd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // pd2
    public final void h0(vd2 vd2Var, int i) {
    }

    @Override // pd2
    public final void l0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // pd2
    public final void o1(vd2 vd2Var, boolean z) {
    }

    @Override // pd2
    public final void t1(vd2 vd2Var, int i) {
    }

    @Override // pd2
    public final void u0(vd2 vd2Var, long j) {
    }

    @Override // pd2
    public final void E(vd2 vd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // pd2
    public final void G1(vd2 vd2Var, TLObject tLObject, boolean z) {
    }

    @Override // pd2
    public final void L(vd2 vd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // pd2
    public final void M0(vd2 vd2Var, float f2, float f3) {
    }

    @Override // pd2
    public final void b2(vd2 vd2Var, float f2, float f3) {
    }

    @Override // pd2
    public final void i1(vd2 vd2Var, float f2, float f3) {
    }

    @Override // pd2
    public final void i2(vd2 vd2Var, boolean z, boolean z2) {
    }

    @Override // pd2
    public final void n0(vd2 vd2Var, int i, int i2) {
    }

    @Override // pd2
    public final void u(vd2 vd2Var, float f2, float f3) {
    }

    @Override // pd2
    public final void u1(vd2 vd2Var, boolean z, boolean z2) {
    }

    @Override // q40
    public final int z1(int i, int i2, int i3) {
        return i;
    }

    @Override // pd2
    public final void V(vd2 vd2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // pd2
    public final void m(vd2 vd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // pd2
    public final void q0(vd2 vd2Var, float f2, float f3, boolean z) {
    }

    @Override // pd2
    public final void y(vd2 vd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // pd2
    public final void G(vd2 vd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // pd2
    public final void X0(vd2 vd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // pd2
    public final void e1(vd2 vd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // pd2
    public final void U1(vd2 vd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // pd2
    public final void v1(pa7 pa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
