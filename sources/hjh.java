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
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class hjh implements ma9, j98, r9f, o61, fq2, c1a, rm0, gb2, er5, gw8, kcb {
    public final /* synthetic */ byte a;
    public static final hjh b = new hjh(1);
    public static final hjh c = new hjh(2);
    public static final hjh d = new hjh(3);
    public static final /* synthetic */ hjh e = new hjh(4);
    public static final /* synthetic */ hjh f = new hjh(5);
    public static final hjh h = new hjh(6);
    public static final hjh n = new hjh(7);
    public static final hjh r = new hjh(8);
    public static final hjh s = new hjh(9);
    public static final hjh w = new hjh(10);
    public static final hjh x = new hjh(11);
    public static final hjh y = new hjh(12);
    public static final /* synthetic */ hjh H = new hjh(13);

    public /* synthetic */ hjh(byte b2) {
        this.a = b2;
    }

    @Override // gb2
    public final boolean A0() {
        return false;
    }

    @Override // gb2
    public final boolean B2(long j) {
        return false;
    }

    @Override // gb2
    public final String D(long j) {
        return null;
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
        byte b2 = this.a;
        return -1.0f;
    }

    @Override // rm0
    public final float N0() {
        byte b2 = this.a;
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
        byte b2 = this.a;
        return 0.0f;
    }

    @Override // gb2
    public final boolean R1(nb2 nb2Var, int i) {
        return false;
    }

    @Override // gw8
    public final void S() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // gb2
    public final boolean S0(nb2 nb2Var, oic oicVar) {
        return false;
    }

    @Override // rm0
    public final int T() {
        switch (this.a) {
            case 19:
                return 0;
            default:
                return 872415231;
        }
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

    @Override // fq2
    public final List a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (qp2 qp2Var : componentRegistrar.getComponents()) {
            String str = qp2Var.a;
            if (str != null) {
                i72 i72Var = new i72((Object) str, (Object) qp2Var, (byte) 9);
                Set set = qp2Var.b;
                Set set2 = qp2Var.c;
                byte b2 = qp2Var.d;
                boolean z = qp2Var.e;
                qp2Var = new qp2(str, set, set2, b2, z ? 1 : 0, i72Var, qp2Var.g);
            }
            arrayList.add(qp2Var);
        }
        return arrayList;
    }

    @Override // rm0
    public final int a1() {
        byte b2 = this.a;
        return 0;
    }

    @Override // ma9
    public final void accept(Object obj, Object obj2) {
        dg6 dg6Var = isg.H;
        ((jkg) ((jui) obj).k()).Z();
        ((TaskCompletionSource) obj2).setResult(null);
    }

    @Override // r9f
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // o61
    public final byte[] b(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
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

    @Override // er5
    public final dr5 d(cu3 cu3Var) {
        return new fr5(cu3Var);
    }

    @Override // gb2
    public final boolean d2(nb2 nb2Var, jlb jlbVar) {
        return false;
    }

    @Override // j98
    public final Object e(ve9 ve9Var) {
        return Integer.valueOf(((rfh) ve9Var).b);
    }

    @Override // gb2
    public final boolean e0() {
        return false;
    }

    public final void f(d34 d34Var) {
        d34Var.a(q6i.class, hlh.a);
        d34Var.a(fei.class, kwh.a);
        d34Var.a(t6i.class, mlh.a);
        d34Var.a(h7i.class, wlh.a);
        d34Var.a(y6i.class, slh.a);
        d34Var.a(d7i.class, bmh.a);
        d34Var.a(a2i.class, chh.a);
        d34Var.a(u1i.class, wgh.a);
        d34Var.a(n4i.class, vjh.a);
        d34Var.a(tdi.class, nuh.a);
        d34Var.a(r1i.class, qgh.a);
        d34Var.a(l1i.class, kgh.a);
        d34Var.a(u8i.class, poh.a);
        d34Var.a(dgi.class, jih.a);
        d34Var.a(v3i.class, wih.a);
        d34Var.a(f3i.class, dih.a);
        d34Var.a(z8i.class, uoh.a);
        d34Var.a(jdi.class, zth.a);
        d34Var.a(ndi.class, fuh.a);
        d34Var.a(xci.class, tth.a);
        d34Var.a(y7i.class, knh.a);
        d34Var.a(bgi.class, lbh.a);
        d34Var.a(e8i.class, qnh.a);
        d34Var.a(e9i.class, aph.a);
        d34Var.a(mai.class, eqh.a);
        d34Var.a(eai.class, yph.a);
        d34Var.a(t9i.class, rph.a);
        d34Var.a(ebi.class, crh.a);
        d34Var.a(hbi.class, irh.a);
        d34Var.a(rab.class, urh.a);
        d34Var.a(kbi.class, orh.a);
        d34Var.a(u7i.class, fnh.a);
        d34Var.a(qbi.class, zrh.a);
        d34Var.a(tbi.class, dsh.a);
        d34Var.a(wbi.class, hsh.a);
        d34Var.a(bci.class, nsh.a);
        d34Var.a(tci.class, lth.a);
        d34Var.a(qci.class, qth.a);
        d34Var.a(abi.class, iqh.a);
        d34Var.a(o5i.class, zkh.a);
        d34Var.a(tai.class, qqh.a);
        d34Var.a(pai.class, mqh.a);
        d34Var.a(xai.class, vqh.a);
        d34Var.a(pdi.class, juh.a);
        d34Var.a(pei.class, dxh.a);
        d34Var.a(xyh.class, cdh.a);
        d34Var.a(pyh.class, nch.a);
        d34Var.a(lyh.class, gch.a);
        d34Var.a(tyh.class, tch.a);
        d34Var.a(ezh.class, ndh.a);
        d34Var.a(czh.class, hdh.a);
        d34Var.a(izh.class, tdh.a);
        d34Var.a(lzh.class, ydh.a);
        d34Var.a(f0i.class, ffh.a);
        d34Var.a(n0i.class, kfh.a);
        d34Var.a(q0i.class, ofh.a);
        d34Var.a(g5h.class, qah.a);
        d34Var.a(n5h.class, bbh.a);
        d34Var.a(j5h.class, vah.a);
        d34Var.a(x4i.class, nkh.a);
        d34Var.a(g2i.class, jhh.a);
        d34Var.a(jzg.class, x5h.a);
        d34Var.a(ezg.class, e6h.a);
        d34Var.a(w2i.class, thh.a);
        d34Var.a(szg.class, v6h.a);
        d34Var.a(w9.class, b7h.a);
        d34Var.a(s1h.class, c8h.a);
        d34Var.a(k1h.class, i8h.a);
        d34Var.a(c0h.class, h7h.a);
        d34Var.a(yzg.class, o7h.a);
        d34Var.a(t2h.class, n8h.a);
        d34Var.a(h2h.class, r8h.a);
        d34Var.a(g3h.class, w8h.a);
        d34Var.a(a3h.class, a9h.a);
        d34Var.a(b5h.class, jah.a);
        d34Var.a(v4h.class, nah.a);
        d34Var.a(q3h.class, f9h.a);
        d34Var.a(m3h.class, k9h.a);
        d34Var.a(b4h.class, p9h.a);
        d34Var.a(x3h.class, t9h.a);
        d34Var.a(hfi.class, mvh.a);
        d34Var.a(rei.class, ohh.a);
        d34Var.a(kjf.class, xmh.a);
        d34Var.a(yei.class, smh.a);
        d34Var.a(tei.class, rih.a);
        d34Var.a(efi.class, fvh.a);
        d34Var.a(cfi.class, cvh.a);
        d34Var.a(lfi.class, svh.a);
        d34Var.a(wei.class, bkh.a);
        d34Var.a(tfi.class, mxh.a);
        d34Var.a(qfi.class, rxh.a);
        d34Var.a(nfi.class, jxh.a);
        d34Var.a(udi.class, wvh.a);
        d34Var.a(r4i.class, hkh.a);
        d34Var.a(s5i.class, dlh.a);
        d34Var.a(fyh.class, rbh.a);
        d34Var.a(z3i.class, ojh.a);
        d34Var.a(k5i.class, skh.a);
        d34Var.a(a3i.class, yhh.a);
        d34Var.a(q7i.class, mmh.a);
        d34Var.a(l7i.class, hmh.a);
        d34Var.a(yyg.class, t5h.a);
        d34Var.a(iei.class, qwh.a);
        d34Var.a(nei.class, zwh.a);
        d34Var.a(kei.class, vwh.a);
        d34Var.a(ayh.class, ebh.a);
        d34Var.a(f1i.class, dgh.a);
        d34Var.a(b1i.class, zfh.a);
        d34Var.a(v0i.class, vfh.a);
        d34Var.a(h8i.class, vnh.a);
        d34Var.a(q8i.class, loh.a);
        d34Var.a(l8i.class, boh.a);
        d34Var.a(g1h.class, t7h.a);
        d34Var.a(a1h.class, x7h.a);
        d34Var.a(eci.class, ssh.a);
        d34Var.a(pci.class, hth.a);
        d34Var.a(ici.class, xsh.a);
        d34Var.a(mci.class, cth.a);
        d34Var.a(o4h.class, y9h.a);
        d34Var.a(i4h.class, cah.a);
        d34Var.a(zdi.class, fwh.a);
        d34Var.a(wdi.class, awh.a);
    }

    @Override // gb2
    public final boolean f1(long j) {
        return false;
    }

    public Signature[] g(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // gb2
    public final int g0() {
        return 0;
    }

    @Override // gw8
    public final void h(int i, Serializable serializable) {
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

    @Override // kcb
    public final boolean i(wo4 wo4Var) {
        return false;
    }

    @Override // gb2
    public final int i0(nb2 nb2Var) {
        return 0;
    }

    @Override // gb2
    public final boolean i2() {
        return false;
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
        byte b2 = this.a;
        return 0;
    }

    @Override // rm0
    public final int m() {
        switch (this.a) {
            case 19:
                return 0;
            default:
                return 1711276032;
        }
    }

    @Override // gb2
    public final boolean p0(nb2 nb2Var, boc bocVar) {
        return false;
    }

    @Override // gb2
    public final boolean q2(pn pnVar) {
        return false;
    }

    @Override // kcb
    public final mcb r(wo4 wo4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // rm0
    public final int r0() {
        switch (this.a) {
            case 19:
                return 0;
            default:
                return 352321535;
        }
    }

    @Override // gb2
    public final boolean t1(nb2 nb2Var, t1d t1dVar) {
        return false;
    }

    @Override // gb2
    public final boolean t2(nb2 nb2Var, w8d w8dVar) {
        return false;
    }

    @Override // gb2
    public final String u1(nb2 nb2Var) {
        return null;
    }

    @Override // gb2
    public final boolean v0() {
        return false;
    }

    @Override // kcb
    public final int w(wo4 wo4Var) {
        return 1;
    }

    @Override // gb2
    public final CharacterStyle w0(nb2 nb2Var) {
        return null;
    }

    @Override // rm0
    public final int w1() {
        byte b2 = this.a;
        return 0;
    }

    @Override // gb2
    public final sg8 z2() {
        return null;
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

    @Override // gb2
    public final void p() {
    }

    @Override // gb2
    public final void p2() {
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

    @Override // gb2
    public final void h1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void j2(nb2 nb2Var, tr0 tr0Var) {
    }

    @Override // gb2
    public final void p1(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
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
