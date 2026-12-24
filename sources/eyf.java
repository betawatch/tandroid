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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
        l64Var.a(uof.class, rze.a);
        l64Var.a(dwf.class, ihf.a);
        l64Var.a(xof.class, uze.a);
        l64Var.a(epf.class, g0f.a);
        l64Var.a(zof.class, a0f.a);
        l64Var.a(cpf.class, k0f.a);
        l64Var.a(ykf.class, mse.a);
        l64Var.a(vkf.class, hse.a);
        l64Var.a(enf.class, pxe.a);
        l64Var.a(bvf.class, aff.a);
        l64Var.a(tkf.class, bse.a);
        l64Var.a(rkf.class, wre.a);
        l64Var.a(orf.class, n7f.a);
        l64Var.a(hxf.class, fwe.a);
        l64Var.a(tmf.class, rwe.a);
        l64Var.a(lmf.class, zve.a);
        l64Var.a(prf.class, s7f.a);
        l64Var.a(yuf.class, mef.a);
        l64Var.a(zuf.class, ref.a);
        l64Var.a(wuf.class, jef.a);
        l64Var.a(npf.class, x1f.a);
        l64Var.a(fxf.class, yne.a);
        l64Var.a(opf.class, b2f.a);
        l64Var.a(csf.class, g9f.a);
        l64Var.a(rsf.class, q9f.a);
        l64Var.a(fsf.class, n9f.a);
        l64Var.a(esf.class, k9f.a);
        l64Var.a(etf.class, qbf.a);
        l64Var.a(gtf.class, vbf.a);
        l64Var.a(jtf.class, ccf.a);
        l64Var.a(htf.class, xbf.a);
        l64Var.a(mpf.class, t1f.a);
        l64Var.a(ktf.class, icf.a);
        l64Var.a(mtf.class, kcf.a);
        l64Var.a(ntf.class, ocf.a);
        l64Var.a(ptf.class, tcf.a);
        l64Var.a(vtf.class, fdf.a);
        l64Var.a(ttf.class, jdf.a);
        l64Var.a(dtf.class, paf.a);
        l64Var.a(lnf.class, oye.a);
        l64Var.a(atf.class, zaf.a);
        l64Var.a(ysf.class, taf.a);
        l64Var.a(btf.class, mbf.a);
        l64Var.a(avf.class, vef.a);
        l64Var.a(mwf.class, dif.a);
        l64Var.a(rjf.class, ope.a);
        l64Var.a(ljf.class, roe.a);
        l64Var.a(wif.class, joe.a);
        l64Var.a(pjf.class, woe.a);
        l64Var.a(wjf.class, bqe.a);
        l64Var.a(tjf.class, vpe.a);
        l64Var.a(yjf.class, hqe.a);
        l64Var.a(bkf.class, nqe.a);
        l64Var.a(dkf.class, sqe.a);
        l64Var.a(fkf.class, zqe.a);
        l64Var.a(hkf.class, dre.a);
        l64Var.a(ade.class, cne.a);
        l64Var.a(nde.class, one.a);
        l64Var.a(gde.class, jne.a);
        l64Var.a(hnf.class, eye.a);
        l64Var.a(alf.class, sse.a);
        l64Var.a(r3e.class, wde.a);
        l64Var.a(l3e.class, bee.a);
        l64Var.a(gmf.class, bve.a);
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
        l64Var.a(xwf.class, jff.a);
        l64Var.a(owf.class, xse.a);
        l64Var.a(twf.class, n1f.a);
        l64Var.a(swf.class, g1f.a);
        l64Var.a(qwf.class, jwe.a);
        l64Var.a(wwf.class, hff.a);
        l64Var.a(uwf.class, fff.a);
        l64Var.a(ywf.class, uff.a);
        l64Var.a(rwf.class, vxe.a);
        l64Var.a(exf.class, kif.a);
        l64Var.a(cxf.class, oif.a);
        l64Var.a(axf.class, gif.a);
        l64Var.a(dvf.class, zff.a);
        l64Var.a(ekf.class, aye.a);
        l64Var.a(nnf.class, tye.a);
        l64Var.a(vif.class, doe.a);
        l64Var.a(umf.class, wwe.a);
        l64Var.a(jnf.class, iye.a);
        l64Var.a(imf.class, sve.a);
        l64Var.a(elf.class, kte.a);
        l64Var.a(glf.class, qte.a);
        l64Var.a(clf.class, fte.a);
        l64Var.a(jlf.class, wte.a);
        l64Var.a(jpf.class, d1f.a);
        l64Var.a(hpf.class, o0f.a);
        l64Var.a(f3e.class, sde.a);
        l64Var.a(hwf.class, shf.a);
        l64Var.a(kwf.class, yhf.a);
        l64Var.a(iwf.class, vhf.a);
        l64Var.a(sif.class, tne.a);
        l64Var.a(pkf.class, sre.a);
        l64Var.a(mkf.class, mre.a);
        l64Var.a(kkf.class, hre.a);
        l64Var.a(jrf.class, x6f.a);
        l64Var.a(mrf.class, h7f.a);
        l64Var.a(lrf.class, d7f.a);
        l64Var.a(x5e.class, cge.a);
        l64Var.a(r5e.class, jge.a);
        l64Var.a(rrf.class, v7f.a);
        l64Var.a(vrf.class, l8f.a);
        l64Var.a(srf.class, b8f.a);
        l64Var.a(urf.class, h8f.a);
        l64Var.a(j7e.class, vge.a);
        l64Var.a(f7e.class, bhe.a);
        l64Var.a(jvf.class, rgf.a);
        l64Var.a(ivf.class, ogf.a);
        l64Var.a(ewf.class, lhf.a);
        l64Var.a(fwf.class, phf.a);
        l64Var.a(ssf.class, x9f.a);
        l64Var.a(xsf.class, laf.a);
        l64Var.a(usf.class, baf.a);
        l64Var.a(vsf.class, faf.a);
        l64Var.a(ymf.class, jxe.a);
        l64Var.a(l8e.class, nie.a);
        l64Var.a(g8e.class, tie.a);
        l64Var.a(wmf.class, dxe.a);
        l64Var.a(nmf.class, nwe.a);
        l64Var.a(xrf.class, q8f.a);
        l64Var.a(bsf.class, b9f.a);
        l64Var.a(zrf.class, x8f.a);
        l64Var.a(v7e.class, ehe.a);
        l64Var.a(r7e.class, lhe.a);
        l64Var.a(uqf.class, r4f.a);
        l64Var.a(wqf.class, v4f.a);
        l64Var.a(xqf.class, z4f.a);
        l64Var.a(c5e.class, jfe.a);
        l64Var.a(w9.class, ofe.a);
        l64Var.a(fqf.class, c4f.a);
        l64Var.a(gqf.class, h4f.a);
        l64Var.a(tqf.class, n4f.a);
        l64Var.a(t4e.class, zee.a);
        l64Var.a(o4e.class, efe.a);
        l64Var.a(zqf.class, e5f.a);
        l64Var.a(arf.class, g5f.a);
        l64Var.a(crf.class, k5f.a);
        l64Var.a(drf.class, n5f.a);
        l64Var.a(m5e.class, sfe.a);
        l64Var.a(oy5.class, xfe.a);
        l64Var.a(fvf.class, fgf.a);
        l64Var.a(evf.class, hgf.a);
        l64Var.a(pnf.class, yye.a);
        l64Var.a(unf.class, ize.a);
        l64Var.a(rnf.class, dze.a);
        l64Var.a(wnf.class, mze.a);
        l64Var.a(wtf.class, ndf.a);
        l64Var.a(ytf.class, tdf.a);
        l64Var.a(uae.class, vle.a);
        l64Var.a(nae.class, zle.a);
        l64Var.a(kvf.class, vgf.a);
        l64Var.a(qtf.class, wcf.a);
        l64Var.a(stf.class, bdf.a);
        l64Var.a(hae.class, kle.a);
        l64Var.a(aae.class, ole.a);
        l64Var.a(gvf.class, kgf.a);
        l64Var.a(dqf.class, l2f.a);
        l64Var.a(cqf.class, x3f.a);
        l64Var.a(xpf.class, k3f.a);
        l64Var.a(wpf.class, e3f.a);
        l64Var.a(zpf.class, n3f.a);
        l64Var.a(aqf.class, s3f.a);
        l64Var.a(vpf.class, a3f.a);
        l64Var.a(qpf.class, g2f.a);
        l64Var.a(tpf.class, w2f.a);
        l64Var.a(spf.class, r2f.a);
        l64Var.a(grf.class, p6f.a);
        l64Var.a(slf.class, que.a);
        l64Var.a(frf.class, h6f.a);
        l64Var.a(irf.class, s6f.a);
        l64Var.a(plf.class, mue.a);
        l64Var.a(vlf.class, vue.a);
        l64Var.a(cvf.class, wff.a);
        l64Var.a(auf.class, xdf.a);
        l64Var.a(qvf.class, fhf.a);
        l64Var.a(ouf.class, gef.a);
        l64Var.a(luf.class, aef.a);
        l64Var.a(nvf.class, zgf.a);
        l64Var.a(vbe.class, dme.a);
        l64Var.a(lbe.class, kme.a);
        l64Var.a(ovf.class, bhf.a);
        l64Var.a(nlf.class, cue.a);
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
                    jcf.b(obj);
                    km4 km4Var = (km4) lm4Var;
                    Task f2 = km4Var.f();
                    try {
                        f2.getClass();
                        ix5Var.a = km4Var;
                        ix5Var.d = 1;
                        Object a = pef.a(f2, ix5Var);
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
                        obj = pef.a(e3, ix5Var);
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
                    jcf.b(obj);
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
                jcf.b(obj);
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
                obj = pef.a(e32, ix5Var);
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
        obj2 = pef.a(e322, ix5Var);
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
                    jcf.b(obj);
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
                        jcf.b(obj);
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
                jcf.b(obj);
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
            xhc.h("Unable to get message info for ".concat(cls.getName()), e2);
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
