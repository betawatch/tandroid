// default package

import android.media.MediaDrmException;
import android.text.Editable;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.io.FileInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class esf implements xfa, os2, nle, g40, dz2, i84, t39, v22, n19, hmb, coc {
    public static esf b;
    public final /* synthetic */ byte a;
    public static final esf c = new esf(1);
    public static final esf d = new esf(2);
    public static final qga e = new qga(null, null, null, null, null);
    public static final /* synthetic */ esf f = new esf(3);
    public static final esf h = new esf(4);
    public static final esf n = new esf(5);
    public static final esf r = new esf(6);
    public static final esf s = new esf(7);
    public static final esf w = new esf(8);
    public static final esf x = new esf(9);
    public static final esf y = new esf(10);
    public static final esf E = new esf(11);
    public static final esf F = new esf(12);

    public /* synthetic */ esf(byte b2) {
        this.a = b2;
    }

    public static lc6 H(ig9 ig9Var) {
        ws5 listIterator = ig9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((tx6) listIterator.next()).b == null) {
                return yve.b(new UnsupportedOperationException());
            }
        }
        return yve.c(ig9Var);
    }

    public static synchronized void T() {
        synchronized (esf.class) {
            if (b == null) {
                b = new esf((byte) 0);
            }
        }
    }

    public final void A(u54 u54Var) {
        u54Var.a(uif.class, rte.a);
        u54Var.a(dqf.class, ibf.a);
        u54Var.a(xif.class, ute.a);
        u54Var.a(ejf.class, gue.a);
        u54Var.a(zif.class, aue.a);
        u54Var.a(cjf.class, kue.a);
        u54Var.a(yef.class, mme.a);
        u54Var.a(vef.class, hme.a);
        u54Var.a(ehf.class, pre.a);
        u54Var.a(bpf.class, z8f.a);
        u54Var.a(tef.class, bme.a);
        u54Var.a(ref.class, wle.a);
        u54Var.a(olf.class, m1f.a);
        u54Var.a(hrf.class, fqe.a);
        u54Var.a(tgf.class, rqe.a);
        u54Var.a(lgf.class, zpe.a);
        u54Var.a(plf.class, r1f.a);
        u54Var.a(yof.class, l8f.a);
        u54Var.a(zof.class, q8f.a);
        u54Var.a(wof.class, i8f.a);
        u54Var.a(njf.class, xve.a);
        u54Var.a(frf.class, xhe.a);
        u54Var.a(ojf.class, bwe.a);
        u54Var.a(cmf.class, f3f.a);
        u54Var.a(rmf.class, p3f.a);
        u54Var.a(fmf.class, m3f.a);
        u54Var.a(emf.class, j3f.a);
        u54Var.a(enf.class, p5f.a);
        u54Var.a(gnf.class, u5f.a);
        u54Var.a(jnf.class, b6f.a);
        u54Var.a(hnf.class, w5f.a);
        u54Var.a(mjf.class, tve.a);
        u54Var.a(knf.class, h6f.a);
        u54Var.a(mnf.class, j6f.a);
        u54Var.a(nnf.class, n6f.a);
        u54Var.a(pnf.class, s6f.a);
        u54Var.a(vnf.class, e7f.a);
        u54Var.a(tnf.class, i7f.a);
        u54Var.a(dnf.class, o4f.a);
        u54Var.a(lhf.class, ose.a);
        u54Var.a(anf.class, y4f.a);
        u54Var.a(ymf.class, s4f.a);
        u54Var.a(bnf.class, l5f.a);
        u54Var.a(apf.class, u8f.a);
        u54Var.a(mqf.class, dcf.a);
        u54Var.a(rdf.class, oje.a);
        u54Var.a(ldf.class, qie.a);
        u54Var.a(wcf.class, iie.a);
        u54Var.a(pdf.class, vie.a);
        u54Var.a(wdf.class, bke.a);
        u54Var.a(tdf.class, vje.a);
        u54Var.a(ydf.class, hke.a);
        u54Var.a(bef.class, nke.a);
        u54Var.a(def.class, ske.a);
        u54Var.a(fef.class, zke.a);
        u54Var.a(hef.class, dle.a);
        u54Var.a(a7e.class, bhe.a);
        u54Var.a(n7e.class, nhe.a);
        u54Var.a(g7e.class, ihe.a);
        u54Var.a(hhf.class, ese.a);
        u54Var.a(aff.class, sme.a);
        u54Var.a(pxd.class, w7e.a);
        u54Var.a(jxd.class, b8e.a);
        u54Var.a(ggf.class, bpe.a);
        u54Var.a(yxd.class, h8e.a);
        u54Var.a(uxd.class, m8e.a);
        u54Var.a(y0e.class, mae.a);
        u54Var.a(a0e.class, pae.a);
        u54Var.a(jyd.class, q8e.a);
        u54Var.a(dyd.class, v8e.a);
        u54Var.a(c2e.class, qbe.a);
        u54Var.a(z1e.class, fce.a);
        u54Var.a(z2e.class, bde.a);
        u54Var.a(s2e.class, gde.a);
        u54Var.a(u6e.class, pge.a);
        u54Var.a(c6e.class, vge.a);
        u54Var.a(l3e.class, mde.a);
        u54Var.a(f3e.class, sde.a);
        u54Var.a(w3e.class, xde.a);
        u54Var.a(p3e.class, efe.a);
        u54Var.a(xqf.class, i9f.a);
        u54Var.a(oqf.class, xme.a);
        u54Var.a(tqf.class, nve.a);
        u54Var.a(sqf.class, gve.a);
        u54Var.a(qqf.class, jqe.a);
        u54Var.a(wqf.class, g9f.a);
        u54Var.a(uqf.class, e9f.a);
        u54Var.a(yqf.class, t9f.a);
        u54Var.a(rqf.class, vre.a);
        u54Var.a(erf.class, kcf.a);
        u54Var.a(crf.class, ocf.a);
        u54Var.a(arf.class, gcf.a);
        u54Var.a(dpf.class, y9f.a);
        u54Var.a(eef.class, ase.a);
        u54Var.a(nhf.class, tse.a);
        u54Var.a(vcf.class, cie.a);
        u54Var.a(ugf.class, wqe.a);
        u54Var.a(jhf.class, ise.a);
        u54Var.a(igf.class, spe.a);
        u54Var.a(eff.class, kne.a);
        u54Var.a(gff.class, qne.a);
        u54Var.a(cff.class, fne.a);
        u54Var.a(jff.class, wne.a);
        u54Var.a(jjf.class, dve.a);
        u54Var.a(hjf.class, oue.a);
        u54Var.a(dxd.class, s7e.a);
        u54Var.a(hqf.class, sbf.a);
        u54Var.a(kqf.class, ybf.a);
        u54Var.a(iqf.class, vbf.a);
        u54Var.a(scf.class, she.a);
        u54Var.a(pef.class, sle.a);
        u54Var.a(mef.class, mle.a);
        u54Var.a(kef.class, hle.a);
        u54Var.a(jlf.class, w0f.a);
        u54Var.a(mlf.class, g1f.a);
        u54Var.a(llf.class, c1f.a);
        u54Var.a(vzd.class, bae.a);
        u54Var.a(pzd.class, iae.a);
        u54Var.a(rlf.class, u1f.a);
        u54Var.a(vlf.class, k2f.a);
        u54Var.a(slf.class, a2f.a);
        u54Var.a(ulf.class, g2f.a);
        u54Var.a(j1e.class, uae.a);
        u54Var.a(e1e.class, abe.a);
        u54Var.a(jpf.class, raf.a);
        u54Var.a(ipf.class, oaf.a);
        u54Var.a(eqf.class, lbf.a);
        u54Var.a(fqf.class, pbf.a);
        u54Var.a(smf.class, w3f.a);
        u54Var.a(xmf.class, k4f.a);
        u54Var.a(umf.class, a4f.a);
        u54Var.a(vmf.class, e4f.a);
        u54Var.a(ygf.class, jre.a);
        u54Var.a(l2e.class, mce.a);
        u54Var.a(g2e.class, sce.a);
        u54Var.a(wgf.class, dre.a);
        u54Var.a(ngf.class, nqe.a);
        u54Var.a(xlf.class, p2f.a);
        u54Var.a(bmf.class, a3f.a);
        u54Var.a(zlf.class, w2f.a);
        u54Var.a(v1e.class, dbe.a);
        u54Var.a(r1e.class, kbe.a);
        u54Var.a(ukf.class, qye.a);
        u54Var.a(wkf.class, uye.a);
        u54Var.a(xkf.class, yye.a);
        u54Var.a(x9.class, j9e.a);
        u54Var.a(wyd.class, o9e.a);
        u54Var.a(fkf.class, bye.a);
        u54Var.a(gkf.class, gye.a);
        u54Var.a(tkf.class, mye.a);
        u54Var.a(ryd.class, z8e.a);
        u54Var.a(myd.class, e9e.a);
        u54Var.a(zkf.class, dze.a);
        u54Var.a(alf.class, fze.a);
        u54Var.a(clf.class, jze.a);
        u54Var.a(dlf.class, mze.a);
        u54Var.a(kzd.class, s9e.a);
        u54Var.a(fzd.class, x9e.a);
        u54Var.a(fpf.class, eaf.a);
        u54Var.a(epf.class, haf.a);
        u54Var.a(phf.class, yse.a);
        u54Var.a(uhf.class, ite.a);
        u54Var.a(rhf.class, dte.a);
        u54Var.a(whf.class, mte.a);
        u54Var.a(wnf.class, m7f.a);
        u54Var.a(ynf.class, s7f.a);
        u54Var.a(u4e.class, ufe.a);
        u54Var.a(n4e.class, yfe.a);
        u54Var.a(kpf.class, vaf.a);
        u54Var.a(qnf.class, v6f.a);
        u54Var.a(snf.class, a7f.a);
        u54Var.a(h4e.class, jfe.a);
        u54Var.a(a4e.class, nfe.a);
        u54Var.a(gpf.class, kaf.a);
        u54Var.a(dkf.class, lwe.a);
        u54Var.a(ckf.class, wxe.a);
        u54Var.a(xjf.class, kxe.a);
        u54Var.a(wjf.class, exe.a);
        u54Var.a(zjf.class, nxe.a);
        u54Var.a(akf.class, sxe.a);
        u54Var.a(vjf.class, axe.a);
        u54Var.a(qjf.class, gwe.a);
        u54Var.a(tjf.class, wwe.a);
        u54Var.a(sjf.class, rwe.a);
        u54Var.a(glf.class, o0f.a);
        u54Var.a(sff.class, qoe.a);
        u54Var.a(flf.class, g0f.a);
        u54Var.a(ilf.class, r0f.a);
        u54Var.a(pff.class, moe.a);
        u54Var.a(vff.class, voe.a);
        u54Var.a(cpf.class, v9f.a);
        u54Var.a(aof.class, w7f.a);
        u54Var.a(qpf.class, fbf.a);
        u54Var.a(oof.class, f8f.a);
        u54Var.a(lof.class, z7f.a);
        u54Var.a(npf.class, zaf.a);
        u54Var.a(v5e.class, cge.a);
        u54Var.a(l5e.class, jge.a);
        u54Var.a(opf.class, bbf.a);
        u54Var.a(nff.class, coe.a);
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
    public final Object C(xl4 xl4Var, cz2 cz2Var) {
        vu5 vu5Var;
        int i;
        xl4 xl4Var2;
        ?? r8;
        if (cz2Var instanceof vu5) {
            vu5Var = (vu5) cz2Var;
            int i2 = vu5Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                vu5Var.d = i2 - TLObject.FLAG_31;
                Object obj = vu5Var.b;
                i = vu5Var.d;
                String str = "";
                xz2 xz2Var = xz2.a;
                if (i != 0) {
                    i6f.b(obj);
                    wl4 wl4Var = (wl4) xl4Var;
                    Task f2 = wl4Var.f();
                    try {
                        f2.getClass();
                        vu5Var.a = wl4Var;
                        vu5Var.d = 1;
                        Object a = o8f.a(f2, vu5Var);
                        if (a != xz2Var) {
                            xl4Var = wl4Var;
                            obj = a;
                        }
                    } catch (Exception e2) {
                        xl4Var = wl4Var;
                        e = e2;
                        Log.w("FirebaseSessions", "Error getting authentication token.", e);
                        xl4Var2 = xl4Var;
                        r8 = "";
                        Task e3 = ((wl4) xl4Var2).e();
                        e3.getClass();
                        vu5Var.a = r8;
                        vu5Var.d = 2;
                        obj = o8f.a(e3, vu5Var);
                        xl4Var = r8;
                    }
                    return xz2Var;
                }
                if (i != 1) {
                    if (i != 2) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ?? r82 = (String) vu5Var.a;
                    i6f.b(obj);
                    xl4Var = r82;
                    String str2 = (String) obj;
                    ?? r83 = xl4Var;
                    if (str2 != null) {
                        str = str2;
                        r83 = xl4Var;
                    }
                    return new wu5(str, r83);
                }
                xl4 xl4Var3 = (xl4) vu5Var.a;
                i6f.b(obj);
                xl4Var = xl4Var3;
                String str3 = ((cb0) obj).a;
                str3.getClass();
                xl4 xl4Var4 = xl4Var;
                r8 = str3;
                xl4Var2 = xl4Var4;
                Task e32 = ((wl4) xl4Var2).e();
                e32.getClass();
                vu5Var.a = r8;
                vu5Var.d = 2;
                obj = o8f.a(e32, vu5Var);
                xl4Var = r8;
            }
        }
        vu5Var = new vu5(this, cz2Var);
        Object obj2 = vu5Var.b;
        i = vu5Var.d;
        String str4 = "";
        xz2 xz2Var2 = xz2.a;
        if (i != 0) {
        }
        String str32 = ((cb0) obj2).a;
        str32.getClass();
        xl4 xl4Var42 = xl4Var;
        r8 = str32;
        xl4Var2 = xl4Var42;
        Task e322 = ((wl4) xl4Var2).e();
        e322.getClass();
        vu5Var.a = r8;
        vu5Var.d = 2;
        obj2 = o8f.a(e322, vu5Var);
        xl4Var = r8;
    }

    @Override // v22
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override // v22
    public final boolean I0() {
        byte b2 = this.a;
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0081 -> B:13:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0084 -> B:13:0x0063). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object P(List list, v93 v93Var, cz2 cz2Var) {
        a93 a93Var;
        int i;
        List list2;
        Iterator it;
        of9 of9Var;
        Throwable th;
        if (cz2Var instanceof a93) {
            a93Var = (a93) cz2Var;
            int i2 = a93Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                a93Var.e = i2 - TLObject.FLAG_31;
                Object obj = a93Var.c;
                i = a93Var.e;
                Object obj2 = xz2.a;
                if (i != 0) {
                    i6f.b(obj);
                    ArrayList arrayList = new ArrayList();
                    c93 c93Var = new c93(list, arrayList, null);
                    a93Var.a = arrayList;
                    a93Var.e = 1;
                    if (v93Var.a(c93Var, a93Var) != obj2) {
                        list2 = arrayList;
                    }
                    return obj2;
                }
                if (i != 1) {
                    if (i != 2) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = a93Var.b;
                    of9Var = (of9) a93Var.a;
                    try {
                        i6f.b(obj);
                    } catch (Throwable th2) {
                        Object obj3 = of9Var.a;
                        if (obj3 == null) {
                            of9Var.a = th2;
                        } else {
                            bte.a((Throwable) obj3, th2);
                        }
                    }
                    while (it.hasNext()) {
                        av4 av4Var = (av4) it.next();
                        a93Var.a = of9Var;
                        a93Var.b = it;
                        a93Var.e = 2;
                        if (av4Var.invoke(a93Var) == obj2) {
                            return obj2;
                        }
                    }
                    th = (Throwable) of9Var.a;
                    if (th == null) {
                        return chc.a;
                    }
                    throw th;
                }
                list2 = (List) a93Var.a;
                i6f.b(obj);
                of9 of9Var2 = new of9();
                it = list2.iterator();
                of9Var = of9Var2;
                while (it.hasNext()) {
                }
                th = (Throwable) of9Var.a;
                if (th == null) {
                }
            }
        }
        a93Var = new a93(this, cz2Var);
        Object obj4 = a93Var.c;
        i = a93Var.e;
        Object obj22 = xz2.a;
        if (i != 0) {
        }
        of9 of9Var22 = new of9();
        it = list2.iterator();
        of9Var = of9Var22;
        while (it.hasNext()) {
        }
        th = (Throwable) of9Var.a;
        if (th == null) {
        }
    }

    @Override // v22
    public final void Q() {
        byte b2 = this.a;
    }

    @Override // g40
    public final void a(String str) {
        if (j21.a) {
            if4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override // i84
    public final Map c(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // xfa
    public final Object d() {
        return e;
    }

    @Override // os2
    public final Object d0(vn2 vn2Var) {
        switch (this.a) {
            case 3:
                return new t36((gje) vn2Var.b(gje.class), (v74) vn2Var.b(v74.class));
            default:
                return new ygd();
        }
    }

    @Override // i84
    public final h84 e() {
        throw new IllegalStateException();
    }

    @Override // v22
    public final void e0() {
        byte b2 = this.a;
    }

    @Override // i84
    public final tu4 g(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // u39
    public final Object get() {
        return mzb.a;
    }

    @Override // v22
    public final void h0(Object obj) {
        byte b2 = this.a;
    }

    @Override // i84
    public final byte[] i() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // hmb
    public final boolean j(or4 or4Var) {
        return false;
    }

    @Override // i84
    public final void k(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // xfa
    public final void l(Object obj, lgc lgcVar) {
        byte[] bytes = b16.d.b(qga.Companion.serializer(), (qga) obj).getBytes(rl1.a);
        bytes.getClass();
        lgcVar.a.write(bytes);
    }

    @Override // v22
    public final void n(p1 p1Var) {
        byte b2 = this.a;
        p1Var.run();
    }

    @Override // i84
    public final byte[] o(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // v22
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override // xfa
    public final Object p(FileInputStream fileInputStream) {
        try {
            b16 b16Var = b16.d;
            String str = new String(o3e.b(fileInputStream), rl1.a);
            esf esfVar = b16Var.b;
            return (qga) b16Var.a(qga.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new b03("Cannot parse session configs", e2);
        }
    }

    @Override // i84
    public final void q(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // g40
    public final void r(String str, Throwable th) {
        if4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override // i84
    public final g84 s(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override // i84
    public final int t() {
        return 1;
    }

    @Override // hmb
    public final jmb v(or4 or4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // v22
    public final boolean x() {
        byte b2 = this.a;
        return false;
    }

    @Override // hmb
    public final int y(or4 or4Var) {
        return 1;
    }

    @Override // v22
    public final void y0(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override // i84
    public final boolean z(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // nle
    public final xne zzb(Class cls) {
        if (!ffe.class.isAssignableFrom(cls)) {
            eg6.i("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (xne) ffe.h(cls.asSubclass(ffe.class)).d(3);
        } catch (Exception e2) {
            lec.g("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    @Override // nle
    public final boolean zzc(Class cls) {
        return ffe.class.isAssignableFrom(cls);
    }

    private final void J() {
    }

    private final void K() {
    }

    private final void N() {
    }

    private final void O() {
    }

    @Override // coc
    public final void B() {
    }

    @Override // n19
    public final void I() {
    }

    @Override // coc
    public final void onFirstFrameRendered() {
    }

    @Override // i84
    public final void release() {
    }

    @Override // coc
    public final void w() {
    }

    private final void F(TLRPC.User user) {
    }

    private final void G(TLRPC.User user) {
    }

    private final void L(Object obj) {
    }

    private final void M(Object obj) {
    }

    @Override // coc
    public final void b(foc focVar) {
    }

    @Override // i84
    public final void f(in6 in6Var) {
    }

    @Override // i84
    public final void m(byte[] bArr) {
    }

    @Override // n19
    public final void h(int i, Serializable serializable) {
    }

    @Override // i84
    public final void u(byte[] bArr, cn8 cn8Var) {
    }

    private final void R(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void S(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void D(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void E(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
