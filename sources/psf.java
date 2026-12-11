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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class psf implements kga, ss2, yle, l40, fz2, l84, t49, v22, l29, zmb, moc {
    public static psf b;
    public final /* synthetic */ byte a;
    public static final psf c = new psf(1);
    public static final psf d = new psf(2);
    public static final dha e = new dha(null, null, null, null, null);
    public static final /* synthetic */ psf f = new psf(3);
    public static final psf h = new psf(4);
    public static final psf n = new psf(5);
    public static final psf r = new psf(6);
    public static final psf s = new psf(7);
    public static final psf w = new psf(8);
    public static final psf x = new psf(9);
    public static final psf y = new psf(10);
    public static final psf E = new psf(11);
    public static final psf F = new psf(12);

    public /* synthetic */ psf(byte b2) {
        this.a = b2;
    }

    public static pd6 I(dh9 dh9Var) {
        zt5 listIterator = dh9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((my6) listIterator.next()).b == null) {
                return jwe.b(new UnsupportedOperationException());
            }
        }
        return jwe.c(dh9Var);
    }

    public static synchronized void S() {
        synchronized (psf.class) {
            if (b == null) {
                b = new psf((byte) 0);
            }
        }
    }

    @Override // zmb
    public final int A(sr4 sr4Var) {
        return 1;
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
    public final Object C(bm4 bm4Var, ez2 ez2Var) {
        yv5 yv5Var;
        int i;
        bm4 bm4Var2;
        ?? r8;
        if (ez2Var instanceof yv5) {
            yv5Var = (yv5) ez2Var;
            int i2 = yv5Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                yv5Var.d = i2 - TLObject.FLAG_31;
                Object obj = yv5Var.b;
                i = yv5Var.d;
                String str = "";
                zz2 zz2Var = zz2.a;
                if (i != 0) {
                    w6f.b(obj);
                    am4 am4Var = (am4) bm4Var;
                    Task f2 = am4Var.f();
                    try {
                        f2.getClass();
                        yv5Var.a = am4Var;
                        yv5Var.d = 1;
                        Object a = a9f.a(f2, yv5Var);
                        if (a != zz2Var) {
                            bm4Var = am4Var;
                            obj = a;
                        }
                    } catch (Exception e2) {
                        bm4Var = am4Var;
                        e = e2;
                        Log.w("FirebaseSessions", "Error getting authentication token.", e);
                        bm4Var2 = bm4Var;
                        r8 = "";
                        Task e3 = ((am4) bm4Var2).e();
                        e3.getClass();
                        yv5Var.a = r8;
                        yv5Var.d = 2;
                        obj = a9f.a(e3, yv5Var);
                        bm4Var = r8;
                    }
                    return zz2Var;
                }
                if (i != 1) {
                    if (i != 2) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ?? r82 = (String) yv5Var.a;
                    w6f.b(obj);
                    bm4Var = r82;
                    String str2 = (String) obj;
                    ?? r83 = bm4Var;
                    if (str2 != null) {
                        str = str2;
                        r83 = bm4Var;
                    }
                    return new zv5(str, r83);
                }
                bm4 bm4Var3 = (bm4) yv5Var.a;
                w6f.b(obj);
                bm4Var = bm4Var3;
                String str3 = ((hb0) obj).a;
                str3.getClass();
                bm4 bm4Var4 = bm4Var;
                r8 = str3;
                bm4Var2 = bm4Var4;
                Task e32 = ((am4) bm4Var2).e();
                e32.getClass();
                yv5Var.a = r8;
                yv5Var.d = 2;
                obj = a9f.a(e32, yv5Var);
                bm4Var = r8;
            }
        }
        yv5Var = new yv5(this, ez2Var);
        Object obj2 = yv5Var.b;
        i = yv5Var.d;
        String str4 = "";
        zz2 zz2Var2 = zz2.a;
        if (i != 0) {
        }
        String str32 = ((hb0) obj2).a;
        str32.getClass();
        bm4 bm4Var42 = bm4Var;
        r8 = str32;
        bm4Var2 = bm4Var42;
        Task e322 = ((am4) bm4Var2).e();
        e322.getClass();
        yv5Var.a = r8;
        yv5Var.d = 2;
        obj2 = a9f.a(e322, yv5Var);
        bm4Var = r8;
    }

    @Override // v22
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override // v22
    public final boolean E0() {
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
    public final Object P(List list, y93 y93Var, ez2 ez2Var) {
        d93 d93Var;
        int i;
        List list2;
        Iterator it;
        jg9 jg9Var;
        Throwable th;
        if (ez2Var instanceof d93) {
            d93Var = (d93) ez2Var;
            int i2 = d93Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                d93Var.e = i2 - TLObject.FLAG_31;
                Object obj = d93Var.c;
                i = d93Var.e;
                Object obj2 = zz2.a;
                if (i != 0) {
                    w6f.b(obj);
                    ArrayList arrayList = new ArrayList();
                    f93 f93Var = new f93(list, arrayList, null);
                    d93Var.a = arrayList;
                    d93Var.e = 1;
                    if (y93Var.a(f93Var, d93Var) != obj2) {
                        list2 = arrayList;
                    }
                    return obj2;
                }
                if (i != 1) {
                    if (i != 2) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = d93Var.b;
                    jg9Var = (jg9) d93Var.a;
                    try {
                        w6f.b(obj);
                    } catch (Throwable th2) {
                        Object obj3 = jg9Var.a;
                        if (obj3 == null) {
                            jg9Var.a = th2;
                        } else {
                            mte.a((Throwable) obj3, th2);
                        }
                    }
                    while (it.hasNext()) {
                        dv4 dv4Var = (dv4) it.next();
                        d93Var.a = jg9Var;
                        d93Var.b = it;
                        d93Var.e = 2;
                        if (dv4Var.invoke(d93Var) == obj2) {
                            return obj2;
                        }
                    }
                    th = (Throwable) jg9Var.a;
                    if (th == null) {
                        return mhc.a;
                    }
                    throw th;
                }
                list2 = (List) d93Var.a;
                w6f.b(obj);
                jg9 jg9Var2 = new jg9();
                it = list2.iterator();
                jg9Var = jg9Var2;
                while (it.hasNext()) {
                }
                th = (Throwable) jg9Var.a;
                if (th == null) {
                }
            }
        }
        d93Var = new d93(this, ez2Var);
        Object obj4 = d93Var.c;
        i = d93Var.e;
        Object obj22 = zz2.a;
        if (i != 0) {
        }
        jg9 jg9Var22 = new jg9();
        it = list2.iterator();
        jg9Var = jg9Var22;
        while (it.hasNext()) {
        }
        th = (Throwable) jg9Var.a;
        if (th == null) {
        }
    }

    @Override // l40
    public final void a(String str) {
        if (o21.a) {
            lf4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override // v22
    public final void a0() {
        byte b2 = this.a;
    }

    @Override // l84
    public final Map c(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // kga
    public final Object d() {
        return e;
    }

    @Override // ss2
    public final Object d0(ao2 ao2Var) {
        switch (this.a) {
            case 3:
                return new w46((sje) ao2Var.a(sje.class), (y74) ao2Var.a(y74.class));
            default:
                return new jhd();
        }
    }

    @Override // l84
    public final k84 e() {
        throw new IllegalStateException();
    }

    @Override // l84
    public final wu4 f(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // l84
    public final byte[] g() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // u49
    public final Object get() {
        return b0c.a;
    }

    @Override // v22
    public final void h0() {
        byte b2 = this.a;
    }

    @Override // l84
    public final void i(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // zmb
    public final boolean j(sr4 sr4Var) {
        return false;
    }

    @Override // v22
    public final void m(p1 p1Var) {
        byte b2 = this.a;
        p1Var.run();
    }

    @Override // l84
    public final byte[] n(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // kga
    public final void o(Object obj, tgc tgcVar) {
        byte[] bytes = e26.d.b(dha.Companion.serializer(), (dha) obj).getBytes(tl1.a);
        bytes.getClass();
        tgcVar.a.write(bytes);
    }

    @Override // v22
    public final void o0(Object obj) {
        byte b2 = this.a;
    }

    @Override // l84
    public final void p(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // l84
    public final j84 q(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override // l40
    public final void r(String str, Throwable th) {
        lf4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override // kga
    public final Object s(FileInputStream fileInputStream) {
        try {
            e26 e26Var = e26.d;
            String str = new String(a4e.b(fileInputStream), tl1.a);
            psf psfVar = e26Var.b;
            return (dha) e26Var.a(dha.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new d03("Cannot parse session configs", e2);
        }
    }

    @Override // l84
    public final int t() {
        return 1;
    }

    @Override // zmb
    public final bnb v(sr4 sr4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // v22
    public final boolean w() {
        byte b2 = this.a;
        return false;
    }

    @Override // l84
    public final boolean x(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    public final void y(w54 w54Var) {
        w54Var.a(fjf.class, cue.a);
        w54Var.a(oqf.class, tbf.a);
        w54Var.a(ijf.class, fue.a);
        w54Var.a(pjf.class, rue.a);
        w54Var.a(kjf.class, lue.a);
        w54Var.a(njf.class, vue.a);
        w54Var.a(jff.class, xme.a);
        w54Var.a(gff.class, sme.a);
        w54Var.a(phf.class, ase.a);
        w54Var.a(mpf.class, k9f.a);
        w54Var.a(eff.class, mme.a);
        w54Var.a(cff.class, hme.a);
        w54Var.a(zlf.class, x1f.a);
        w54Var.a(srf.class, qqe.a);
        w54Var.a(ehf.class, cre.a);
        w54Var.a(wgf.class, kqe.a);
        w54Var.a(amf.class, c2f.a);
        w54Var.a(jpf.class, x8f.a);
        w54Var.a(kpf.class, b9f.a);
        w54Var.a(hpf.class, t8f.a);
        w54Var.a(yjf.class, iwe.a);
        w54Var.a(qrf.class, jie.a);
        w54Var.a(zjf.class, mwe.a);
        w54Var.a(nmf.class, q3f.a);
        w54Var.a(cnf.class, a4f.a);
        w54Var.a(qmf.class, x3f.a);
        w54Var.a(pmf.class, u3f.a);
        w54Var.a(pnf.class, a6f.a);
        w54Var.a(rnf.class, f6f.a);
        w54Var.a(unf.class, m6f.a);
        w54Var.a(snf.class, h6f.a);
        w54Var.a(xjf.class, ewe.a);
        w54Var.a(vnf.class, s6f.a);
        w54Var.a(xnf.class, u6f.a);
        w54Var.a(ynf.class, y6f.a);
        w54Var.a(aof.class, d7f.a);
        w54Var.a(gof.class, q7f.a);
        w54Var.a(eof.class, t7f.a);
        w54Var.a(onf.class, z4f.a);
        w54Var.a(whf.class, zse.a);
        w54Var.a(lnf.class, j5f.a);
        w54Var.a(jnf.class, d5f.a);
        w54Var.a(mnf.class, w5f.a);
        w54Var.a(lpf.class, f9f.a);
        w54Var.a(xqf.class, ocf.a);
        w54Var.a(cef.class, zje.a);
        w54Var.a(wdf.class, cje.a);
        w54Var.a(hdf.class, uie.a);
        w54Var.a(aef.class, hje.a);
        w54Var.a(hef.class, mke.a);
        w54Var.a(eef.class, gke.a);
        w54Var.a(jef.class, ske.a);
        w54Var.a(mef.class, yke.a);
        w54Var.a(oef.class, dle.a);
        w54Var.a(qef.class, kle.a);
        w54Var.a(sef.class, ole.a);
        w54Var.a(m7e.class, nhe.a);
        w54Var.a(z7e.class, zhe.a);
        w54Var.a(s7e.class, uhe.a);
        w54Var.a(pef.class, pse.a);
        w54Var.a(lff.class, dne.a);
        w54Var.a(byd.class, i8e.a);
        w54Var.a(vxd.class, n8e.a);
        w54Var.a(rgf.class, mpe.a);
        w54Var.a(kyd.class, t8e.a);
        w54Var.a(gyd.class, y8e.a);
        w54Var.a(k1e.class, yae.a);
        w54Var.a(m0e.class, bbe.a);
        w54Var.a(vyd.class, c9e.a);
        w54Var.a(pyd.class, h9e.a);
        w54Var.a(o2e.class, cce.a);
        w54Var.a(l2e.class, rce.a);
        w54Var.a(l3e.class, nde.a);
        w54Var.a(e3e.class, sde.a);
        w54Var.a(g7e.class, bhe.a);
        w54Var.a(o6e.class, hhe.a);
        w54Var.a(x3e.class, yde.a);
        w54Var.a(r3e.class, eee.a);
        w54Var.a(i4e.class, jee.a);
        w54Var.a(b4e.class, qfe.a);
        w54Var.a(irf.class, t9f.a);
        w54Var.a(zqf.class, ine.a);
        w54Var.a(erf.class, yve.a);
        w54Var.a(drf.class, rve.a);
        w54Var.a(brf.class, uqe.a);
        w54Var.a(hrf.class, r9f.a);
        w54Var.a(frf.class, p9f.a);
        w54Var.a(jrf.class, eaf.a);
        w54Var.a(crf.class, gse.a);
        w54Var.a(prf.class, vcf.a);
        w54Var.a(nrf.class, zcf.a);
        w54Var.a(lrf.class, rcf.a);
        w54Var.a(opf.class, jaf.a);
        w54Var.a(rhf.class, lse.a);
        w54Var.a(yhf.class, ete.a);
        w54Var.a(gdf.class, oie.a);
        w54Var.a(fhf.class, hre.a);
        w54Var.a(uhf.class, tse.a);
        w54Var.a(tgf.class, dqe.a);
        w54Var.a(lee.class, vne.a);
        w54Var.a(rff.class, boe.a);
        w54Var.a(nff.class, qne.a);
        w54Var.a(uff.class, hoe.a);
        w54Var.a(ujf.class, ove.a);
        w54Var.a(sjf.class, zue.a);
        w54Var.a(pxd.class, e8e.a);
        w54Var.a(sqf.class, dcf.a);
        w54Var.a(vqf.class, jcf.a);
        w54Var.a(tqf.class, gcf.a);
        w54Var.a(ddf.class, eie.a);
        w54Var.a(aff.class, dme.a);
        w54Var.a(xef.class, xle.a);
        w54Var.a(vef.class, sle.a);
        w54Var.a(ulf.class, h1f.a);
        w54Var.a(xlf.class, r1f.a);
        w54Var.a(wlf.class, n1f.a);
        w54Var.a(h0e.class, nae.a);
        w54Var.a(b0e.class, uae.a);
        w54Var.a(cmf.class, f2f.a);
        w54Var.a(gmf.class, v2f.a);
        w54Var.a(dmf.class, l2f.a);
        w54Var.a(fmf.class, r2f.a);
        w54Var.a(v1e.class, gbe.a);
        w54Var.a(q1e.class, mbe.a);
        w54Var.a(upf.class, cbf.a);
        w54Var.a(tpf.class, zaf.a);
        w54Var.a(pqf.class, wbf.a);
        w54Var.a(qqf.class, acf.a);
        w54Var.a(dnf.class, h4f.a);
        w54Var.a(inf.class, v4f.a);
        w54Var.a(fnf.class, l4f.a);
        w54Var.a(gnf.class, p4f.a);
        w54Var.a(jhf.class, ure.a);
        w54Var.a(x2e.class, yce.a);
        w54Var.a(s2e.class, ede.a);
        w54Var.a(hhf.class, ore.a);
        w54Var.a(ygf.class, yqe.a);
        w54Var.a(imf.class, a3f.a);
        w54Var.a(mmf.class, l3f.a);
        w54Var.a(kmf.class, h3f.a);
        w54Var.a(h2e.class, pbe.a);
        w54Var.a(d2e.class, wbe.a);
        w54Var.a(flf.class, bze.a);
        w54Var.a(hlf.class, fze.a);
        w54Var.a(ilf.class, jze.a);
        w54Var.a(x9.class, v9e.a);
        w54Var.a(izd.class, aae.a);
        w54Var.a(qkf.class, mye.a);
        w54Var.a(rkf.class, rye.a);
        w54Var.a(elf.class, xye.a);
        w54Var.a(dzd.class, l9e.a);
        w54Var.a(yyd.class, q9e.a);
        w54Var.a(klf.class, oze.a);
        w54Var.a(llf.class, qze.a);
        w54Var.a(nlf.class, uze.a);
        w54Var.a(olf.class, xze.a);
        w54Var.a(wzd.class, eae.a);
        w54Var.a(rzd.class, jae.a);
        w54Var.a(qpf.class, paf.a);
        w54Var.a(ppf.class, saf.a);
        w54Var.a(aif.class, jte.a);
        w54Var.a(fif.class, tte.a);
        w54Var.a(cif.class, ote.a);
        w54Var.a(hif.class, xte.a);
        w54Var.a(hof.class, x7f.a);
        w54Var.a(jof.class, d8f.a);
        w54Var.a(g5e.class, gge.a);
        w54Var.a(z4e.class, kge.a);
        w54Var.a(vpf.class, gbf.a);
        w54Var.a(bof.class, g7f.a);
        w54Var.a(dof.class, l7f.a);
        w54Var.a(t4e.class, vfe.a);
        w54Var.a(m4e.class, zfe.a);
        w54Var.a(rpf.class, vaf.a);
        w54Var.a(okf.class, wwe.a);
        w54Var.a(nkf.class, hye.a);
        w54Var.a(ikf.class, vxe.a);
        w54Var.a(hkf.class, pxe.a);
        w54Var.a(kkf.class, yxe.a);
        w54Var.a(lkf.class, dye.a);
        w54Var.a(gkf.class, lxe.a);
        w54Var.a(bkf.class, rwe.a);
        w54Var.a(ekf.class, hxe.a);
        w54Var.a(dkf.class, cxe.a);
        w54Var.a(rlf.class, z0f.a);
        w54Var.a(dgf.class, bpe.a);
        w54Var.a(qlf.class, r0f.a);
        w54Var.a(tlf.class, c1f.a);
        w54Var.a(agf.class, xoe.a);
        w54Var.a(ggf.class, gpe.a);
        w54Var.a(npf.class, gaf.a);
        w54Var.a(lof.class, h8f.a);
        w54Var.a(bqf.class, qbf.a);
        w54Var.a(zof.class, q8f.a);
        w54Var.a(wof.class, l8f.a);
        w54Var.a(ypf.class, kbf.a);
        w54Var.a(h6e.class, oge.a);
        w54Var.a(x5e.class, vge.a);
        w54Var.a(zpf.class, nbf.a);
        w54Var.a(yff.class, noe.a);
    }

    @Override // v22
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override // v22
    public final void z0(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override // yle
    public final ioe zzb(Class cls) {
        if (!rfe.class.isAssignableFrom(cls)) {
            ih6.i("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (ioe) rfe.h(cls.asSubclass(rfe.class)).d(3);
        } catch (Exception e2) {
            odc.g("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    @Override // yle
    public final boolean zzc(Class cls) {
        return rfe.class.isAssignableFrom(cls);
    }

    private final void J() {
    }

    private final void K() {
    }

    private final void N() {
    }

    private final void O() {
    }

    @Override // moc
    public final void B() {
    }

    @Override // l29
    public final void H() {
    }

    @Override // moc
    public final void onFirstFrameRendered() {
    }

    @Override // l84
    public final void release() {
    }

    @Override // moc
    public final void z() {
    }

    private final void F(TLRPC.User user) {
    }

    private final void G(TLRPC.User user) {
    }

    private final void L(Object obj) {
    }

    private final void M(Object obj) {
    }

    @Override // moc
    public final void b(poc pocVar) {
    }

    @Override // l84
    public final void k(byte[] bArr) {
    }

    @Override // l84
    public final void l(xhd xhdVar) {
    }

    @Override // l29
    public final void h(int i, Serializable serializable) {
    }

    @Override // l84
    public final void u(byte[] bArr, zn8 zn8Var) {
    }

    private final void Q(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void R(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void D(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void E(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
