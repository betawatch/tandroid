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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class uuf implements tha, et2, doe, l40, sz2, c94, z59, v22, s39, uob, pqc {
    public static uuf b;
    public final /* synthetic */ byte a;
    public static final uuf c = new uuf(1);
    public static final uuf d = new uuf(2);
    public static final ria e = new ria(null, null, null, null, null);
    public static final /* synthetic */ uuf f = new uuf(3);
    public static final uuf h = new uuf(4);
    public static final uuf n = new uuf(5);
    public static final uuf r = new uuf(6);
    public static final uuf s = new uuf(7);
    public static final uuf w = new uuf(8);
    public static final uuf x = new uuf(9);
    public static final uuf y = new uuf(10);
    public static final uuf E = new uuf(11);
    public static final uuf F = new uuf(12);

    public /* synthetic */ uuf(byte b2) {
        this.a = b2;
    }

    public static oe6 I(ji9 ji9Var) {
        xu5 listIterator = ji9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((lz6) listIterator.next()).b == null) {
                return pye.b(new UnsupportedOperationException());
            }
        }
        return pye.c(ji9Var);
    }

    public static synchronized void S() {
        synchronized (uuf.class) {
            if (b == null) {
                b = new uuf((byte) 0);
            }
        }
    }

    @Override // v22
    public final void A(p1 p1Var) {
        byte b2 = this.a;
        p1Var.run();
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
    public final Object B(sm4 sm4Var, rz2 rz2Var) {
        ww5 ww5Var;
        int i;
        sm4 sm4Var2;
        ?? r8;
        if (rz2Var instanceof ww5) {
            ww5Var = (ww5) rz2Var;
            int i2 = ww5Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ww5Var.d = i2 - TLObject.FLAG_31;
                Object obj = ww5Var.b;
                i = ww5Var.d;
                String str = "";
                m03 m03Var = m03.a;
                if (i != 0) {
                    c9f.b(obj);
                    rm4 rm4Var = (rm4) sm4Var;
                    Task f2 = rm4Var.f();
                    try {
                        f2.getClass();
                        ww5Var.a = rm4Var;
                        ww5Var.d = 1;
                        Object a = ibf.a(f2, ww5Var);
                        if (a != m03Var) {
                            sm4Var = rm4Var;
                            obj = a;
                        }
                    } catch (Exception e2) {
                        sm4Var = rm4Var;
                        e = e2;
                        Log.w("FirebaseSessions", "Error getting authentication token.", e);
                        sm4Var2 = sm4Var;
                        r8 = "";
                        Task e3 = ((rm4) sm4Var2).e();
                        e3.getClass();
                        ww5Var.a = r8;
                        ww5Var.d = 2;
                        obj = ibf.a(e3, ww5Var);
                        sm4Var = r8;
                    }
                    return m03Var;
                }
                if (i != 1) {
                    if (i != 2) {
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ?? r82 = (String) ww5Var.a;
                    c9f.b(obj);
                    sm4Var = r82;
                    String str2 = (String) obj;
                    ?? r83 = sm4Var;
                    if (str2 != null) {
                        str = str2;
                        r83 = sm4Var;
                    }
                    return new xw5(str, r83);
                }
                sm4 sm4Var3 = (sm4) ww5Var.a;
                c9f.b(obj);
                sm4Var = sm4Var3;
                String str3 = ((ib0) obj).a;
                str3.getClass();
                sm4 sm4Var4 = sm4Var;
                r8 = str3;
                sm4Var2 = sm4Var4;
                Task e32 = ((rm4) sm4Var2).e();
                e32.getClass();
                ww5Var.a = r8;
                ww5Var.d = 2;
                obj = ibf.a(e32, ww5Var);
                sm4Var = r8;
            }
        }
        ww5Var = new ww5(this, rz2Var);
        Object obj2 = ww5Var.b;
        i = ww5Var.d;
        String str4 = "";
        m03 m03Var2 = m03.a;
        if (i != 0) {
        }
        String str32 = ((ib0) obj2).a;
        str32.getClass();
        sm4 sm4Var42 = sm4Var;
        r8 = str32;
        sm4Var2 = sm4Var42;
        Task e322 = ((rm4) sm4Var2).e();
        e322.getClass();
        ww5Var.a = r8;
        ww5Var.d = 2;
        obj2 = ibf.a(e322, ww5Var);
        sm4Var = r8;
    }

    @Override // v22
    public final void B0() {
        byte b2 = this.a;
    }

    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override // et2
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 3:
                return new v56((xle) mo2Var.a(xle.class), (p84) mo2Var.a(p84.class));
            default:
                return new ojd();
        }
    }

    @Override // v22
    public final void M0() {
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
    public final Object P(List list, ma3 ma3Var, rz2 rz2Var) {
        r93 r93Var;
        int i;
        List list2;
        Iterator it;
        ph9 ph9Var;
        Throwable th;
        if (rz2Var instanceof r93) {
            r93Var = (r93) rz2Var;
            int i2 = r93Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                r93Var.e = i2 - TLObject.FLAG_31;
                Object obj = r93Var.c;
                i = r93Var.e;
                Object obj2 = m03.a;
                if (i != 0) {
                    c9f.b(obj);
                    ArrayList arrayList = new ArrayList();
                    t93 t93Var = new t93(list, arrayList, null);
                    r93Var.a = arrayList;
                    r93Var.e = 1;
                    if (ma3Var.a(t93Var, r93Var) != obj2) {
                        list2 = arrayList;
                    }
                    return obj2;
                }
                if (i != 1) {
                    if (i != 2) {
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = r93Var.b;
                    ph9Var = (ph9) r93Var.a;
                    try {
                        c9f.b(obj);
                    } catch (Throwable th2) {
                        Object obj3 = ph9Var.a;
                        if (obj3 == null) {
                            ph9Var.a = th2;
                        } else {
                            wve.a((Throwable) obj3, th2);
                        }
                    }
                    while (it.hasNext()) {
                        tv4 tv4Var = (tv4) it.next();
                        r93Var.a = ph9Var;
                        r93Var.b = it;
                        r93Var.e = 2;
                        if (tv4Var.invoke(r93Var) == obj2) {
                            return obj2;
                        }
                    }
                    th = (Throwable) ph9Var.a;
                    if (th == null) {
                        return ojc.a;
                    }
                    throw th;
                }
                list2 = (List) r93Var.a;
                c9f.b(obj);
                ph9 ph9Var2 = new ph9();
                it = list2.iterator();
                ph9Var = ph9Var2;
                while (it.hasNext()) {
                }
                th = (Throwable) ph9Var.a;
                if (th == null) {
                }
            }
        }
        r93Var = new r93(this, rz2Var);
        Object obj4 = r93Var.c;
        i = r93Var.e;
        Object obj22 = m03.a;
        if (i != 0) {
        }
        ph9 ph9Var22 = new ph9();
        it = list2.iterator();
        ph9Var = ph9Var22;
        while (it.hasNext()) {
        }
        th = (Throwable) ph9Var.a;
        if (th == null) {
        }
    }

    @Override // v22
    public final void T0(Object obj) {
        byte b2 = this.a;
    }

    @Override // v22
    public final boolean U1() {
        byte b2 = this.a;
        return false;
    }

    @Override // v22
    public final boolean V() {
        byte b2 = this.a;
        return false;
    }

    @Override // v22
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override // l40
    public final void a(String str) {
        if (o21.a) {
            cg4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override // c94
    public final Map c(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // tha
    public final Object d() {
        return e;
    }

    @Override // c94
    public final b94 e() {
        throw new IllegalStateException();
    }

    @Override // c94
    public final nv4 f(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // uob
    public final boolean g(is4 is4Var) {
        return false;
    }

    @Override // a69
    public final Object get() {
        return b2c.a;
    }

    @Override // tha
    public final void h(Object obj, vic vicVar) {
        byte[] bytes = d36.d.b(ria.Companion.serializer(), (ria) obj).getBytes(wl1.a);
        bytes.getClass();
        vicVar.a.write(bytes);
    }

    @Override // v22
    public final void i1(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override // c94
    public final byte[] j() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // tha
    public final Object l(FileInputStream fileInputStream) {
        try {
            d36 d36Var = d36.d;
            String str = new String(e6e.b(fileInputStream), wl1.a);
            uuf uufVar = d36Var.b;
            return (ria) d36Var.a(ria.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new q03("Cannot parse session configs", e2);
        }
    }

    @Override // c94
    public final void m(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // l40
    public final void n(String str, Throwable th) {
        cg4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override // uob
    public final wob p(is4 is4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // c94
    public final byte[] r(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // c94
    public final void s(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // c94
    public final a94 u(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override // c94
    public final int v() {
        return 1;
    }

    @Override // c94
    public final boolean x(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // uob
    public final int y(is4 is4Var) {
        return 1;
    }

    public final void z(n64 n64Var) {
        n64Var.a(jlf.class, hwe.a);
        n64Var.a(tsf.class, xdf.a);
        n64Var.a(mlf.class, kwe.a);
        n64Var.a(tlf.class, wwe.a);
        n64Var.a(olf.class, qwe.a);
        n64Var.a(rlf.class, axe.a);
        n64Var.a(nhf.class, cpe.a);
        n64Var.a(khf.class, xoe.a);
        n64Var.a(tjf.class, fue.a);
        n64Var.a(rrf.class, pbf.a);
        n64Var.a(ihf.class, roe.a);
        n64Var.a(ghf.class, moe.a);
        n64Var.a(dof.class, c4f.a);
        n64Var.a(xtf.class, vse.a);
        n64Var.a(ijf.class, hte.a);
        n64Var.a(ajf.class, pse.a);
        n64Var.a(eof.class, h4f.a);
        n64Var.a(orf.class, cbf.a);
        n64Var.a(prf.class, gbf.a);
        n64Var.a(mrf.class, yaf.a);
        n64Var.a(cmf.class, nye.a);
        n64Var.a(vtf.class, nke.a);
        n64Var.a(dmf.class, rye.a);
        n64Var.a(rof.class, v5f.a);
        n64Var.a(gpf.class, f6f.a);
        n64Var.a(uof.class, c6f.a);
        n64Var.a(tof.class, z5f.a);
        n64Var.a(tpf.class, f8f.a);
        n64Var.a(vpf.class, k8f.a);
        n64Var.a(ypf.class, r8f.a);
        n64Var.a(wpf.class, m8f.a);
        n64Var.a(bmf.class, jye.a);
        n64Var.a(zpf.class, x8f.a);
        n64Var.a(bqf.class, z8f.a);
        n64Var.a(cqf.class, d9f.a);
        n64Var.a(eqf.class, i9f.a);
        n64Var.a(kqf.class, v9f.a);
        n64Var.a(iqf.class, y9f.a);
        n64Var.a(spf.class, e7f.a);
        n64Var.a(akf.class, eve.a);
        n64Var.a(ppf.class, o7f.a);
        n64Var.a(npf.class, i7f.a);
        n64Var.a(qpf.class, b8f.a);
        n64Var.a(qrf.class, kbf.a);
        n64Var.a(ctf.class, sef.a);
        n64Var.a(ggf.class, eme.a);
        n64Var.a(agf.class, gle.a);
        n64Var.a(lff.class, yke.a);
        n64Var.a(egf.class, lle.a);
        n64Var.a(iqd.class, rme.a);
        n64Var.a(igf.class, lme.a);
        n64Var.a(ngf.class, xme.a);
        n64Var.a(qgf.class, dne.a);
        n64Var.a(sgf.class, ine.a);
        n64Var.a(ugf.class, pne.a);
        n64Var.a(wgf.class, tne.a);
        n64Var.a(q9e.class, rje.a);
        n64Var.a(dae.class, dke.a);
        n64Var.a(w9e.class, yje.a);
        n64Var.a(xjf.class, uue.a);
        n64Var.a(phf.class, ipe.a);
        n64Var.a(f0e.class, mae.a);
        n64Var.a(zzd.class, rae.a);
        n64Var.a(vif.class, rre.a);
        n64Var.a(o0e.class, xae.a);
        n64Var.a(k0e.class, cbe.a);
        n64Var.a(o3e.class, cde.a);
        n64Var.a(r2e.class, fde.a);
        n64Var.a(z0e.class, gbe.a);
        n64Var.a(t0e.class, lbe.a);
        n64Var.a(s4e.class, gee.a);
        n64Var.a(p4e.class, vee.a);
        n64Var.a(p5e.class, rfe.a);
        n64Var.a(i5e.class, wfe.a);
        n64Var.a(k9e.class, fje.a);
        n64Var.a(s8e.class, lje.a);
        n64Var.a(b6e.class, cge.a);
        n64Var.a(v5e.class, ige.a);
        n64Var.a(m6e.class, nge.a);
        n64Var.a(f6e.class, uhe.a);
        n64Var.a(ntf.class, ybf.a);
        n64Var.a(etf.class, npe.a);
        n64Var.a(jtf.class, dye.a);
        n64Var.a(itf.class, wxe.a);
        n64Var.a(gtf.class, zse.a);
        n64Var.a(mtf.class, wbf.a);
        n64Var.a(ktf.class, ubf.a);
        n64Var.a(otf.class, jcf.a);
        n64Var.a(htf.class, lue.a);
        n64Var.a(utf.class, zef.a);
        n64Var.a(stf.class, dff.a);
        n64Var.a(qtf.class, vef.a);
        n64Var.a(trf.class, ocf.a);
        n64Var.a(vjf.class, que.a);
        n64Var.a(ckf.class, jve.a);
        n64Var.a(kff.class, ske.a);
        n64Var.a(jjf.class, mte.a);
        n64Var.a(tgf.class, yue.a);
        n64Var.a(xif.class, ise.a);
        n64Var.a(uhf.class, aqe.a);
        n64Var.a(vhf.class, gqe.a);
        n64Var.a(rhf.class, vpe.a);
        n64Var.a(yhf.class, mqe.a);
        n64Var.a(ylf.class, txe.a);
        n64Var.a(wlf.class, exe.a);
        n64Var.a(tzd.class, iae.a);
        n64Var.a(xsf.class, hef.a);
        n64Var.a(atf.class, nef.a);
        n64Var.a(ysf.class, kef.a);
        n64Var.a(hff.class, ike.a);
        n64Var.a(ehf.class, ioe.a);
        n64Var.a(bhf.class, coe.a);
        n64Var.a(zgf.class, xne.a);
        n64Var.a(ynf.class, m3f.a);
        n64Var.a(bof.class, w3f.a);
        n64Var.a(aof.class, s3f.a);
        n64Var.a(m2e.class, rce.a);
        n64Var.a(g2e.class, yce.a);
        n64Var.a(gof.class, k4f.a);
        n64Var.a(kof.class, a5f.a);
        n64Var.a(hof.class, q4f.a);
        n64Var.a(jof.class, w4f.a);
        n64Var.a(z3e.class, kde.a);
        n64Var.a(u3e.class, qde.a);
        n64Var.a(zrf.class, gdf.a);
        n64Var.a(yrf.class, ddf.a);
        n64Var.a(usf.class, aef.a);
        n64Var.a(vsf.class, eef.a);
        n64Var.a(hpf.class, m6f.a);
        n64Var.a(mpf.class, a7f.a);
        n64Var.a(jpf.class, q6f.a);
        n64Var.a(kpf.class, u6f.a);
        n64Var.a(njf.class, zte.a);
        n64Var.a(b5e.class, cfe.a);
        n64Var.a(w4e.class, ife.a);
        n64Var.a(ljf.class, tte.a);
        n64Var.a(cjf.class, dte.a);
        n64Var.a(mof.class, f5f.a);
        n64Var.a(qof.class, q5f.a);
        n64Var.a(oof.class, m5f.a);
        n64Var.a(l4e.class, tde.a);
        n64Var.a(h4e.class, aee.a);
        n64Var.a(jnf.class, g1f.a);
        n64Var.a(lnf.class, k1f.a);
        n64Var.a(mnf.class, o1f.a);
        n64Var.a(y9.class, zbe.a);
        n64Var.a(m1e.class, ece.a);
        n64Var.a(umf.class, r0f.a);
        n64Var.a(vmf.class, w0f.a);
        n64Var.a(inf.class, c1f.a);
        n64Var.a(h1e.class, pbe.a);
        n64Var.a(c1e.class, ube.a);
        n64Var.a(onf.class, t1f.a);
        n64Var.a(pnf.class, v1f.a);
        n64Var.a(rnf.class, z1f.a);
        n64Var.a(snf.class, c2f.a);
        n64Var.a(b2e.class, ice.a);
        n64Var.a(w1e.class, nce.a);
        n64Var.a(vrf.class, ucf.a);
        n64Var.a(urf.class, wcf.a);
        n64Var.a(ekf.class, ove.a);
        n64Var.a(jkf.class, yve.a);
        n64Var.a(gkf.class, tve.a);
        n64Var.a(lkf.class, cwe.a);
        n64Var.a(lqf.class, caf.a);
        n64Var.a(nqf.class, iaf.a);
        n64Var.a(k7e.class, kie.a);
        n64Var.a(d7e.class, oie.a);
        n64Var.a(asf.class, kdf.a);
        n64Var.a(fqf.class, l9f.a);
        n64Var.a(hqf.class, q9f.a);
        n64Var.a(x6e.class, zhe.a);
        n64Var.a(q6e.class, die.a);
        n64Var.a(wrf.class, zcf.a);
        n64Var.a(smf.class, bze.a);
        n64Var.a(rmf.class, m0f.a);
        n64Var.a(mmf.class, a0f.a);
        n64Var.a(lmf.class, uze.a);
        n64Var.a(omf.class, d0f.a);
        n64Var.a(pmf.class, i0f.a);
        n64Var.a(kmf.class, qze.a);
        n64Var.a(fmf.class, wye.a);
        n64Var.a(imf.class, mze.a);
        n64Var.a(hmf.class, hze.a);
        n64Var.a(vnf.class, e3f.a);
        n64Var.a(hif.class, gre.a);
        n64Var.a(unf.class, w2f.a);
        n64Var.a(xnf.class, h3f.a);
        n64Var.a(eif.class, cre.a);
        n64Var.a(kif.class, lre.a);
        n64Var.a(srf.class, lcf.a);
        n64Var.a(pqf.class, maf.a);
        n64Var.a(gsf.class, udf.a);
        n64Var.a(erf.class, vaf.a);
        n64Var.a(brf.class, qaf.a);
        n64Var.a(dsf.class, odf.a);
        n64Var.a(l8e.class, sie.a);
        n64Var.a(b8e.class, zie.a);
        n64Var.a(esf.class, rdf.a);
        n64Var.a(cif.class, sqe.a);
    }

    @Override // doe
    public final nqe zzb(Class cls) {
        if (!vhe.class.isAssignableFrom(cls)) {
            hi6.j("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (nqe) vhe.h(cls.asSubclass(vhe.class)).d(3);
        } catch (Exception e2) {
            pfc.h("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    @Override // doe
    public final boolean zzc(Class cls) {
        return vhe.class.isAssignableFrom(cls);
    }

    private final void J() {
    }

    private final void K() {
    }

    private final void N() {
    }

    private final void O() {
    }

    @Override // s39
    public final void C() {
    }

    @Override // pqc
    public final void onFirstFrameRendered() {
    }

    @Override // pqc
    public final void q() {
    }

    @Override // c94
    public final void release() {
    }

    @Override // pqc
    public final void t() {
    }

    private final void F(TLRPC.User user) {
    }

    private final void G(TLRPC.User user) {
    }

    private final void L(Object obj) {
    }

    private final void M(Object obj) {
    }

    @Override // pqc
    public final void b(sqc sqcVar) {
    }

    @Override // c94
    public final void k(pd3 pd3Var) {
    }

    @Override // c94
    public final void o(byte[] bArr) {
    }

    @Override // s39
    public final void i(int i, Serializable serializable) {
    }

    @Override // c94
    public final void w(byte[] bArr, dp8 dp8Var) {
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
