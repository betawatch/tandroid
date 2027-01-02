// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.Looper;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
import com.google.android.gms.tasks.OnFailureListener;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class cri implements eq2, dma, OnFailureListener, r9f, y37, dk0, rm0, v05, kcb, fs3, n63, zfa, xff, gb2, nqf {
    public static cri I;
    public static cri b;
    public final /* synthetic */ byte a;
    public static final cri c = new cri(1);
    public static final cri d = new cri(2);
    public static final /* synthetic */ cri e = new cri(3);
    public static final /* synthetic */ cri f = new cri(4);
    public static final cri h = new cri(5);
    public static final cri n = new cri(6);
    public static final cri r = new cri(7);
    public static final cri s = new cri(8);
    public static final cri w = new cri(9);
    public static final cri x = new cri(10);
    public static final cri y = new cri(11);
    public static final /* synthetic */ cri H = new cri(12);

    public /* synthetic */ cri(byte b2) {
        this.a = b2;
    }

    @Override // gb2
    public final boolean A0() {
        return false;
    }

    @Override // nqf
    public final /* synthetic */ jqf B(xh2 xh2Var, i13 i13Var) {
        return dja.a(this, xh2Var, i13Var);
    }

    @Override // gb2
    public final boolean B2(long j) {
        return false;
    }

    public boolean C(CharSequence charSequence) {
        return false;
    }

    @Override // gb2
    public final String D(long j) {
        return null;
    }

    @Override // eq2
    public final Object G(ll2 ll2Var) {
        switch (this.a) {
            case 1:
                Object h2 = ll2Var.h(new y19(gm0.class, Executor.class));
                h2.getClass();
                return new d54((Executor) h2);
            default:
                ArrayList arrayList = new ArrayList(ll2Var.K(khg.class));
                c7i.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, wv6.e);
                return new ijh((Context) ll2Var.b(Context.class), (khg) arrayList.get(0));
        }
    }

    @Override // gb2
    public final boolean I0(nb2 nb2Var, boolean z) {
        return false;
    }

    @Override // gb2
    public final boolean I2(n57 n57Var) {
        return true;
    }

    @Override // gb2
    public final boolean K2(nb2 nb2Var) {
        return false;
    }

    @Override // rm0
    public final float M0() {
        return -1.0f;
    }

    @Override // rm0
    public final float N0() {
        return -1.0f;
    }

    @Override // gb2
    public final boolean O1(nb2 nb2Var, t1d t1dVar, boolean z) {
        return false;
    }

    @Override // gb2
    public final boolean P1() {
        return false;
    }

    @Override // gb2
    public final /* synthetic */ boolean Q1(n57 n57Var) {
        return op1.a(n57Var);
    }

    @Override // rm0
    public final float R0() {
        return 0.0f;
    }

    @Override // gb2
    public final boolean R1(nb2 nb2Var, int i) {
        return false;
    }

    @Override // gb2
    public final boolean S0(nb2 nb2Var, oic oicVar) {
        return false;
    }

    @Override // rm0
    public final int T() {
        return 0;
    }

    @Override // gb2
    public final boolean W2(int i) {
        return false;
    }

    @Override // gb2
    public final boolean X2(nb2 nb2Var, n57 n57Var) {
        return false;
    }

    @Override // gb2
    public final boolean Y0(nb2 nb2Var) {
        return false;
    }

    @Override // gb2
    public final int Z0() {
        return 0;
    }

    @Override // gb2
    public final jt1 Z2() {
        return null;
    }

    @Override // rm0
    public final int a1() {
        return 0;
    }

    @Override // r9f
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // gb2
    public final boolean c() {
        return false;
    }

    @Override // gb2
    public final boolean c0() {
        return false;
    }

    @Override // gb2
    public final void c2(nb2 nb2Var, xcd xcdVar, String str, boolean z) {
        i4h.u(nb2Var.getContext(), str);
    }

    @Override // n63
    public final p63 createDataSource() {
        return new sb4(false);
    }

    @Override // fs3
    public final zr3 d(cs3 cs3Var, wo4 wo4Var) {
        if (wo4Var.x == null) {
            return null;
        }
        return new i44(new yr3(6001, new ghf()));
    }

    @Override // gb2
    public final boolean d2(nb2 nb2Var, jlb jlbVar) {
        return false;
    }

    @Override // fs3
    public final es3 e(cs3 cs3Var, wo4 wo4Var) {
        return es3.t;
    }

    @Override // gb2
    public final boolean e0() {
        return false;
    }

    @Override // gb2
    public final boolean f1(long j) {
        return false;
    }

    @Override // gb2
    public final int g0() {
        return 0;
    }

    @Override // kcb
    public final boolean i(wo4 wo4Var) {
        String str = wo4Var.t;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // gb2
    public final int i0(nb2 nb2Var) {
        return 0;
    }

    @Override // gb2
    public final boolean i2() {
        return false;
    }

    @Override // zfa
    public final a89 j() {
        return null;
    }

    @Override // zfa
    public final jlb k() {
        return null;
    }

    @Override // gb2
    public final tu1 k0() {
        return null;
    }

    @Override // gb2
    public final boolean l() {
        return true;
    }

    @Override // rm0
    public final int l0() {
        return 0;
    }

    @Override // rm0
    public final int m() {
        return 0;
    }

    @Override // zfa
    public final boolean n(qnb qnbVar, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // y37
    public final boolean o1(f37 f37Var) {
        return false;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        k5 k5Var = nh7.e;
        if (Log.isLoggable(k5Var.a, 6)) {
            String str = k5Var.b;
            Log.e("MobileVisionBase", str != null ? str.concat("Error preloading model resource") : "Error preloading model resource", exc);
        }
    }

    @Override // gb2
    public final boolean p0(nb2 nb2Var, boc bocVar) {
        return false;
    }

    @Override // zfa
    public final boolean q0() {
        return false;
    }

    @Override // gb2
    public final boolean q2(pn pnVar) {
        return false;
    }

    @Override // kcb
    public final mcb r(wo4 wo4Var) {
        String str = wo4Var.t;
        List list = wo4Var.w;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new iq2(list);
                case "application/pgs":
                    return new f8a((byte) 15);
                case "application/x-mp4-vtt":
                    return new kg4((byte) 20);
                case "text/vtt":
                    return new u38((byte) 29);
                case "application/x-quicktime-tx3g":
                    return new nef(list);
                case "text/x-ssa":
                    return new hoa(list);
                case "application/vobsub":
                    return new ewf(list);
                case "application/x-subrip":
                    return new zbb();
                case "application/ttml+xml":
                    return new pdf();
            }
        }
        ld6.l(b50.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override // rm0
    public final int r0() {
        return 0;
    }

    @Override // nqf
    public final jqf t(Class cls, i13 i13Var) {
        i13Var.getClass();
        return new lt9();
    }

    @Override // gb2
    public final boolean t1(nb2 nb2Var, t1d t1dVar) {
        return false;
    }

    @Override // gb2
    public final boolean t2(nb2 nb2Var, w8d w8dVar) {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return "NoDeclaredBrand";
            default:
                return super.toString();
        }
    }

    @Override // fs3
    public final int u(wo4 wo4Var) {
        return wo4Var.x != null ? 1 : 0;
    }

    @Override // gb2
    public final String u1(nb2 nb2Var) {
        return null;
    }

    @Override // zfa
    public final boolean v() {
        return true;
    }

    @Override // gb2
    public final boolean v0() {
        return false;
    }

    @Override // kcb
    public final int w(wo4 wo4Var) {
        String str = wo4Var.t;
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
        ld6.l(b50.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override // gb2
    public final CharacterStyle w0(nb2 nb2Var) {
        return null;
    }

    @Override // rm0
    public final int w1() {
        return 0;
    }

    public final void y(d34 d34Var) {
        d34Var.a(hzh.class, o9h.a);
        d34Var.a(s9i.class, unh.a);
        d34Var.a(pzh.class, s9h.a);
        d34Var.a(t0i.class, bah.a);
        d34Var.a(e0i.class, x9h.a);
        d34Var.a(m0i.class, iah.a);
        d34Var.a(iuh.class, n4h.a);
        d34Var.a(euh.class, h4h.a);
        d34Var.a(ixh.class, h8h.a);
        d34Var.a(p8i.class, amh.a);
        d34Var.a(yth.class, a4h.a);
        d34Var.a(sth.class, w3h.a);
        d34Var.a(j2i.class, bdh.a);
        d34Var.a(hci.class, a7h.a);
        d34Var.a(uwh.class, s7h.a);
        d34Var.a(ewh.class, u6h.a);
        d34Var.a(p2i.class, gdh.a);
        d34Var.a(d8i.class, llh.a);
        d34Var.a(g8i.class, rlh.a);
        d34Var.a(x7i.class, glh.a);
        d34Var.a(k1i.class, kbh.a);
        d34Var.a(dci.class, xzg.a);
        d34Var.a(q1i.class, qbh.a);
        d34Var.a(y3i.class, yfh.a);
        d34Var.a(m4i.class, pgh.a);
        d34Var.a(j4i.class, jgh.a);
        d34Var.a(d4i.class, cgh.a);
        d34Var.a(h6i.class, qih.a);
        d34Var.a(l6i.class, vih.a);
        d34Var.a(s6i.class, ujh.a);
        d34Var.a(p6i.class, njh.a);
        d34Var.a(e1i.class, dbh.a);
        d34Var.a(x6i.class, akh.a);
        d34Var.a(c7i.class, gkh.a);
        d34Var.a(g7i.class, mkh.a);
        d34Var.a(k7i.class, rkh.a);
        d34Var.a(t7i.class, ykh.a);
        d34Var.a(p7i.class, clh.a);
        d34Var.a(e6i.class, shh.a);
        d34Var.a(oyh.class, e9h.a);
        d34Var.a(x5i.class, cih.a);
        d34Var.a(r5i.class, xhh.a);
        d34Var.a(y5i.class, iih.a);
        d34Var.a(k8i.class, vlh.a);
        d34Var.a(lai.class, qph.a);
        d34Var.a(trh.class, r1h.a);
        d34Var.a(hrh.class, f1h.a);
        d34Var.a(brh.class, z0h.a);
        d34Var.a(nrh.class, j1h.a);
        d34Var.a(csh.class, a2h.a);
        d34Var.a(yrh.class, w1h.a);
        d34Var.a(gsh.class, d2h.a);
        d34Var.a(msh.class, g2h.a);
        d34Var.a(rsh.class, m2h.a);
        d34Var.a(wsh.class, s2h.a);
        d34Var.a(bth.class, z2h.a);
        d34Var.a(trg.class, dzg.a);
        d34Var.a(fsg.class, ozg.a);
        d34Var.a(yrg.class, izg.a);
        d34Var.a(eyh.class, v8h.a);
        d34Var.a(muh.class, u4h.a);
        d34Var.a(mmg.class, osg.a);
        d34Var.a(jmg.class, tsg.a);
        d34Var.a(vvh.class, w5h.a);
        d34Var.a(eng.class, ysg.a);
        d34Var.a(umg.class, dtg.a);
        d34Var.a(mog.class, hvg.a);
        d34Var.a(hog.class, nvg.a);
        d34Var.a(sng.class, htg.a);
        d34Var.a(kng.class, ntg.a);
        d34Var.a(cqg.class, pwg.a);
        d34Var.a(wpg.class, wwg.a);
        d34Var.a(uqg.class, qxg.a);
        d34Var.a(oqg.class, wxg.a);
        d34Var.a(qrg.class, tyg.a);
        d34Var.a(nrg.class, xyg.a);
        d34Var.a(brg.class, zxg.a);
        d34Var.a(yqg.class, fyg.a);
        d34Var.a(jrg.class, lyg.a);
        d34Var.a(erg.class, oyg.a);
        d34Var.a(nbi.class, rmh.a);
        d34Var.a(oai.class, a5h.a);
        d34Var.a(dbi.class, abh.a);
        d34Var.a(zai.class, uah.a);
        d34Var.a(sai.class, g7h.a);
        d34Var.a(jbi.class, lmh.a);
        d34Var.a(gbi.class, gmh.a);
        d34Var.a(pbi.class, wmh.a);
        d34Var.a(wai.class, m8h.a);
        d34Var.a(aci.class, dqh.a);
        d34Var.a(ybi.class, hqh.a);
        d34Var.a(sbi.class, xph.a);
        d34Var.a(t8i.class, enh.a);
        d34Var.a(zxh.class, q8h.a);
        d34Var.a(syh.class, j9h.a);
        d34Var.a(uqh.class, b0h.a);
        d34Var.a(ywh.class, w7h.a);
        d34Var.a(kyh.class, z8h.a);
        d34Var.a(zvh.class, d6h.a);
        d34Var.a(evh.class, i5h.a);
        d34Var.a(lvh.class, m5h.a);
        d34Var.a(bvh.class, f5h.a);
        d34Var.a(rvh.class, s5h.a);
        d34Var.a(a1i.class, pah.a);
        d34Var.a(u0i.class, mah.a);
        d34Var.a(gmg.class, lsg.a);
        d34Var.a(dai.class, ooh.a);
        d34Var.a(s7a.class, zoh.a);
        d34Var.a(gai.class, toh.a);
        d34Var.a(pqh.class, rzg.a);
        d34Var.a(pth.class, p3h.a);
        d34Var.a(kth.class, l3h.a);
        d34Var.a(gth.class, f3h.a);
        d34Var.a(t1i.class, fch.a);
        d34Var.a(f2i.class, sch.a);
        d34Var.a(z1i.class, mch.a);
        d34Var.a(dog.class, uug.a);
        d34Var.a(yng.class, avg.a);
        d34Var.a(v2i.class, mdh.a);
        d34Var.a(vm6.class, efh.a);
        d34Var.a(z2i.class, sdh.a);
        d34Var.a(e3i.class, xdh.a);
        d34Var.a(jpg.class, rvg.a);
        d34Var.a(epg.class, wvg.a);
        d34Var.a(d9i.class, pnh.a);
        d34Var.a(y8i.class, jnh.a);
        d34Var.a(y9i.class, aoh.a);
        d34Var.a(bai.class, koh.a);
        d34Var.a(q4i.class, vgh.a);
        d34Var.a(n5i.class, nhh.a);
        d34Var.a(w4i.class, bhh.a);
        d34Var.a(j5i.class, ihh.a);
        d34Var.a(jqg.class, exg.a);
        d34Var.a(hqg.class, kxg.a);
        d34Var.a(cxh.class, b8h.a);
        d34Var.a(jwh.class, n7h.a);
        d34Var.a(k3i.class, jfh.a);
        d34Var.a(u3i.class, ufh.a);
        d34Var.a(o3i.class, nfh.a);
        d34Var.a(tpg.class, fwg.a);
        d34Var.a(npg.class, jwg.a);
    }

    @Override // gb2
    public final sg8 z2() {
        return null;
    }

    @Override // zfa
    public final void Q() {
    }

    @Override // gb2
    public final void T2() {
    }

    @Override // gb2
    public final void U0() {
    }

    @Override // gb2
    public final void Y2() {
    }

    @Override // fs3
    public final void a() {
    }

    @Override // v05
    public final void f() {
    }

    @Override // xff
    public final void o() {
    }

    @Override // zfa
    public final void o0() {
    }

    @Override // gb2
    public final void p() {
    }

    @Override // gb2
    public final void p2() {
    }

    @Override // fs3
    public final void release() {
    }

    @Override // gb2
    public final void y1() {
    }

    @Override // gb2
    public final void z() {
    }

    @Override // gb2
    public final void A1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void C0(n57 n57Var) {
    }

    @Override // gb2
    public final void C1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void D2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void E0(String str) {
    }

    @Override // gb2
    public final void H0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void M1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void P(nb2 nb2Var) {
    }

    @Override // gb2
    public final void U2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void V(nb2 nb2Var) {
    }

    @Override // gb2
    public final void V1(k57 k57Var) {
    }

    @Override // gb2
    public final void a3(nb2 nb2Var) {
    }

    @Override // dk0
    public final long g(long j) {
        return j;
    }

    @Override // gb2
    public final void g2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void h0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void j0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void j1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void n0(n57 n57Var) {
    }

    @Override // gb2
    public final void r1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void s(nb2 nb2Var) {
    }

    @Override // gb2
    public final void u0(int i) {
    }

    @Override // gb2
    public final void v1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void w2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void x2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void z1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void A(nb2 nb2Var, zdc zdcVar) {
    }

    @Override // gb2
    public final void A2(String str, String str2) {
    }

    @Override // gb2
    public final void E2(nb2 nb2Var, v7c v7cVar) {
    }

    @Override // gb2
    public final void F0(nb2 nb2Var, int i) {
    }

    @Override // gb2
    public final void K0(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // gb2
    public final void U1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void W0(nb2 nb2Var, hu7 hu7Var) {
    }

    @Override // gb2
    public final void X0(nb2 nb2Var, long j) {
    }

    @Override // gb2
    public final void a2(nb2 nb2Var, int i) {
    }

    @Override // y37
    public final void b(f37 f37Var, boolean z) {
    }

    @Override // fs3
    public final void h(Looper looper, yi8 yi8Var) {
    }

    @Override // gb2
    public final void h1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void j2(nb2 nb2Var, tr0 tr0Var) {
    }

    @Override // gb2
    public final void p1(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // v05
    public final void x(x05 x05Var, long j) {
    }

    @Override // gb2
    public final void I(nb2 nb2Var, dsb dsbVar, RectF rectF) {
    }

    @Override // gb2
    public final void K1(nb2 nb2Var, float f2, float f3) {
    }

    @Override // gb2
    public final void L(nb2 nb2Var, float f2, float f3) {
    }

    @Override // gb2
    public final void L0(nb2 nb2Var, int i, int i2) {
    }

    @Override // gb2
    public final void Q2(nb2 nb2Var, float f2, float f3) {
    }

    @Override // gb2
    public final void V2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // gb2
    public final void b2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // gb2
    public final void d0(nb2 nb2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // gb2
    public final void s1(nb2 nb2Var, float f2, float f3) {
    }

    @Override // gb2
    public final void v2(nb2 nb2Var, TLObject tLObject, boolean z) {
    }

    @Override // gb2
    public final void F2(nb2 nb2Var, w8d w8dVar, float f2, float f3) {
    }

    @Override // gb2
    public final void O2(nb2 nb2Var, w8d w8dVar, dsb dsbVar, String str) {
    }

    @Override // gb2
    public final void T0(nb2 nb2Var, float f2, float f3, boolean z) {
    }

    @Override // gb2
    public final void q1(nb2 nb2Var, boc bocVar, fec fecVar, int i) {
    }

    @Override // gb2
    public final void F1(nb2 nb2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // gb2
    public final void Z(nb2 nb2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // gb2
    public final void q(nb2 nb2Var, aqc aqcVar, boolean z, float f2, float f3) {
    }

    @Override // gb2
    public final void B0(nb2 nb2Var, jlb jlbVar, int i, float f2, float f3, boolean z) {
    }

    @Override // gb2
    public final void e2(n57 n57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
