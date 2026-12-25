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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class h5g implements kv2, g6b, OnFailureListener, pmc, uf7, hl0, s42, b60, md9, cb9, sxb, w1d {
    public static h5g b;
    public final /* synthetic */ byte a;
    public static final h5g c = new h5g(1);
    public static final h5g d = new h5g(2);
    public static final /* synthetic */ h5g e = new h5g(3);
    public static final /* synthetic */ h5g f = new h5g(4);
    public static final h5g h = new h5g(5);
    public static final h5g n = new h5g(6);
    public static final h5g r = new h5g(7);
    public static final h5g s = new h5g(8);
    public static final h5g w = new h5g(9);
    public static final h5g x = new h5g(10);
    public static final h5g y = new h5g(11);
    public static final /* synthetic */ h5g H = new h5g(12);

    public h5g() {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static bl6 p(zp9 zp9Var) {
        zv4 listIterator = zp9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((d67) listIterator.next()).b == null) {
                return vaf.b(new UnsupportedOperationException());
            }
        }
        return vaf.c(zp9Var);
    }

    @Override // s42
    public final void A0(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override // s42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override // s42
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override // sxb
    public final uxb M(gx4 gx4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // s42
    public final boolean M0() {
        byte b2 = this.a;
        return false;
    }

    @Override // uf7
    public final boolean P(bf7 bf7Var) {
        return false;
    }

    @Override // sxb
    public final int V0(gx4 gx4Var) {
        return 1;
    }

    public final void a(ma4 ma4Var) {
        ma4Var.c(kdf.class, qne.a);
        ma4Var.c(tnf.class, x1f.a);
        ma4Var.c(sdf.class, une.a);
        ma4Var.c(wef.class, doe.a);
        ma4Var.c(hef.class, zne.a);
        ma4Var.c(pef.class, koe.a);
        ma4Var.c(l8f.class, pie.a);
        ma4Var.c(h8f.class, jie.a);
        ma4Var.c(lbf.class, jme.a);
        ma4Var.c(rmf.class, c0f.a);
        ma4Var.c(b8f.class, cie.a);
        ma4Var.c(v7f.class, yhe.a);
        ma4Var.c(lgf.class, dre.a);
        ma4Var.c(jqf.class, dle.a);
        ma4Var.c(xaf.class, ule.a);
        ma4Var.c(haf.class, xke.a);
        ma4Var.c(rgf.class, ire.a);
        ma4Var.c(gmf.class, nze.a);
        ma4Var.c(jmf.class, tze.a);
        ma4Var.c(amf.class, ize.a);
        ma4Var.c(nff.class, mpe.a);
        ma4Var.c(fqf.class, zde.a);
        ma4Var.c(tff.class, spe.a);
        ma4Var.c(bif.class, aue.a);
        ma4Var.c(pif.class, rue.a);
        ma4Var.c(mif.class, lue.a);
        ma4Var.c(gif.class, eue.a);
        ma4Var.c(lkf.class, swe.a);
        ma4Var.c(pkf.class, xwe.a);
        ma4Var.c(wkf.class, wxe.a);
        ma4Var.c(tkf.class, pxe.a);
        ma4Var.c(hff.class, fpe.a);
        ma4Var.c(blf.class, cye.a);
        ma4Var.c(glf.class, iye.a);
        ma4Var.c(klf.class, oye.a);
        ma4Var.c(olf.class, tye.a);
        ma4Var.c(dqa.class, aze.a);
        ma4Var.c(tlf.class, eze.a);
        ma4Var.c(ikf.class, uve.a);
        ma4Var.c(rcf.class, gne.a);
        ma4Var.c(bkf.class, ewe.a);
        ma4Var.c(vjf.class, zve.a);
        ma4Var.c(ckf.class, kwe.a);
        ma4Var.c(nmf.class, xze.a);
        ma4Var.c(nof.class, t3f.a);
        ma4Var.c(w5f.class, tfe.a);
        ma4Var.c(k5f.class, hfe.a);
        ma4Var.c(e5f.class, bfe.a);
        ma4Var.c(q5f.class, lfe.a);
        ma4Var.c(f6f.class, cge.a);
        ma4Var.c(b6f.class, yfe.a);
        ma4Var.c(j6f.class, fge.a);
        ma4Var.c(p6f.class, ige.a);
        ma4Var.c(u6f.class, oge.a);
        ma4Var.c(z6f.class, uge.a);
        ma4Var.c(e7f.class, bhe.a);
        ma4Var.c(t5e.class, gde.a);
        ma4Var.c(f6e.class, pde.a);
        ma4Var.c(y5e.class, lde.a);
        ma4Var.c(hcf.class, xme.a);
        ma4Var.c(p8f.class, wie.a);
        ma4Var.c(k0e.class, o6e.a);
        ma4Var.c(h0e.class, t6e.a);
        ma4Var.c(y9f.class, yje.a);
        ma4Var.c(c1e.class, y6e.a);
        ma4Var.c(s0e.class, d7e.a);
        ma4Var.c(k2e.class, h9e.a);
        ma4Var.c(f2e.class, n9e.a);
        ma4Var.c(q1e.class, h7e.a);
        ma4Var.c(i1e.class, n7e.a);
        ma4Var.c(c4e.class, qae.a);
        ma4Var.c(u3e.class, yae.a);
        ma4Var.c(u4e.class, sbe.a);
        ma4Var.c(o4e.class, ybe.a);
        ma4Var.c(q5e.class, vce.a);
        ma4Var.c(n5e.class, ade.a);
        ma4Var.c(b5e.class, bce.a);
        ma4Var.c(y4e.class, hce.a);
        ma4Var.c(j5e.class, nce.a);
        ma4Var.c(e5e.class, qce.a);
        ma4Var.c(ppf.class, t0f.a);
        ma4Var.c(qof.class, cje.a);
        ma4Var.c(fpf.class, cpe.a);
        ma4Var.c(bpf.class, woe.a);
        ma4Var.c(uof.class, jle.a);
        ma4Var.c(lpf.class, n0f.a);
        ma4Var.c(ipf.class, i0f.a);
        ma4Var.c(spf.class, y0f.a);
        ma4Var.c(yof.class, ome.a);
        ma4Var.c(cqf.class, g4f.a);
        ma4Var.c(aqf.class, k4f.a);
        ma4Var.c(vpf.class, a4f.a);
        ma4Var.c(vmf.class, g1f.a);
        ma4Var.c(ccf.class, sme.a);
        ma4Var.c(vcf.class, lne.a);
        ma4Var.c(x4f.class, eee.a);
        ma4Var.c(bbf.class, yle.a);
        ma4Var.c(ncf.class, bne.a);
        ma4Var.c(caf.class, fke.a);
        ma4Var.c(h9f.class, kje.a);
        ma4Var.c(o9f.class, oje.a);
        ma4Var.c(e9f.class, hje.a);
        ma4Var.c(u9f.class, uje.a);
        ma4Var.c(dff.class, roe.a);
        ma4Var.c(xef.class, ooe.a);
        ma4Var.c(e0e.class, l6e.a);
        ma4Var.c(eof.class, r2f.a);
        ma4Var.c(kof.class, c3f.a);
        ma4Var.c(hof.class, w2f.a);
        ma4Var.c(s4f.class, ude.a);
        ma4Var.c(s7f.class, rhe.a);
        ma4Var.c(n7f.class, nhe.a);
        ma4Var.c(j7f.class, hhe.a);
        ma4Var.c(wff.class, hqe.a);
        ma4Var.c(hgf.class, uqe.a);
        ma4Var.c(cgf.class, oqe.a);
        ma4Var.c(b2e.class, u8e.a);
        ma4Var.c(w1e.class, a9e.a);
        ma4Var.c(xgf.class, ore.a);
        ma4Var.c(lhf.class, gte.a);
        ma4Var.c(bhf.class, ure.a);
        ma4Var.c(ghf.class, zre.a);
        ma4Var.c(h3e.class, r9e.a);
        ma4Var.c(c3e.class, x9e.a);
        ma4Var.c(enf.class, r1f.a);
        ma4Var.c(anf.class, l1f.a);
        ma4Var.c(znf.class, d2f.a);
        ma4Var.c(cof.class, n2f.a);
        ma4Var.c(tif.class, xue.a);
        ma4Var.c(qjf.class, pve.a);
        ma4Var.c(zif.class, dve.a);
        ma4Var.c(mjf.class, kve.a);
        ma4Var.c(j4e.class, gbe.a);
        ma4Var.c(h4e.class, mbe.a);
        ma4Var.c(fbf.class, dme.a);
        ma4Var.c(maf.class, qle.a);
        ma4Var.c(nhf.class, lte.a);
        ma4Var.c(xhf.class, wte.a);
        ma4Var.c(rhf.class, pte.a);
        ma4Var.c(r3e.class, gae.a);
        ma4Var.c(l3e.class, kae.a);
    }

    @Override // pmc
    public final Object apply(Object obj) {
        return (byte[]) obj;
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
    public final Object d(or4 or4Var, w13 w13Var) {
        y26 y26Var;
        int i;
        or4 or4Var2;
        ?? r8;
        if (w13Var instanceof y26) {
            y26Var = (y26) w13Var;
            int i2 = y26Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                y26Var.d = i2 - TLObject.FLAG_31;
                Object obj = y26Var.b;
                i = y26Var.d;
                String str = "";
                r23 r23Var = r23.a;
                if (i != 0) {
                    blf.b(obj);
                    nr4 nr4Var = (nr4) or4Var;
                    Task f2 = nr4Var.f();
                    try {
                        f2.getClass();
                        y26Var.a = nr4Var;
                        y26Var.d = 1;
                        Object a = znf.a(f2, y26Var);
                        if (a != r23Var) {
                            or4Var = nr4Var;
                            obj = a;
                        }
                    } catch (Exception e2) {
                        or4Var = nr4Var;
                        e = e2;
                        Log.w("FirebaseSessions", "Error getting authentication token.", e);
                        or4Var2 = or4Var;
                        r8 = "";
                        Task e3 = ((nr4) or4Var2).e();
                        e3.getClass();
                        y26Var.a = r8;
                        y26Var.d = 2;
                        obj = znf.a(e3, y26Var);
                        or4Var = r8;
                    }
                    return r23Var;
                }
                if (i != 1) {
                    if (i != 2) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ?? r82 = (String) y26Var.a;
                    blf.b(obj);
                    or4Var = r82;
                    String str2 = (String) obj;
                    ?? r83 = or4Var;
                    if (str2 != null) {
                        str = str2;
                        r83 = or4Var;
                    }
                    return new z26(str, r83);
                }
                or4 or4Var3 = (or4) y26Var.a;
                blf.b(obj);
                or4Var = or4Var3;
                String str3 = ((tc0) obj).a;
                str3.getClass();
                or4 or4Var4 = or4Var;
                r8 = str3;
                or4Var2 = or4Var4;
                Task e32 = ((nr4) or4Var2).e();
                e32.getClass();
                y26Var.a = r8;
                y26Var.d = 2;
                obj = znf.a(e32, y26Var);
                or4Var = r8;
            }
        }
        y26Var = new y26(this, w13Var);
        Object obj2 = y26Var.b;
        i = y26Var.d;
        String str4 = "";
        r23 r23Var2 = r23.a;
        if (i != 0) {
        }
        String str32 = ((tc0) obj2).a;
        str32.getClass();
        or4 or4Var42 = or4Var;
        r8 = str32;
        or4Var2 = or4Var42;
        Task e322 = ((nr4) or4Var2).e();
        e322.getClass();
        y26Var.a = r8;
        y26Var.d = 2;
        obj2 = znf.a(e322, y26Var);
        or4Var = r8;
    }

    @Override // s42
    public final void g0() {
        byte b2 = this.a;
    }

    @Override // nd9
    public final Object get() {
        return cbc.a;
    }

    @Override // s42
    public final void j0() {
        byte b2 = this.a;
    }

    @Override // b60
    public final void m(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        (i == 6 ? b60.l : i > i2 ? b60.i : i < i2 ? b60.j : b60.k).m(shortBuffer, i, shortBuffer2, i2);
    }

    @Override // b60
    public final int n(int i, int i2, int i3) {
        return (i2 == 6 ? b60.l : i2 > i3 ? b60.i : i2 < i3 ? b60.j : b60.k).n(i, i2, i3);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        j5 j5Var = wt7.e;
        if (Log.isLoggable(j5Var.a, 6)) {
            String str = j5Var.b;
            Log.e("MobileVisionBase", str != null ? str.concat("Error preloading model resource") : "Error preloading model resource", exc);
        }
    }

    @Override // sxb
    public final boolean t(gx4 gx4Var) {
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

    @Override // s42
    public final void u(o1 o1Var) {
        byte b2 = this.a;
        o1Var.run();
    }

    @Override // kv2
    public final Object w(pq2 pq2Var) {
        switch (this.a) {
            case 1:
                Object g = pq2Var.g(new eh9(on0.class, Executor.class));
                g.getClass();
                return new pc4((Executor) g);
            default:
                ArrayList arrayList = new ArrayList(pq2Var.H(ivd.class));
                rjf.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, j77.e);
                return new kxe((Context) pq2Var.a(Context.class), (ivd) arrayList.get(0));
        }
    }

    @Override // s42
    public final void x0(Object obj) {
        byte b2 = this.a;
    }

    @Override // s42
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    public /* synthetic */ h5g(byte b2) {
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

    private final void s() {
    }

    private final void z() {
    }

    @Override // cb9
    public final void h() {
    }

    @Override // w1d
    public final void h0() {
    }

    @Override // w1d
    public final void l0() {
    }

    @Override // w1d
    public final void onFirstFrameRendered() {
    }

    private final void k(TLRPC.User user) {
    }

    private final void l(TLRPC.User user) {
    }

    private final void o(TLRPC.User user) {
    }

    private final void v(Object obj) {
    }

    private final void x(Object obj) {
    }

    private final void y(Object obj) {
    }

    @Override // w1d
    public final void b(a2d a2dVar) {
    }

    @Override // hl0
    public final long c(long j) {
        return j;
    }

    @Override // w1d
    public final void k0(y1d y1dVar) {
    }

    @Override // uf7
    public final void f(bf7 bf7Var, boolean z) {
    }

    @Override // cb9
    public final void g(int i, Serializable serializable) {
    }

    private final void C(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void D(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void E(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void e(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void i(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void j(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
