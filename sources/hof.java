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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hof implements lca, dr2, rhe, d30, mx2, o64, i09, q12, by8, nib, ckc {
    public static hof b;
    public final /* synthetic */ byte a;
    public static final hof c = new hof(1);
    public static final hof d = new hof(2);
    public static final eda e = new eda(null, null, null, null, null);
    public static final /* synthetic */ hof f = new hof(3);
    public static final hof h = new hof(4);
    public static final hof n = new hof(5);
    public static final hof r = new hof(6);
    public static final hof s = new hof(7);
    public static final hof w = new hof(8);
    public static final hof x = new hof(9);
    public static final hof y = new hof(10);
    public static final hof E = new hof(11);
    public static final hof F = new hof(12);

    public /* synthetic */ hof(byte b2) {
        this.a = b2;
    }

    public static da6 F(yc9 yc9Var) {
        qq5 listIterator = yc9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((lv6) listIterator.next()).b == null) {
                return zre.b(new UnsupportedOperationException());
            }
        }
        return zre.c(yc9Var);
    }

    public static synchronized void R() {
        synchronized (hof.class) {
            if (b == null) {
                b = new hof((byte) 0);
            }
        }
    }

    @Override // nib
    public final int B(np4 np4Var) {
        return 1;
    }

    @Override // q12
    public final void E0(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override // q12
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override // q12
    public final boolean J() {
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
    public final Object O(List list, d83 d83Var, lx2 lx2Var) {
        i73 i73Var;
        int i;
        List list2;
        Iterator it;
        ec9 ec9Var;
        Throwable th;
        if (lx2Var instanceof i73) {
            i73Var = (i73) lx2Var;
            int i2 = i73Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                i73Var.e = i2 - TLObject.FLAG_31;
                Object obj = i73Var.c;
                i = i73Var.e;
                Object obj2 = gy2.a;
                if (i != 0) {
                    e2f.b(obj);
                    ArrayList arrayList = new ArrayList();
                    k73 k73Var = new k73(list, arrayList, null);
                    i73Var.a = arrayList;
                    i73Var.e = 1;
                    if (d83Var.a(k73Var, i73Var) != obj2) {
                        list2 = arrayList;
                    }
                    return obj2;
                }
                if (i != 1) {
                    if (i != 2) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = i73Var.b;
                    ec9Var = (ec9) i73Var.a;
                    try {
                        e2f.b(obj);
                    } catch (Throwable th2) {
                        Object obj3 = ec9Var.a;
                        if (obj3 == null) {
                            ec9Var.a = th2;
                        } else {
                            epe.a((Throwable) obj3, th2);
                        }
                    }
                    while (it.hasNext()) {
                        ws4 ws4Var = (ws4) it.next();
                        i73Var.a = ec9Var;
                        i73Var.b = it;
                        i73Var.e = 2;
                        if (ws4Var.invoke(i73Var) == obj2) {
                            return obj2;
                        }
                    }
                    th = (Throwable) ec9Var.a;
                    if (th == null) {
                        return edc.a;
                    }
                    throw th;
                }
                list2 = (List) i73Var.a;
                e2f.b(obj);
                ec9 ec9Var2 = new ec9();
                it = list2.iterator();
                ec9Var = ec9Var2;
                while (it.hasNext()) {
                }
                th = (Throwable) ec9Var.a;
                if (th == null) {
                }
            }
        }
        i73Var = new i73(this, lx2Var);
        Object obj4 = i73Var.c;
        i = i73Var.e;
        Object obj22 = gy2.a;
        if (i != 0) {
        }
        ec9 ec9Var22 = new ec9();
        it = list2.iterator();
        ec9Var = ec9Var22;
        while (it.hasNext()) {
        }
        th = (Throwable) ec9Var.a;
        if (th == null) {
        }
    }

    @Override // q12
    public final boolean O0() {
        byte b2 = this.a;
        return false;
    }

    @Override // o64
    public final Map b(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // dr2
    public final Object b0(km2 km2Var) {
        switch (this.a) {
            case 3:
                return new m16((kfe) km2Var.a(kfe.class), (b64) km2Var.a(b64.class));
            default:
                return new bdd();
        }
    }

    @Override // q12
    public final void b1(vq0 vq0Var) {
        byte b2 = this.a;
        vq0Var.run();
    }

    @Override // d30
    public final void c(String str) {
        if (g11.a) {
            ed4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override // o64
    public final n64 d() {
        throw new IllegalStateException();
    }

    @Override // lca
    public final Object e() {
        return e;
    }

    @Override // q12
    public final void f0() {
        byte b2 = this.a;
    }

    @Override // o64
    public final qs4 g(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // j09
    public final Object get() {
        return pvb.a;
    }

    @Override // o64
    public final byte[] h() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // o64
    public final void i(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // nib
    public final boolean j(np4 np4Var) {
        return false;
    }

    @Override // o64
    public final byte[] l(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // q12
    public final void m0() {
        byte b2 = this.a;
    }

    @Override // lca
    public final void n(Object obj, ncc nccVar) {
        byte[] bytes = uy5.d.b(eda.Companion.serializer(), (eda) obj).getBytes(mk1.a);
        bytes.getClass();
        nccVar.a.write(bytes);
    }

    @Override // o64
    public final void o(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // lca
    public final Object p(FileInputStream fileInputStream) {
        try {
            uy5 uy5Var = uy5.d;
            String str = new String(ozd.b(fileInputStream), mk1.a);
            hof hofVar = uy5Var.b;
            return (eda) uy5Var.a(eda.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new ky2("Cannot parse session configs", e2);
        }
    }

    @Override // nib
    public final pib r(np4 np4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // o64
    public final m64 s(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override // o64
    public final int t() {
        return 1;
    }

    @Override // d30
    public final void v(String str, Throwable th) {
        ed4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override // q12
    public final void v0(Object obj) {
        byte b2 = this.a;
    }

    @Override // o64
    public final boolean w(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    public final void x(y34 y34Var) {
        y34Var.a(xef.class, vpe.a);
        y34Var.a(gmf.class, l7f.a);
        y34Var.a(aff.class, ype.a);
        y34Var.a(hff.class, kqe.a);
        y34Var.a(cff.class, eqe.a);
        y34Var.a(fff.class, oqe.a);
        y34Var.a(bbf.class, qie.a);
        y34Var.a(yaf.class, lie.a);
        y34Var.a(gdf.class, tne.a);
        y34Var.a(elf.class, d5f.a);
        y34Var.a(waf.class, fie.a);
        y34Var.a(uaf.class, aie.a);
        y34Var.a(rhf.class, rxe.a);
        y34Var.a(knf.class, jme.a);
        y34Var.a(wcf.class, vme.a);
        y34Var.a(ocf.class, dme.a);
        y34Var.a(shf.class, wxe.a);
        y34Var.a(blf.class, p4f.a);
        y34Var.a(clf.class, u4f.a);
        y34Var.a(zkf.class, l4f.a);
        y34Var.a(qff.class, bse.a);
        y34Var.a(inf.class, bee.a);
        y34Var.a(rff.class, fse.a);
        y34Var.a(fif.class, kze.a);
        y34Var.a(uif.class, uze.a);
        y34Var.a(iif.class, rze.a);
        y34Var.a(hif.class, oze.a);
        y34Var.a(hjf.class, u1f.a);
        y34Var.a(jjf.class, z1f.a);
        y34Var.a(mjf.class, g2f.a);
        y34Var.a(kjf.class, b2f.a);
        y34Var.a(pff.class, xre.a);
        y34Var.a(njf.class, m2f.a);
        y34Var.a(pjf.class, o2f.a);
        y34Var.a(qjf.class, s2f.a);
        y34Var.a(sjf.class, x2f.a);
        y34Var.a(yjf.class, j3f.a);
        y34Var.a(wjf.class, n3f.a);
        y34Var.a(gjf.class, t0f.a);
        y34Var.a(odf.class, soe.a);
        y34Var.a(djf.class, d1f.a);
        y34Var.a(bjf.class, x0f.a);
        y34Var.a(ejf.class, q1f.a);
        y34Var.a(dlf.class, y4f.a);
        y34Var.a(pmf.class, g8f.a);
        y34Var.a(t9f.class, rfe.a);
        y34Var.a(o9f.class, uee.a);
        y34Var.a(z8f.class, mee.a);
        y34Var.a(s9f.class, zee.a);
        y34Var.a(z9f.class, ege.a);
        y34Var.a(v9f.class, yfe.a);
        y34Var.a(baf.class, lge.a);
        y34Var.a(eaf.class, rge.a);
        y34Var.a(gaf.class, wge.a);
        y34Var.a(iaf.class, dhe.a);
        y34Var.a(kaf.class, hhe.a);
        y34Var.a(d3e.class, fde.a);
        y34Var.a(q3e.class, rde.a);
        y34Var.a(j3e.class, mde.a);
        y34Var.a(kdf.class, ioe.a);
        y34Var.a(dbf.class, wie.a);
        y34Var.a(rtd.class, z3e.a);
        y34Var.a(ltd.class, e4e.a);
        y34Var.a(jcf.class, fle.a);
        y34Var.a(aud.class, k4e.a);
        y34Var.a(wtd.class, p4e.a);
        y34Var.a(bxd.class, p6e.a);
        y34Var.a(dwd.class, s6e.a);
        y34Var.a(lud.class, t4e.a);
        y34Var.a(fud.class, y4e.a);
        y34Var.a(fyd.class, t7e.a);
        y34Var.a(cyd.class, j8e.a);
        y34Var.a(czd.class, f9e.a);
        y34Var.a(vyd.class, k9e.a);
        y34Var.a(x2e.class, tce.a);
        y34Var.a(f2e.class, zce.a);
        y34Var.a(ozd.class, q9e.a);
        y34Var.a(izd.class, w9e.a);
        y34Var.a(zzd.class, bae.a);
        y34Var.a(szd.class, ibe.a);
        y34Var.a(anf.class, m5f.a);
        y34Var.a(rmf.class, bje.a);
        y34Var.a(wmf.class, rre.a);
        y34Var.a(vmf.class, kre.a);
        y34Var.a(tmf.class, nme.a);
        y34Var.a(zmf.class, k5f.a);
        y34Var.a(xmf.class, i5f.a);
        y34Var.a(bnf.class, x5f.a);
        y34Var.a(umf.class, zne.a);
        y34Var.a(hnf.class, n8f.a);
        y34Var.a(fnf.class, r8f.a);
        y34Var.a(dnf.class, j8f.a);
        y34Var.a(glf.class, c6f.a);
        y34Var.a(idf.class, eoe.a);
        y34Var.a(qdf.class, xoe.a);
        y34Var.a(y8f.class, gee.a);
        y34Var.a(haf.class, ane.a);
        y34Var.a(mdf.class, moe.a);
        y34Var.a(lcf.class, wle.a);
        y34Var.a(hbf.class, oje.a);
        y34Var.a(jbf.class, uje.a);
        y34Var.a(ebf.class, jje.a);
        y34Var.a(mbf.class, ake.a);
        y34Var.a(mff.class, hre.a);
        y34Var.a(kff.class, sqe.a);
        y34Var.a(ftd.class, v3e.a);
        y34Var.a(kmf.class, v7f.a);
        y34Var.a(nmf.class, b8f.a);
        y34Var.a(lmf.class, y7f.a);
        y34Var.a(v8f.class, wde.a);
        y34Var.a(saf.class, whe.a);
        y34Var.a(paf.class, qhe.a);
        y34Var.a(naf.class, lhe.a);
        y34Var.a(mhf.class, bxe.a);
        y34Var.a(phf.class, lxe.a);
        y34Var.a(ohf.class, hxe.a);
        y34Var.a(yvd.class, e6e.a);
        y34Var.a(svd.class, l6e.a);
        y34Var.a(uhf.class, zxe.a);
        y34Var.a(yhf.class, pye.a);
        y34Var.a(vhf.class, fye.a);
        y34Var.a(xhf.class, lye.a);
        y34Var.a(mxd.class, x6e.a);
        y34Var.a(hxd.class, d7e.a);
        y34Var.a(mlf.class, u6f.a);
        y34Var.a(llf.class, r6f.a);
        y34Var.a(hmf.class, o7f.a);
        y34Var.a(imf.class, s7f.a);
        y34Var.a(vif.class, b0f.a);
        y34Var.a(ajf.class, p0f.a);
        y34Var.a(xif.class, f0f.a);
        y34Var.a(yif.class, j0f.a);
        y34Var.a(adf.class, nne.a);
        y34Var.a(oyd.class, q8e.a);
        y34Var.a(jyd.class, w8e.a);
        y34Var.a(ycf.class, hne.a);
        y34Var.a(qcf.class, rme.a);
        y34Var.a(aif.class, uye.a);
        y34Var.a(eif.class, fze.a);
        y34Var.a(cif.class, bze.a);
        y34Var.a(yxd.class, g7e.a);
        y34Var.a(uxd.class, n7e.a);
        y34Var.a(xgf.class, vue.a);
        y34Var.a(zgf.class, zue.a);
        y34Var.a(ahf.class, dve.a);
        y34Var.a(v9.class, m5e.a);
        y34Var.a(zud.class, r5e.a);
        y34Var.a(igf.class, gue.a);
        y34Var.a(jgf.class, lue.a);
        y34Var.a(wgf.class, rue.a);
        y34Var.a(tud.class, c5e.a);
        y34Var.a(oud.class, h5e.a);
        y34Var.a(chf.class, ive.a);
        y34Var.a(dhf.class, kve.a);
        y34Var.a(fhf.class, ove.a);
        y34Var.a(ghf.class, rve.a);
        y34Var.a(nvd.class, v5e.a);
        y34Var.a(ivd.class, a6e.a);
        y34Var.a(ilf.class, i6f.a);
        y34Var.a(hlf.class, k6f.a);
        y34Var.a(sdf.class, cpe.a);
        y34Var.a(xdf.class, mpe.a);
        y34Var.a(udf.class, hpe.a);
        y34Var.a(zdf.class, qpe.a);
        y34Var.a(zjf.class, r3f.a);
        y34Var.a(bkf.class, w3f.a);
        y34Var.a(x0e.class, ybe.a);
        y34Var.a(q0e.class, cce.a);
        y34Var.a(nlf.class, y6f.a);
        y34Var.a(tjf.class, a3f.a);
        y34Var.a(vjf.class, f3f.a);
        y34Var.a(k0e.class, nbe.a);
        y34Var.a(d0e.class, rbe.a);
        y34Var.a(jlf.class, n6f.a);
        y34Var.a(ggf.class, pse.a);
        y34Var.a(fgf.class, bue.a);
        y34Var.a(agf.class, pte.a);
        y34Var.a(zff.class, jte.a);
        y34Var.a(cgf.class, ste.a);
        y34Var.a(dgf.class, xte.a);
        y34Var.a(yff.class, fte.a);
        y34Var.a(tff.class, kse.a);
        y34Var.a(wff.class, bte.a);
        y34Var.a(vff.class, wse.a);
        y34Var.a(jhf.class, twe.a);
        y34Var.a(vbf.class, uke.a);
        y34Var.a(ihf.class, lwe.a);
        y34Var.a(lhf.class, wwe.a);
        y34Var.a(sbf.class, qke.a);
        y34Var.a(ybf.class, zke.a);
        y34Var.a(flf.class, z5f.a);
        y34Var.a(dkf.class, z3f.a);
        y34Var.a(tlf.class, i7f.a);
        y34Var.a(rkf.class, j4f.a);
        y34Var.a(okf.class, d4f.a);
        y34Var.a(qlf.class, b7f.a);
        y34Var.a(y1e.class, gce.a);
        y34Var.a(o1e.class, nce.a);
        y34Var.a(rlf.class, e7f.a);
        y34Var.a(qbf.class, gke.a);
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
    public final Object y(vj4 vj4Var, lx2 lx2Var) {
        ps5 ps5Var;
        int i;
        vj4 vj4Var2;
        ?? r8;
        if (lx2Var instanceof ps5) {
            ps5Var = (ps5) lx2Var;
            int i2 = ps5Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ps5Var.d = i2 - TLObject.FLAG_31;
                Object obj = ps5Var.b;
                i = ps5Var.d;
                String str = "";
                gy2 gy2Var = gy2.a;
                if (i != 0) {
                    e2f.b(obj);
                    uj4 uj4Var = (uj4) vj4Var;
                    Task f2 = uj4Var.f();
                    try {
                        f2.getClass();
                        ps5Var.a = uj4Var;
                        ps5Var.d = 1;
                        Object a = o4f.a(f2, ps5Var);
                        if (a != gy2Var) {
                            vj4Var = uj4Var;
                            obj = a;
                        }
                    } catch (Exception e2) {
                        vj4Var = uj4Var;
                        e = e2;
                        Log.w("FirebaseSessions", "Error getting authentication token.", e);
                        vj4Var2 = vj4Var;
                        r8 = "";
                        Task e3 = ((uj4) vj4Var2).e();
                        e3.getClass();
                        ps5Var.a = r8;
                        ps5Var.d = 2;
                        obj = o4f.a(e3, ps5Var);
                        vj4Var = r8;
                    }
                    return gy2Var;
                }
                if (i != 1) {
                    if (i != 2) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ?? r82 = (String) ps5Var.a;
                    e2f.b(obj);
                    vj4Var = r82;
                    String str2 = (String) obj;
                    ?? r83 = vj4Var;
                    if (str2 != null) {
                        str = str2;
                        r83 = vj4Var;
                    }
                    return new qs5(str, r83);
                }
                vj4 vj4Var3 = (vj4) ps5Var.a;
                e2f.b(obj);
                vj4Var = vj4Var3;
                String str3 = ((z90) obj).a;
                str3.getClass();
                vj4 vj4Var4 = vj4Var;
                r8 = str3;
                vj4Var2 = vj4Var4;
                Task e32 = ((uj4) vj4Var2).e();
                e32.getClass();
                ps5Var.a = r8;
                ps5Var.d = 2;
                obj = o4f.a(e32, ps5Var);
                vj4Var = r8;
            }
        }
        ps5Var = new ps5(this, lx2Var);
        Object obj2 = ps5Var.b;
        i = ps5Var.d;
        String str4 = "";
        gy2 gy2Var2 = gy2.a;
        if (i != 0) {
        }
        String str32 = ((z90) obj2).a;
        str32.getClass();
        vj4 vj4Var42 = vj4Var;
        r8 = str32;
        vj4Var2 = vj4Var42;
        Task e322 = ((uj4) vj4Var2).e();
        e322.getClass();
        ps5Var.a = r8;
        ps5Var.d = 2;
        obj2 = o4f.a(e322, ps5Var);
        vj4Var = r8;
    }

    @Override // q12
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override // rhe
    public final bke zzb(Class cls) {
        if (!jbe.class.isAssignableFrom(cls)) {
            wd6.i("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (bke) jbe.h(cls.asSubclass(jbe.class)).d(3);
        } catch (Exception e2) {
            fhc.g("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    @Override // rhe
    public final boolean zzc(Class cls) {
        return jbe.class.isAssignableFrom(cls);
    }

    private final void G() {
    }

    private final void H() {
    }

    private final void M() {
    }

    private final void N() {
    }

    @Override // ckc
    public final void D() {
    }

    @Override // by8
    public final void I() {
    }

    @Override // ckc
    public final void onFirstFrameRendered() {
    }

    @Override // ckc
    public final void q() {
    }

    @Override // o64
    public final void release() {
    }

    private final void C(TLRPC.User user) {
    }

    private final void E(TLRPC.User user) {
    }

    private final void K(Object obj) {
    }

    private final void L(Object obj) {
    }

    @Override // ckc
    public final void a(fkc fkcVar) {
    }

    @Override // o64
    public final void k(byte[] bArr) {
    }

    @Override // o64
    public final void m(o15 o15Var) {
    }

    @Override // by8
    public final void f(int i, Serializable serializable) {
    }

    @Override // o64
    public final void u(byte[] bArr, sj8 sj8Var) {
    }

    private final void P(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void Q(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void A(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void z(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
