// default package

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.RectF;
import android.text.style.CharacterStyle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.components.ComponentRegistrar;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class ojh implements fe9, bc8, q9f, u61, br2, p5a, um0, ac2, ct5, oz8, shb {
    public final /* synthetic */ byte a;
    public static final ojh b = new ojh(1);
    public static final ojh c = new ojh(2);
    public static final ojh d = new ojh(3);
    public static final /* synthetic */ ojh e = new ojh(4);
    public static final /* synthetic */ ojh f = new ojh(5);
    public static final ojh h = new ojh(6);
    public static final ojh n = new ojh(7);
    public static final ojh r = new ojh(8);
    public static final ojh s = new ojh(9);
    public static final ojh w = new ojh(10);
    public static final ojh x = new ojh(11);
    public static final ojh y = new ojh(12);
    public static final /* synthetic */ ojh H = new ojh(13);

    public /* synthetic */ ojh(byte b2) {
        this.a = b2;
    }

    @Override // ac2
    public final boolean B0(long j) {
        return false;
    }

    @Override // shb
    public final int C(qq4 qq4Var) {
        return 1;
    }

    @Override // um0
    public final int C0() {
        switch (this.a) {
            case 19:
                return 0;
            default:
                return 352321535;
        }
    }

    @Override // um0
    public final float D0() {
        byte b2 = this.a;
        return -1.0f;
    }

    @Override // ac2
    public final boolean F1(pn pnVar) {
        return false;
    }

    @Override // ac2
    public final boolean H() {
        return false;
    }

    @Override // um0
    public final float H0() {
        byte b2 = this.a;
        return -1.0f;
    }

    @Override // ac2
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        return false;
    }

    @Override // ac2
    public final boolean K() {
        return false;
    }

    @Override // ac2
    public final mj8 L1() {
        return null;
    }

    @Override // ac2
    public final int M() {
        return 0;
    }

    @Override // ac2
    public final boolean N1(long j) {
        return false;
    }

    @Override // ac2
    public final int O(hc2 hc2Var) {
        return 0;
    }

    @Override // ac2
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        return false;
    }

    @Override // ac2
    public final fv1 R() {
        return null;
    }

    @Override // ac2
    public final boolean R1(z77 z77Var) {
        return true;
    }

    @Override // ac2
    public final String S0(hc2 hc2Var) {
        return null;
    }

    @Override // ac2
    public final boolean U(hc2 hc2Var, toc tocVar) {
        return false;
    }

    @Override // ac2
    public final boolean U1(hc2 hc2Var) {
        return false;
    }

    @Override // ac2
    public final boolean X() {
        return false;
    }

    @Override // ac2
    public final CharacterStyle Y(hc2 hc2Var) {
        return null;
    }

    @Override // br2
    public final List a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (mq2 mq2Var : componentRegistrar.getComponents()) {
            String str = mq2Var.a;
            if (str != null) {
                y72 y72Var = new y72((Object) str, (Object) mq2Var, (byte) 9);
                Set set = mq2Var.b;
                Set set2 = mq2Var.c;
                byte b2 = mq2Var.d;
                boolean z = mq2Var.e;
                mq2Var = new mq2(str, set, set2, b2, z ? 1 : 0, y72Var, mq2Var.g);
            }
            arrayList.add(mq2Var);
        }
        return arrayList;
    }

    @Override // um0
    public final int a0() {
        switch (this.a) {
            case 19:
                return 0;
            default:
                return 872415231;
        }
    }

    @Override // fe9
    public final void accept(Object obj, Object obj2) {
        ii6 ii6Var = psg.H;
        ((pkg) ((qui) obj).k()).Z();
        ((TaskCompletionSource) obj2).setResult(null);
    }

    @Override // q9f
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // u61
    public final byte[] b(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // ac2
    public final boolean b0() {
        return false;
    }

    @Override // ac2
    public final boolean c() {
        return false;
    }

    @Override // um0
    public final float c1() {
        byte b2 = this.a;
        return 0.0f;
    }

    @Override // ct5
    public final bt5 d(oj3 oj3Var) {
        return new dt5(oj3Var);
    }

    @Override // ac2
    public final boolean d2(int i) {
        return false;
    }

    @Override // bc8
    public final Object e(qi9 qi9Var) {
        return Integer.valueOf(((yfh) qi9Var).b);
    }

    public final void f(v44 v44Var) {
        v44Var.a(x6i.class, olh.a);
        v44Var.a(lei.class, rwh.a);
        v44Var.a(a7i.class, tlh.a);
        v44Var.a(o7i.class, dmh.a);
        v44Var.a(f7i.class, zlh.a);
        v44Var.a(k7i.class, imh.a);
        v44Var.a(h2i.class, jhh.a);
        v44Var.a(b2i.class, dhh.a);
        v44Var.a(u4i.class, ckh.a);
        v44Var.a(aei.class, uuh.a);
        v44Var.a(y1i.class, xgh.a);
        v44Var.a(s1i.class, rgh.a);
        v44Var.a(a9i.class, woh.a);
        v44Var.a(kgi.class, qih.a);
        v44Var.a(c4i.class, djh.a);
        v44Var.a(l3i.class, kih.a);
        v44Var.a(f9i.class, bph.a);
        v44Var.a(pdi.class, guh.a);
        v44Var.a(tdi.class, muh.a);
        v44Var.a(ddi.class, auh.a);
        v44Var.a(f8i.class, rnh.a);
        v44Var.a(igi.class, sbh.a);
        v44Var.a(l8i.class, wnh.a);
        v44Var.a(k9i.class, hph.a);
        v44Var.a(sai.class, lqh.a);
        v44Var.a(kai.class, fqh.a);
        v44Var.a(z9i.class, yph.a);
        v44Var.a(kbi.class, jrh.a);
        v44Var.a(nbi.class, prh.a);
        v44Var.a(ubi.class, bsh.a);
        v44Var.a(qbi.class, vrh.a);
        v44Var.a(b8i.class, mnh.a);
        v44Var.a(xbi.class, gsh.a);
        v44Var.a(aci.class, ksh.a);
        v44Var.a(dci.class, osh.a);
        v44Var.a(hci.class, ush.a);
        v44Var.a(zci.class, sth.a);
        v44Var.a(wci.class, xth.a);
        v44Var.a(gbi.class, pqh.a);
        v44Var.a(v5i.class, glh.a);
        v44Var.a(zai.class, xqh.a);
        v44Var.a(vai.class, tqh.a);
        v44Var.a(dbi.class, crh.a);
        v44Var.a(vdi.class, quh.a);
        v44Var.a(vei.class, kxh.a);
        v44Var.a(ezh.class, jdh.a);
        v44Var.a(wyh.class, uch.a);
        v44Var.a(syh.class, nch.a);
        v44Var.a(azh.class, adh.a);
        v44Var.a(lzh.class, udh.a);
        v44Var.a(jzh.class, odh.a);
        v44Var.a(pzh.class, aeh.a);
        v44Var.a(szh.class, feh.a);
        v44Var.a(m0i.class, mfh.a);
        v44Var.a(u0i.class, rfh.a);
        v44Var.a(x0i.class, vfh.a);
        v44Var.a(n5h.class, xah.a);
        v44Var.a(u5h.class, ibh.a);
        v44Var.a(q5h.class, cbh.a);
        v44Var.a(e5i.class, ukh.a);
        v44Var.a(n2i.class, qhh.a);
        v44Var.a(qzg.class, e6h.a);
        v44Var.a(lzg.class, l6h.a);
        v44Var.a(d3i.class, aih.a);
        v44Var.a(zzg.class, c7h.a);
        v44Var.a(w9.class, i7h.a);
        v44Var.a(z1h.class, j8h.a);
        v44Var.a(r1h.class, p8h.a);
        v44Var.a(j0h.class, o7h.a);
        v44Var.a(f0h.class, v7h.a);
        v44Var.a(a3h.class, u8h.a);
        v44Var.a(o2h.class, y8h.a);
        v44Var.a(n3h.class, d9h.a);
        v44Var.a(h3h.class, h9h.a);
        v44Var.a(i5h.class, qah.a);
        v44Var.a(c5h.class, uah.a);
        v44Var.a(x3h.class, m9h.a);
        v44Var.a(t3h.class, r9h.a);
        v44Var.a(i4h.class, w9h.a);
        v44Var.a(e4h.class, aah.a);
        v44Var.a(ofi.class, tvh.a);
        v44Var.a(xei.class, vhh.a);
        v44Var.a(gfi.class, enh.a);
        v44Var.a(efi.class, zmh.a);
        v44Var.a(zei.class, yih.a);
        v44Var.a(lfi.class, mvh.a);
        v44Var.a(jfi.class, jvh.a);
        v44Var.a(sfi.class, zvh.a);
        v44Var.a(cfi.class, ikh.a);
        v44Var.a(agi.class, txh.a);
        v44Var.a(xfi.class, yxh.a);
        v44Var.a(ufi.class, qxh.a);
        v44Var.a(bei.class, dwh.a);
        v44Var.a(y4i.class, okh.a);
        v44Var.a(z5i.class, klh.a);
        v44Var.a(myh.class, ybh.a);
        v44Var.a(g4i.class, vjh.a);
        v44Var.a(r5i.class, zkh.a);
        v44Var.a(h3i.class, fih.a);
        v44Var.a(x7i.class, tmh.a);
        v44Var.a(s7i.class, omh.a);
        v44Var.a(fzg.class, a6h.a);
        v44Var.a(oei.class, xwh.a);
        v44Var.a(tei.class, gxh.a);
        v44Var.a(qei.class, cxh.a);
        v44Var.a(hyh.class, lbh.a);
        v44Var.a(m1i.class, kgh.a);
        v44Var.a(i1i.class, ggh.a);
        v44Var.a(c1i.class, cgh.a);
        v44Var.a(o8i.class, coh.a);
        v44Var.a(fca.class, soh.a);
        v44Var.a(s8i.class, ioh.a);
        v44Var.a(n1h.class, a8h.a);
        v44Var.a(h1h.class, e8h.a);
        v44Var.a(kci.class, zsh.a);
        v44Var.a(vci.class, oth.a);
        v44Var.a(oci.class, eth.a);
        v44Var.a(sci.class, jth.a);
        v44Var.a(v4h.class, fah.a);
        v44Var.a(p4h.class, jah.a);
        v44Var.a(gei.class, mwh.a);
        v44Var.a(dei.class, hwh.a);
    }

    @Override // um0
    public final int f1() {
        byte b2 = this.a;
        return 0;
    }

    public Signature[] g(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // ac2
    public final boolean g1(hc2 hc2Var, p1d p1dVar, boolean z) {
        return false;
    }

    @Override // ac2
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        return false;
    }

    @Override // ac2
    public final boolean h1() {
        return false;
    }

    @Override // ac2, tl1
    public final boolean i() {
        return true;
    }

    @Override // ac2
    public final /* synthetic */ boolean i1(z77 z77Var) {
        return vp1.a(z77Var);
    }

    @Override // um0
    public final int j() {
        switch (this.a) {
            case 19:
                return 0;
            default:
                return 1711276032;
        }
    }

    @Override // ac2
    public final boolean j0(hc2 hc2Var, boolean z) {
        return false;
    }

    @Override // ac2
    public final boolean j1(hc2 hc2Var, int i) {
        return false;
    }

    @Override // ac2
    public final bte j2() {
        return null;
    }

    @Override // shb
    public final boolean l(qq4 qq4Var) {
        return false;
    }

    @Override // um0
    public final int o1() {
        byte b2 = this.a;
        return 0;
    }

    @Override // ac2
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        return false;
    }

    @Override // oz8
    public final void r(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // ac2
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        j4h.u(hc2Var.getContext(), str);
    }

    @Override // ac2
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        return false;
    }

    @Override // ac2
    public final String u(long j) {
        return null;
    }

    @Override // shb
    public final uhb v(qq4 qq4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // ac2
    public final boolean w0(hc2 hc2Var) {
        return false;
    }

    @Override // ac2
    public final int x0() {
        return 0;
    }

    @Override // um0
    public final int y0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // ac2
    public final boolean y1() {
        return false;
    }

    @Override // oz8
    public final void z() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // ac2
    public final void E1() {
    }

    @Override // ac2
    public final void W0() {
    }

    @Override // ac2
    public final void Z1() {
    }

    @Override // ac2
    public final void i2() {
    }

    @Override // ac2
    public final void m() {
    }

    @Override // ac2
    public final void s() {
    }

    @Override // ac2
    public final void s0() {
    }

    @Override // ac2
    public final void A(hc2 hc2Var) {
    }

    @Override // ac2
    public final void D(hc2 hc2Var) {
    }

    @Override // ac2
    public final void F0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void J1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void K1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void N(hc2 hc2Var) {
    }

    @Override // ac2
    public final void N0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void P(hc2 hc2Var) {
    }

    @Override // ac2
    public final void P1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void S(z77 z77Var) {
    }

    @Override // ac2
    public final void U0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void W(int i) {
    }

    @Override // ac2
    public final void X0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void Y0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void Z0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void a2(hc2 hc2Var) {
    }

    @Override // ac2
    public final void d0(z77 z77Var) {
    }

    @Override // ac2
    public final void e0(String str) {
    }

    @Override // ac2
    public final void e1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void i0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void k2(hc2 hc2Var) {
    }

    @Override // ac2
    public final void n1(w77 w77Var) {
    }

    @Override // ac2
    public final void q(hc2 hc2Var) {
    }

    @Override // ac2
    public final void w1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
    }

    @Override // ac2
    public final void E0(hc2 hc2Var, boolean z) {
    }

    @Override // ac2
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ac2
    public final void M1(String str, String str2) {
    }

    @Override // ac2
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // ac2
    public final void f0(hc2 hc2Var, int i) {
    }

    @Override // ac2
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ac2
    public final void m1(hc2 hc2Var, boolean z) {
    }

    @Override // ac2
    public final void q1(hc2 hc2Var, int i) {
    }

    @Override // ac2
    public final void t(hc2 hc2Var, gfc gfcVar) {
    }

    @Override // ac2
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
    }

    @Override // ac2
    public final void v0(hc2 hc2Var, long j) {
    }

    @Override // ac2
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // ac2
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    @Override // ac2
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // ac2
    public final void P0(hc2 hc2Var, float f2, float f3) {
    }

    @Override // ac2
    public final void X1(hc2 hc2Var, float f2, float f3) {
    }

    @Override // ac2
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override // ac2
    public final void d1(hc2 hc2Var, float f2, float f3) {
    }

    @Override // ac2
    public final void m0(hc2 hc2Var, int i, int i2) {
    }

    @Override // ac2
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override // ac2
    public final void w(hc2 hc2Var, float f2, float f3) {
    }

    @Override // ac2
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    @Override // ac2
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f2, float f3) {
    }

    @Override // ac2
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    @Override // ac2
    public final void r0(hc2 hc2Var, float f2, float f3, boolean z) {
    }

    @Override // ac2
    public final void G(hc2 hc2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // ac2
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // ac2
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f2, float f3) {
    }

    @Override // ac2
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f2, float f3, boolean z) {
    }

    @Override // ac2
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
