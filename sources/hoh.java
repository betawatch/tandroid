// default package

import android.content.Context;
import android.os.Build;
import android.text.Editable;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.io.Serializable;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hoh implements dv2, z5b, OnFailureListener, p5e, mf7, el0, m42, z50, id9, ya9, lxb, yke {
    public static hoh b;
    public final /* synthetic */ byte a;
    public static final hoh c = new hoh(1);
    public static final hoh d = new hoh(2);
    public static final /* synthetic */ hoh e = new hoh(3);
    public static final /* synthetic */ hoh f = new hoh(4);
    public static final hoh h = new hoh(5);
    public static final hoh n = new hoh(6);
    public static final hoh r = new hoh(7);
    public static final hoh s = new hoh(8);
    public static final hoh w = new hoh(9);
    public static final hoh x = new hoh(10);
    public static final hoh y = new hoh(11);
    public static final /* synthetic */ hoh H = new hoh(12);

    public hoh() {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static vk6 p(up9 up9Var) {
        uv4 listIterator = up9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((x57) listIterator.next()).b == null) {
                return wtg.b(new UnsupportedOperationException());
            }
        }
        return wtg.c(up9Var);
    }

    @Override // m42
    public final void D0(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override // mf7
    public final boolean E0(te7 te7Var) {
        return false;
    }

    @Override // m42
    public final boolean I() {
        byte b2 = this.a;
        return false;
    }

    @Override // m42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override // m42
    public final boolean J0() {
        byte b2 = this.a;
        return false;
    }

    @Override // m42
    public final void N() {
        byte b2 = this.a;
    }

    @Override // lxb
    public final int U0(bx4 bx4Var) {
        return 1;
    }

    @Override // lxb
    public final nxb X(bx4 bx4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // p5e
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    public final void f(ha4 ha4Var) {
        ha4Var.c(kwg.class, r6g.a);
        ha4Var.c(u6h.class, xkg.a);
        ha4Var.c(swg.class, v6g.a);
        ha4Var.c(wxg.class, e7g.a);
        ha4Var.c(hxg.class, a7g.a);
        ha4Var.c(pxg.class, l7g.a);
        ha4Var.c(lrg.class, p1g.a);
        ha4Var.c(hrg.class, j1g.a);
        ha4Var.c(lug.class, k5g.a);
        ha4Var.c(s5h.class, cjg.a);
        ha4Var.c(brg.class, c1g.a);
        ha4Var.c(vqg.class, y0g.a);
        ha4Var.c(lzg.class, dag.a);
        ha4Var.c(j9h.class, d4g.a);
        ha4Var.c(xtg.class, v4g.a);
        ha4Var.c(htg.class, x3g.a);
        ha4Var.c(rzg.class, iag.a);
        ha4Var.c(g5h.class, nig.a);
        ha4Var.c(j5h.class, tig.a);
        ha4Var.c(b5h.class, iig.a);
        ha4Var.c(nyg.class, n8g.a);
        ha4Var.c(f9h.class, axf.a);
        ha4Var.c(tyg.class, t8g.a);
        ha4Var.c(b1h.class, adg.a);
        ha4Var.c(p1h.class, rdg.a);
        ha4Var.c(m1h.class, ldg.a);
        ha4Var.c(g1h.class, edg.a);
        ha4Var.c(l3h.class, sfg.a);
        ha4Var.c(p3h.class, xfg.a);
        ha4Var.c(w3h.class, wgg.a);
        ha4Var.c(t3h.class, pgg.a);
        ha4Var.c(hyg.class, g8g.a);
        ha4Var.c(b4h.class, chg.a);
        ha4Var.c(g4h.class, ihg.a);
        ha4Var.c(k4h.class, ohg.a);
        ha4Var.c(o4h.class, thg.a);
        ha4Var.c(x4h.class, aig.a);
        ha4Var.c(t4h.class, eig.a);
        ha4Var.c(i3h.class, ueg.a);
        ha4Var.c(rvg.class, h6g.a);
        ha4Var.c(b3h.class, efg.a);
        ha4Var.c(v2h.class, zeg.a);
        ha4Var.c(c3h.class, kfg.a);
        ha4Var.c(n5h.class, xig.a);
        ha4Var.c(n7h.class, tmg.a);
        ha4Var.c(wog.class, tyf.a);
        ha4Var.c(kog.class, hyf.a);
        ha4Var.c(eog.class, byf.a);
        ha4Var.c(qog.class, lyf.a);
        ha4Var.c(fpg.class, czf.a);
        ha4Var.c(bpg.class, yyf.a);
        ha4Var.c(jpg.class, fzf.a);
        ha4Var.c(ppg.class, izf.a);
        ha4Var.c(upg.class, ozf.a);
        ha4Var.c(zpg.class, uzf.a);
        ha4Var.c(eqg.class, b0g.a);
        ha4Var.c(uof.class, gwf.a);
        ha4Var.c(gpf.class, qwf.a);
        ha4Var.c(zof.class, lwf.a);
        ha4Var.c(hvg.class, y5g.a);
        ha4Var.c(prg.class, w1g.a);
        ha4Var.c(ljf.class, ppf.a);
        ha4Var.c(ijf.class, upf.a);
        ha4Var.c(ysg.class, y2g.a);
        ha4Var.c(dkf.class, zpf.a);
        ha4Var.c(tjf.class, eqf.a);
        ha4Var.c(llf.class, isf.a);
        ha4Var.c(glf.class, osf.a);
        ha4Var.c(rkf.class, iqf.a);
        ha4Var.c(jkf.class, oqf.a);
        ha4Var.c(dnf.class, rtf.a);
        ha4Var.c(vmf.class, ztf.a);
        ha4Var.c(vnf.class, tuf.a);
        ha4Var.c(pnf.class, zuf.a);
        ha4Var.c(rof.class, wvf.a);
        ha4Var.c(oof.class, awf.a);
        ha4Var.c(cof.class, cvf.a);
        ha4Var.c(znf.class, ivf.a);
        ha4Var.c(kof.class, ovf.a);
        ha4Var.c(fof.class, rvf.a);
        ha4Var.c(p8h.class, tjg.a);
        ha4Var.c(q7h.class, c2g.a);
        ha4Var.c(f8h.class, d8g.a);
        ha4Var.c(b8h.class, x7g.a);
        ha4Var.c(u7h.class, j4g.a);
        ha4Var.c(l8h.class, njg.a);
        ha4Var.c(i8h.class, ijg.a);
        ha4Var.c(s8h.class, yjg.a);
        ha4Var.c(y7h.class, p5g.a);
        ha4Var.c(d9h.class, gng.a);
        ha4Var.c(b9h.class, kng.a);
        ha4Var.c(v8h.class, ang.a);
        ha4Var.c(zvb.class, gkg.a);
        ha4Var.c(cvg.class, t5g.a);
        ha4Var.c(vvg.class, m6g.a);
        ha4Var.c(xng.class, exf.a);
        ha4Var.c(bug.class, z4g.a);
        ha4Var.c(nvg.class, c6g.a);
        ha4Var.c(ctg.class, f3g.a);
        ha4Var.c(hsg.class, k2g.a);
        ha4Var.c(osg.class, o2g.a);
        ha4Var.c(esg.class, h2g.a);
        ha4Var.c(usg.class, u2g.a);
        ha4Var.c(dyg.class, s7g.a);
        ha4Var.c(xxg.class, p7g.a);
        ha4Var.c(fjf.class, mpf.a);
        ha4Var.c(e7h.class, rlg.a);
        ha4Var.c(k7h.class, cmg.a);
        ha4Var.c(h7h.class, wlg.a);
        ha4Var.c(sng.class, uwf.a);
        ha4Var.c(sqg.class, r0g.a);
        ha4Var.c(nqg.class, n0g.a);
        ha4Var.c(jqg.class, h0g.a);
        ha4Var.c(wyg.class, i9g.a);
        ha4Var.c(hzg.class, v9g.a);
        ha4Var.c(czg.class, p9g.a);
        ha4Var.c(clf.class, vrf.a);
        ha4Var.c(xkf.class, bsf.a);
        ha4Var.c(xzg.class, oag.a);
        ha4Var.c(l0h.class, gcg.a);
        ha4Var.c(b0h.class, uag.a);
        ha4Var.c(g0h.class, zag.a);
        ha4Var.c(imf.class, ssf.a);
        ha4Var.c(dmf.class, ysf.a);
        ha4Var.c(f6h.class, rkg.a);
        ha4Var.c(a6h.class, lkg.a);
        ha4Var.c(a7h.class, dlg.a);
        ha4Var.c(skd.class, nlg.a);
        ha4Var.c(t1h.class, xdg.a);
        ha4Var.c(q2h.class, peg.a);
        ha4Var.c(z1h.class, deg.a);
        ha4Var.c(m2h.class, keg.a);
        ha4Var.c(knf.class, huf.a);
        ha4Var.c(inf.class, nuf.a);
        ha4Var.c(fug.class, e5g.a);
        ha4Var.c(mtg.class, q4g.a);
        ha4Var.c(n0h.class, lcg.a);
        ha4Var.c(x0h.class, wcg.a);
        ha4Var.c(r0h.class, pcg.a);
        ha4Var.c(smf.class, htf.a);
        ha4Var.c(mmf.class, ltf.a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(1:(6:11|12|13|(1:15)|16|17)(2:20|21))(2:22|23))(6:30|31|32|33|(1:35)|28)|24|25|26))|43|6|7|(0)(0)|24|25|26|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0084, code lost:
    
        if (r7 != r5) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008d, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008e, code lost:
    
        android.util.Log.w("FirebaseSessions", "Error getting Firebase installation id .", r7);
        r8 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x006b, code lost:
    
        r7 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(gr4 gr4Var, p13 p13Var) {
        s26 s26Var;
        int i;
        gr4 gr4Var2;
        ?? r8;
        if (p13Var instanceof s26) {
            s26Var = (s26) p13Var;
            int i2 = s26Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                s26Var.d = i2 - TLObject.FLAG_31;
                Object obj = s26Var.b;
                i = s26Var.d;
                String str = "";
                k23 k23Var = k23.a;
                if (i != 0) {
                    c4h.b(obj);
                    fr4 fr4Var = (fr4) gr4Var;
                    Task f2 = fr4Var.f();
                    try {
                        f2.getClass();
                        s26Var.a = fr4Var;
                        s26Var.d = 1;
                        Object a = k7h.a(f2, s26Var);
                        if (a != k23Var) {
                            gr4Var = fr4Var;
                            obj = a;
                        }
                    } catch (Exception e2) {
                        gr4Var = fr4Var;
                        e = e2;
                        Log.w("FirebaseSessions", "Error getting authentication token.", e);
                        gr4Var2 = gr4Var;
                        r8 = "";
                        Task e3 = ((fr4) gr4Var2).e();
                        e3.getClass();
                        s26Var.a = r8;
                        s26Var.d = 2;
                        obj = k7h.a(e3, s26Var);
                        gr4Var = r8;
                    }
                    return k23Var;
                }
                if (i != 1) {
                    if (i != 2) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ?? r82 = (String) s26Var.a;
                    c4h.b(obj);
                    gr4Var = r82;
                    String str2 = (String) obj;
                    ?? r83 = gr4Var;
                    if (str2 != null) {
                        str = str2;
                        r83 = gr4Var;
                    }
                    return new t26(str, r83);
                }
                gr4 gr4Var3 = (gr4) s26Var.a;
                c4h.b(obj);
                gr4Var = gr4Var3;
                String str3 = ((rc0) obj).a;
                str3.getClass();
                gr4 gr4Var4 = gr4Var;
                r8 = str3;
                gr4Var2 = gr4Var4;
                Task e32 = ((fr4) gr4Var2).e();
                e32.getClass();
                s26Var.a = r8;
                s26Var.d = 2;
                obj = k7h.a(e32, s26Var);
                gr4Var = r8;
            }
        }
        s26Var = new s26(this, p13Var);
        Object obj2 = s26Var.b;
        i = s26Var.d;
        String str4 = "";
        k23 k23Var2 = k23.a;
        if (i != 0) {
        }
        String str32 = ((rc0) obj2).a;
        str32.getClass();
        gr4 gr4Var42 = gr4Var;
        r8 = str32;
        gr4Var2 = gr4Var42;
        Task e322 = ((fr4) gr4Var2).e();
        e322.getClass();
        s26Var.a = r8;
        s26Var.d = 2;
        obj2 = k7h.a(e322, s26Var);
        gr4Var = r8;
    }

    @Override // jd9
    public final Object get() {
        return eud.a;
    }

    @Override // z50
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        (i == 6 ? z50.l : i > i2 ? z50.i : i < i2 ? z50.j : z50.k).h(shortBuffer, i, shortBuffer2, i2);
    }

    @Override // z50
    public final int k(int i, int i2, int i3) {
        return (i2 == 6 ? z50.l : i2 > i3 ? z50.i : i2 < i3 ? z50.j : z50.k).k(i, i2, i3);
    }

    @Override // m42
    public final void l0() {
        byte b2 = this.a;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        j5 j5Var = st7.e;
        if (Log.isLoggable(j5Var.a, 6)) {
            String str = j5Var.b;
            Log.e("MobileVisionBase", str != null ? str.concat("Error preloading model resource") : "Error preloading model resource", exc);
        }
    }

    @Override // m42
    public final void s(o1 o1Var) {
        byte b2 = this.a;
        o1Var.run();
    }

    @Override // lxb
    public final boolean t(bx4 bx4Var) {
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

    @Override // dv2
    public final Object x(iq2 iq2Var) {
        switch (this.a) {
            case 1:
                Object g = iq2Var.g(new zg9(ln0.class, Executor.class));
                g.getClass();
                return new jc4((Executor) g);
            default:
                ArrayList arrayList = new ArrayList(iq2Var.G(jef.class));
                t2h.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, d77.e);
                return new kgg((Context) iq2Var.a(Context.class), (jef) arrayList.get(0));
        }
    }

    @Override // m42
    public final void y0(Object obj) {
        byte b2 = this.a;
    }

    @Override // m42
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    public /* synthetic */ hoh(byte b2) {
        this.a = b2;
    }

    private final void A() {
    }

    private final void B() {
    }

    private final void q() {
    }

    private final void r() {
    }

    private final void u() {
    }

    private final void z() {
    }

    @Override // ya9
    public final void d() {
    }

    @Override // yke
    public final void m0() {
    }

    @Override // yke
    public final void onFirstFrameRendered() {
    }

    @Override // yke
    public final void u0() {
    }

    private final void m(TLRPC.User user) {
    }

    private final void n(TLRPC.User user) {
    }

    private final void o(TLRPC.User user) {
    }

    private final void v(Object obj) {
    }

    private final void w(Object obj) {
    }

    private final void y(Object obj) {
    }

    @Override // yke
    public final void b(cle cleVar) {
    }

    @Override // el0
    public final long c(long j) {
        return j;
    }

    @Override // yke
    public final void t0(ale aleVar) {
    }

    @Override // ya9
    public final void a(int i, Serializable serializable) {
    }

    @Override // mf7
    public final void e(te7 te7Var, boolean z) {
    }

    private final void C(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void D(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void E(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void i(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void j(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void l(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
