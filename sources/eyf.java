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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class eyf implements rja, ct2, nre, l40, pz2, z84, v79, o22, l59, drb, ytc {
    public static eyf b;
    public final /* synthetic */ byte a;
    public static final eyf c = new eyf(1);
    public static final eyf d = new eyf(2);
    public static final pka e = new pka(null, null, null, null, null);
    public static final /* synthetic */ eyf f = new eyf(3);
    public static final eyf h = new eyf(4);
    public static final eyf n = new eyf(5);
    public static final eyf r = new eyf(6);
    public static final eyf s = new eyf(7);
    public static final eyf w = new eyf(8);
    public static final eyf x = new eyf(9);
    public static final eyf y = new eyf(10);
    public static final eyf E = new eyf(11);
    public static final eyf F = new eyf(12);

    public /* synthetic */ eyf(byte b2) {
        this.a = b2;
    }

    public static cf6 H(gk9 gk9Var) {
        jv5 listIterator = gk9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((p07) listIterator.next()).b == null) {
                return v1f.b(new UnsupportedOperationException());
            }
        }
        return v1f.c(gk9Var);
    }

    public static synchronized void V() {
        synchronized (eyf.class) {
            if (b == null) {
                b = new eyf((byte) 0);
            }
        }
    }

    public final void A(l64 l64Var) {
        l64Var.a(tof.class, rze.a);
        l64Var.a(dwf.class, hhf.a);
        l64Var.a(wof.class, uze.a);
        l64Var.a(dpf.class, g0f.a);
        l64Var.a(yof.class, a0f.a);
        l64Var.a(bpf.class, k0f.a);
        l64Var.a(xkf.class, mse.a);
        l64Var.a(ukf.class, hse.a);
        l64Var.a(dnf.class, pxe.a);
        l64Var.a(bvf.class, zef.a);
        l64Var.a(skf.class, bse.a);
        l64Var.a(qkf.class, wre.a);
        l64Var.a(nrf.class, m7f.a);
        l64Var.a(hxf.class, fwe.a);
        l64Var.a(smf.class, rwe.a);
        l64Var.a(kmf.class, zve.a);
        l64Var.a(orf.class, r7f.a);
        l64Var.a(yuf.class, lef.a);
        l64Var.a(zuf.class, qef.a);
        l64Var.a(wuf.class, ief.a);
        l64Var.a(mpf.class, x1f.a);
        l64Var.a(fxf.class, yne.a);
        l64Var.a(npf.class, b2f.a);
        l64Var.a(bsf.class, f9f.a);
        l64Var.a(qsf.class, p9f.a);
        l64Var.a(esf.class, m9f.a);
        l64Var.a(dsf.class, j9f.a);
        l64Var.a(etf.class, pbf.a);
        l64Var.a(gtf.class, ubf.a);
        l64Var.a(jtf.class, bcf.a);
        l64Var.a(htf.class, wbf.a);
        l64Var.a(lpf.class, t1f.a);
        l64Var.a(ktf.class, hcf.a);
        l64Var.a(mtf.class, jcf.a);
        l64Var.a(ntf.class, ncf.a);
        l64Var.a(ptf.class, scf.a);
        l64Var.a(vtf.class, edf.a);
        l64Var.a(ttf.class, idf.a);
        l64Var.a(dtf.class, oaf.a);
        l64Var.a(knf.class, oye.a);
        l64Var.a(atf.class, yaf.a);
        l64Var.a(ysf.class, saf.a);
        l64Var.a(btf.class, lbf.a);
        l64Var.a(avf.class, uef.a);
        l64Var.a(mwf.class, cif.a);
        l64Var.a(qjf.class, ope.a);
        l64Var.a(kjf.class, roe.a);
        l64Var.a(vif.class, joe.a);
        l64Var.a(ojf.class, woe.a);
        l64Var.a(vjf.class, bqe.a);
        l64Var.a(sjf.class, vpe.a);
        l64Var.a(xjf.class, hqe.a);
        l64Var.a(akf.class, nqe.a);
        l64Var.a(ckf.class, sqe.a);
        l64Var.a(ekf.class, zqe.a);
        l64Var.a(gkf.class, dre.a);
        l64Var.a(ade.class, cne.a);
        l64Var.a(nde.class, one.a);
        l64Var.a(gde.class, jne.a);
        l64Var.a(gnf.class, eye.a);
        l64Var.a(zkf.class, sse.a);
        l64Var.a(r3e.class, wde.a);
        l64Var.a(l3e.class, bee.a);
        l64Var.a(fmf.class, bve.a);
        l64Var.a(a4e.class, hee.a);
        l64Var.a(w3e.class, mee.a);
        l64Var.a(z6e.class, nge.a);
        l64Var.a(c6e.class, qge.a);
        l64Var.a(l4e.class, qee.a);
        l64Var.a(f4e.class, vee.a);
        l64Var.a(c8e.class, rhe.a);
        l64Var.a(z7e.class, gie.a);
        l64Var.a(z8e.class, cje.a);
        l64Var.a(s8e.class, hje.a);
        l64Var.a(uce.class, qme.a);
        l64Var.a(cce.class, wme.a);
        l64Var.a(l9e.class, nje.a);
        l64Var.a(f9e.class, tje.a);
        l64Var.a(w9e.class, yje.a);
        l64Var.a(p9e.class, fle.a);
        l64Var.a(xwf.class, iff.a);
        l64Var.a(owf.class, xse.a);
        l64Var.a(twf.class, n1f.a);
        l64Var.a(swf.class, g1f.a);
        l64Var.a(qwf.class, jwe.a);
        l64Var.a(wwf.class, gff.a);
        l64Var.a(uwf.class, eff.a);
        l64Var.a(ywf.class, tff.a);
        l64Var.a(rwf.class, vxe.a);
        l64Var.a(exf.class, jif.a);
        l64Var.a(cxf.class, nif.a);
        l64Var.a(axf.class, fif.a);
        l64Var.a(dvf.class, yff.a);
        l64Var.a(dkf.class, aye.a);
        l64Var.a(mnf.class, tye.a);
        l64Var.a(uif.class, doe.a);
        l64Var.a(tmf.class, wwe.a);
        l64Var.a(inf.class, iye.a);
        l64Var.a(hmf.class, sve.a);
        l64Var.a(dlf.class, kte.a);
        l64Var.a(flf.class, qte.a);
        l64Var.a(blf.class, fte.a);
        l64Var.a(ilf.class, wte.a);
        l64Var.a(ipf.class, d1f.a);
        l64Var.a(gpf.class, o0f.a);
        l64Var.a(f3e.class, sde.a);
        l64Var.a(hwf.class, rhf.a);
        l64Var.a(kwf.class, xhf.a);
        l64Var.a(iwf.class, uhf.a);
        l64Var.a(rif.class, tne.a);
        l64Var.a(okf.class, sre.a);
        l64Var.a(lkf.class, mre.a);
        l64Var.a(jkf.class, hre.a);
        l64Var.a(irf.class, w6f.a);
        l64Var.a(lrf.class, g7f.a);
        l64Var.a(krf.class, c7f.a);
        l64Var.a(x5e.class, cge.a);
        l64Var.a(r5e.class, jge.a);
        l64Var.a(qrf.class, u7f.a);
        l64Var.a(urf.class, k8f.a);
        l64Var.a(rrf.class, a8f.a);
        l64Var.a(trf.class, g8f.a);
        l64Var.a(j7e.class, vge.a);
        l64Var.a(f7e.class, bhe.a);
        l64Var.a(jvf.class, qgf.a);
        l64Var.a(ivf.class, ngf.a);
        l64Var.a(ewf.class, khf.a);
        l64Var.a(fwf.class, ohf.a);
        l64Var.a(rsf.class, w9f.a);
        l64Var.a(xsf.class, kaf.a);
        l64Var.a(usf.class, aaf.a);
        l64Var.a(vsf.class, eaf.a);
        l64Var.a(xmf.class, jxe.a);
        l64Var.a(l8e.class, nie.a);
        l64Var.a(g8e.class, tie.a);
        l64Var.a(vmf.class, dxe.a);
        l64Var.a(mmf.class, nwe.a);
        l64Var.a(wrf.class, p8f.a);
        l64Var.a(asf.class, a9f.a);
        l64Var.a(yrf.class, w8f.a);
        l64Var.a(v7e.class, ehe.a);
        l64Var.a(r7e.class, lhe.a);
        l64Var.a(tqf.class, q4f.a);
        l64Var.a(vqf.class, u4f.a);
        l64Var.a(wqf.class, y4f.a);
        l64Var.a(c5e.class, jfe.a);
        l64Var.a(w9.class, ofe.a);
        l64Var.a(eqf.class, b4f.a);
        l64Var.a(fqf.class, g4f.a);
        l64Var.a(sqf.class, m4f.a);
        l64Var.a(t4e.class, zee.a);
        l64Var.a(o4e.class, efe.a);
        l64Var.a(yqf.class, d5f.a);
        l64Var.a(zqf.class, f5f.a);
        l64Var.a(brf.class, j5f.a);
        l64Var.a(crf.class, m5f.a);
        l64Var.a(m5e.class, sfe.a);
        l64Var.a(oy5.class, xfe.a);
        l64Var.a(fvf.class, egf.a);
        l64Var.a(evf.class, ggf.a);
        l64Var.a(onf.class, yye.a);
        l64Var.a(tnf.class, ize.a);
        l64Var.a(qnf.class, dze.a);
        l64Var.a(vnf.class, mze.a);
        l64Var.a(wtf.class, mdf.a);
        l64Var.a(ytf.class, sdf.a);
        l64Var.a(uae.class, vle.a);
        l64Var.a(nae.class, zle.a);
        l64Var.a(kvf.class, ugf.a);
        l64Var.a(qtf.class, vcf.a);
        l64Var.a(stf.class, adf.a);
        l64Var.a(hae.class, kle.a);
        l64Var.a(aae.class, ole.a);
        l64Var.a(gvf.class, jgf.a);
        l64Var.a(cqf.class, l2f.a);
        l64Var.a(bqf.class, w3f.a);
        l64Var.a(wpf.class, k3f.a);
        l64Var.a(vpf.class, e3f.a);
        l64Var.a(ypf.class, n3f.a);
        l64Var.a(zpf.class, s3f.a);
        l64Var.a(upf.class, a3f.a);
        l64Var.a(ppf.class, g2f.a);
        l64Var.a(spf.class, w2f.a);
        l64Var.a(rpf.class, r2f.a);
        l64Var.a(frf.class, o6f.a);
        l64Var.a(rlf.class, que.a);
        l64Var.a(erf.class, g6f.a);
        l64Var.a(hrf.class, r6f.a);
        l64Var.a(olf.class, mue.a);
        l64Var.a(ulf.class, vue.a);
        l64Var.a(cvf.class, vff.a);
        l64Var.a(auf.class, wdf.a);
        l64Var.a(qvf.class, ehf.a);
        l64Var.a(ouf.class, fef.a);
        l64Var.a(luf.class, zdf.a);
        l64Var.a(nvf.class, ygf.a);
        l64Var.a(vbe.class, dme.a);
        l64Var.a(lbe.class, kme.a);
        l64Var.a(ovf.class, ahf.a);
        l64Var.a(mlf.class, cue.a);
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
    public final Object B(lm4 lm4Var, oz2 oz2Var) {
        ix5 ix5Var;
        int i;
        lm4 lm4Var2;
        ?? r8;
        if (oz2Var instanceof ix5) {
            ix5Var = (ix5) oz2Var;
            int i2 = ix5Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ix5Var.d = i2 - TLObject.FLAG_31;
                Object obj = ix5Var.b;
                i = ix5Var.d;
                String str = "";
                j03 j03Var = j03.a;
                if (i != 0) {
                    icf.b(obj);
                    km4 km4Var = (km4) lm4Var;
                    Task f2 = km4Var.f();
                    try {
                        f2.getClass();
                        ix5Var.a = km4Var;
                        ix5Var.d = 1;
                        Object a = oef.a(f2, ix5Var);
                        if (a != j03Var) {
                            lm4Var = km4Var;
                            obj = a;
                        }
                    } catch (Exception e2) {
                        lm4Var = km4Var;
                        e = e2;
                        Log.w("FirebaseSessions", "Error getting authentication token.", e);
                        lm4Var2 = lm4Var;
                        r8 = "";
                        Task e3 = ((km4) lm4Var2).e();
                        e3.getClass();
                        ix5Var.a = r8;
                        ix5Var.d = 2;
                        obj = oef.a(e3, ix5Var);
                        lm4Var = r8;
                    }
                    return j03Var;
                }
                if (i != 1) {
                    if (i != 2) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ?? r82 = (String) ix5Var.a;
                    icf.b(obj);
                    lm4Var = r82;
                    String str2 = (String) obj;
                    ?? r83 = lm4Var;
                    if (str2 != null) {
                        str = str2;
                        r83 = lm4Var;
                    }
                    return new jx5(str, r83);
                }
                lm4 lm4Var3 = (lm4) ix5Var.a;
                icf.b(obj);
                lm4Var = lm4Var3;
                String str3 = ((ib0) obj).a;
                str3.getClass();
                lm4 lm4Var4 = lm4Var;
                r8 = str3;
                lm4Var2 = lm4Var4;
                Task e32 = ((km4) lm4Var2).e();
                e32.getClass();
                ix5Var.a = r8;
                ix5Var.d = 2;
                obj = oef.a(e32, ix5Var);
                lm4Var = r8;
            }
        }
        ix5Var = new ix5(this, oz2Var);
        Object obj2 = ix5Var.b;
        i = ix5Var.d;
        String str4 = "";
        j03 j03Var2 = j03.a;
        if (i != 0) {
        }
        String str32 = ((ib0) obj2).a;
        str32.getClass();
        lm4 lm4Var42 = lm4Var;
        r8 = str32;
        lm4Var2 = lm4Var42;
        Task e322 = ((km4) lm4Var2).e();
        e322.getClass();
        ix5Var.a = r8;
        ix5Var.d = 2;
        obj2 = oef.a(e322, ix5Var);
        lm4Var = r8;
    }

    @Override // o22
    public final void E0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override // o22
    public final boolean I() {
        byte b2 = this.a;
        return false;
    }

    @Override // o22
    public final boolean I0() {
        byte b2 = this.a;
        return false;
    }

    @Override // ct2
    public final Object K(ko2 ko2Var) {
        switch (this.a) {
            case 3:
                return new j66((hpe) ko2Var.b(hpe.class), (m84) ko2Var.b(m84.class));
            default:
                return new ymd();
        }
    }

    @Override // o22
    public final void Q() {
        byte b2 = this.a;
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
    public final Object R(List list, ha3 ha3Var, oz2 oz2Var) {
        m93 m93Var;
        int i;
        List list2;
        Iterator it;
        mj9 mj9Var;
        Throwable th;
        if (oz2Var instanceof m93) {
            m93Var = (m93) oz2Var;
            int i2 = m93Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                m93Var.e = i2 - TLObject.FLAG_31;
                Object obj = m93Var.c;
                i = m93Var.e;
                Object obj2 = j03.a;
                if (i != 0) {
                    icf.b(obj);
                    ArrayList arrayList = new ArrayList();
                    o93 o93Var = new o93(list, arrayList, null);
                    m93Var.a = arrayList;
                    m93Var.e = 1;
                    if (ha3Var.a(o93Var, m93Var) != obj2) {
                        list2 = arrayList;
                    }
                    return obj2;
                }
                if (i != 1) {
                    if (i != 2) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = m93Var.b;
                    mj9Var = (mj9) m93Var.a;
                    try {
                        icf.b(obj);
                    } catch (Throwable th2) {
                        Object obj3 = mj9Var.a;
                        if (obj3 == null) {
                            mj9Var.a = th2;
                        } else {
                            aze.a((Throwable) obj3, th2);
                        }
                    }
                    while (it.hasNext()) {
                        aw4 aw4Var = (aw4) it.next();
                        m93Var.a = mj9Var;
                        m93Var.b = it;
                        m93Var.e = 2;
                        if (aw4Var.invoke(m93Var) == obj2) {
                            return obj2;
                        }
                    }
                    th = (Throwable) mj9Var.a;
                    if (th == null) {
                        return emc.a;
                    }
                    throw th;
                }
                list2 = (List) m93Var.a;
                icf.b(obj);
                mj9 mj9Var2 = new mj9();
                it = list2.iterator();
                mj9Var = mj9Var2;
                while (it.hasNext()) {
                }
                th = (Throwable) mj9Var.a;
                if (th == null) {
                }
            }
        }
        m93Var = new m93(this, oz2Var);
        Object obj4 = m93Var.c;
        i = m93Var.e;
        Object obj22 = j03.a;
        if (i != 0) {
        }
        mj9 mj9Var22 = new mj9();
        it = list2.iterator();
        mj9Var = mj9Var22;
        while (it.hasNext()) {
        }
        th = (Throwable) mj9Var.a;
        if (th == null) {
        }
    }

    @Override // o22
    public final void T() {
        byte b2 = this.a;
    }

    @Override // l40
    public final void a(String str) {
        if (l21.a) {
            zf4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override // z84
    public final Map c(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // rja
    public final Object d() {
        return e;
    }

    @Override // z84
    public final y84 f() {
        throw new IllegalStateException();
    }

    @Override // drb
    public final boolean g(is4 is4Var) {
        return false;
    }

    @Override // w79
    public final Object get() {
        return q4c.a;
    }

    @Override // rja
    public final void h(Object obj, llc llcVar) {
        byte[] bytes = q36.d.b(pka.Companion.serializer(), (pka) obj).getBytes(tl1.a);
        bytes.getClass();
        llcVar.a.write(bytes);
    }

    @Override // z84
    public final uv4 i(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // z84
    public final byte[] j() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // o22
    public final void j0(Object obj) {
        byte b2 = this.a;
    }

    @Override // z84
    public final void k(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // rja
    public final Object m(FileInputStream fileInputStream) {
        try {
            q36 q36Var = q36.d;
            String str = new String(k9e.b(fileInputStream), tl1.a);
            eyf eyfVar = q36Var.b;
            return (pka) q36Var.a(pka.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new n03("Cannot parse session configs", e2);
        }
    }

    @Override // o22
    public final void m0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override // drb
    public final frb n(is4 is4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // z84
    public final byte[] o(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // l40
    public final void q(String str, Throwable th) {
        zf4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override // o22
    public final void s(p1 p1Var) {
        byte b2 = this.a;
        p1Var.run();
    }

    @Override // z84
    public final void t(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // z84
    public final x84 u(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override // o22
    public final void u0(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override // z84
    public final int w() {
        return 1;
    }

    @Override // drb
    public final int y(is4 is4Var) {
        return 1;
    }

    @Override // z84
    public final boolean z(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // nre
    public final xte zzb(Class cls) {
        if (!gle.class.isAssignableFrom(cls)) {
            vi6.i("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (xte) gle.h(cls.asSubclass(gle.class)).d(3);
        } catch (Exception e2) {
            gic.h("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    @Override // nre
    public final boolean zzc(Class cls) {
        return gle.class.isAssignableFrom(cls);
    }

    private final void J() {
    }

    private final void L() {
    }

    private final void O() {
    }

    private final void P() {
    }

    @Override // l59
    public final void D() {
    }

    @Override // ytc
    public final void onFirstFrameRendered() {
    }

    @Override // ytc
    public final void r() {
    }

    @Override // z84
    public final void release() {
    }

    @Override // ytc
    public final void v() {
    }

    private final void F(TLRPC.User user) {
    }

    private final void G(TLRPC.User user) {
    }

    private final void M(Object obj) {
    }

    private final void N(Object obj) {
    }

    @Override // ytc
    public final void b(buc bucVar) {
    }

    @Override // z84
    public final void l(byte[] bArr) {
    }

    @Override // z84
    public final void p(d65 d65Var) {
    }

    @Override // l59
    public final void e(int i, Serializable serializable) {
    }

    @Override // z84
    public final void x(byte[] bArr, vq8 vq8Var) {
    }

    private final void S(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void U(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void C(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void E(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
