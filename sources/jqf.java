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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class jqf implements fea, ks2, sje, b40, zy2, f84, d29, r22, xz8, mkb, fmc {
    public static jqf b;
    public final /* synthetic */ byte a;
    public static final jqf c = new jqf(1);
    public static final jqf d = new jqf(2);
    public static final yea e = new yea(null, null, null, null, null);
    public static final /* synthetic */ jqf f = new jqf(3);
    public static final jqf h = new jqf(4);
    public static final jqf n = new jqf(5);
    public static final jqf r = new jqf(6);
    public static final jqf s = new jqf(7);
    public static final jqf w = new jqf(8);
    public static final jqf x = new jqf(9);
    public static final jqf y = new jqf(10);
    public static final jqf E = new jqf(11);
    public static final jqf F = new jqf(12);

    public /* synthetic */ jqf(byte b2) {
        this.a = b2;
    }

    public static wb6 I(te9 te9Var) {
        is5 listIterator = te9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((dx6) listIterator.next()).b == null) {
                return due.b(new UnsupportedOperationException());
            }
        }
        return due.c(te9Var);
    }

    public static synchronized void T() {
        synchronized (jqf.class) {
            if (b == null) {
                b = new jqf((byte) 0);
            }
        }
    }

    public final void A(q54 q54Var) {
        q54Var.a(zgf.class, wre.a);
        q54Var.a(iof.class, n9f.a);
        q54Var.a(chf.class, zre.a);
        q54Var.a(jhf.class, lse.a);
        q54Var.a(ehf.class, fse.a);
        q54Var.a(hhf.class, pse.a);
        q54Var.a(ddf.class, rke.a);
        q54Var.a(adf.class, mke.a);
        q54Var.a(iff.class, upe.a);
        q54Var.a(gnf.class, e7f.a);
        q54Var.a(ycf.class, gke.a);
        q54Var.a(wcf.class, bke.a);
        q54Var.a(tjf.class, rze.a);
        q54Var.a(mpf.class, koe.a);
        q54Var.a(yef.class, woe.a);
        q54Var.a(qef.class, eoe.a);
        q54Var.a(ujf.class, wze.a);
        q54Var.a(dnf.class, q6f.a);
        q54Var.a(enf.class, v6f.a);
        q54Var.a(bnf.class, n6f.a);
        q54Var.a(shf.class, cue.a);
        q54Var.a(kpf.class, cge.a);
        q54Var.a(thf.class, gue.a);
        q54Var.a(hkf.class, k1f.a);
        q54Var.a(wkf.class, u1f.a);
        q54Var.a(kkf.class, r1f.a);
        q54Var.a(jkf.class, o1f.a);
        q54Var.a(jlf.class, u3f.a);
        q54Var.a(llf.class, z3f.a);
        q54Var.a(olf.class, g4f.a);
        q54Var.a(mlf.class, b4f.a);
        q54Var.a(rhf.class, yte.a);
        q54Var.a(plf.class, m4f.a);
        q54Var.a(rlf.class, o4f.a);
        q54Var.a(slf.class, s4f.a);
        q54Var.a(ulf.class, x4f.a);
        q54Var.a(amf.class, j5f.a);
        q54Var.a(ylf.class, n5f.a);
        q54Var.a(ilf.class, t2f.a);
        q54Var.a(qff.class, tqe.a);
        q54Var.a(flf.class, d3f.a);
        q54Var.a(dlf.class, x2f.a);
        q54Var.a(glf.class, q3f.a);
        q54Var.a(fnf.class, z6f.a);
        q54Var.a(rof.class, iaf.a);
        q54Var.a(xld.class, the.a);
        q54Var.a(qbf.class, vge.a);
        q54Var.a(bbf.class, nge.a);
        q54Var.a(ubf.class, ahe.a);
        q54Var.a(bcf.class, gie.a);
        q54Var.a(xbf.class, aie.a);
        q54Var.a(dcf.class, mie.a);
        q54Var.a(gcf.class, sie.a);
        q54Var.a(icf.class, xie.a);
        q54Var.a(kcf.class, eje.a);
        q54Var.a(mcf.class, ije.a);
        q54Var.a(f5e.class, gfe.a);
        q54Var.a(s5e.class, sfe.a);
        q54Var.a(l5e.class, nfe.a);
        q54Var.a(mff.class, jqe.a);
        q54Var.a(fdf.class, xke.a);
        q54Var.a(uvd.class, b6e.a);
        q54Var.a(ovd.class, g6e.a);
        q54Var.a(lef.class, gne.a);
        q54Var.a(dwd.class, m6e.a);
        q54Var.a(zvd.class, r6e.a);
        q54Var.a(ezd.class, r8e.a);
        q54Var.a(gyd.class, u8e.a);
        q54Var.a(owd.class, v6e.a);
        q54Var.a(iwd.class, a7e.a);
        q54Var.a(h0e.class, v9e.a);
        q54Var.a(e0e.class, kae.a);
        q54Var.a(e1e.class, gbe.a);
        q54Var.a(x0e.class, lbe.a);
        q54Var.a(z4e.class, uee.a);
        q54Var.a(h4e.class, afe.a);
        q54Var.a(q1e.class, rbe.a);
        q54Var.a(k1e.class, xbe.a);
        q54Var.a(b2e.class, cce.a);
        q54Var.a(u1e.class, jde.a);
        q54Var.a(cpf.class, n7f.a);
        q54Var.a(tof.class, cle.a);
        q54Var.a(yof.class, ste.a);
        q54Var.a(xof.class, lte.a);
        q54Var.a(vof.class, ooe.a);
        q54Var.a(bpf.class, l7f.a);
        q54Var.a(zof.class, j7f.a);
        q54Var.a(dpf.class, y7f.a);
        q54Var.a(wof.class, aqe.a);
        q54Var.a(jpf.class, paf.a);
        q54Var.a(hpf.class, taf.a);
        q54Var.a(fpf.class, laf.a);
        q54Var.a(inf.class, d8f.a);
        q54Var.a(kff.class, fqe.a);
        q54Var.a(sff.class, yqe.a);
        q54Var.a(abf.class, hge.a);
        q54Var.a(zef.class, bpe.a);
        q54Var.a(off.class, nqe.a);
        q54Var.a(nef.class, xne.a);
        q54Var.a(jdf.class, ple.a);
        q54Var.a(ldf.class, vle.a);
        q54Var.a(ece.class, kle.a);
        q54Var.a(odf.class, bme.a);
        q54Var.a(ohf.class, ite.a);
        q54Var.a(mhf.class, tse.a);
        q54Var.a(ivd.class, x5e.a);
        q54Var.a(mof.class, x9f.a);
        q54Var.a(pof.class, daf.a);
        q54Var.a(nof.class, aaf.a);
        q54Var.a(xaf.class, xfe.a);
        q54Var.a(ucf.class, xje.a);
        q54Var.a(rcf.class, rje.a);
        q54Var.a(pcf.class, mje.a);
        q54Var.a(ojf.class, bze.a);
        q54Var.a(rjf.class, lze.a);
        q54Var.a(qjf.class, hze.a);
        q54Var.a(byd.class, g8e.a);
        q54Var.a(vxd.class, n8e.a);
        q54Var.a(wjf.class, zze.a);
        q54Var.a(akf.class, p0f.a);
        q54Var.a(xjf.class, f0f.a);
        q54Var.a(zjf.class, l0f.a);
        q54Var.a(ozd.class, z8e.a);
        q54Var.a(kzd.class, f9e.a);
        q54Var.a(onf.class, w8f.a);
        q54Var.a(nnf.class, t8f.a);
        q54Var.a(jof.class, q9f.a);
        q54Var.a(kof.class, u9f.a);
        q54Var.a(xkf.class, b2f.a);
        q54Var.a(clf.class, p2f.a);
        q54Var.a(zkf.class, f2f.a);
        q54Var.a(alf.class, j2f.a);
        q54Var.a(cff.class, ope.a);
        q54Var.a(q0e.class, rae.a);
        q54Var.a(l0e.class, xae.a);
        q54Var.a(jcf.class, ipe.a);
        q54Var.a(sef.class, soe.a);
        q54Var.a(ckf.class, u0f.a);
        q54Var.a(gkf.class, f1f.a);
        q54Var.a(ekf.class, b1f.a);
        q54Var.a(a0e.class, i9e.a);
        q54Var.a(wzd.class, p9e.a);
        q54Var.a(zif.class, vwe.a);
        q54Var.a(bjf.class, zwe.a);
        q54Var.a(cjf.class, dxe.a);
        q54Var.a(v9.class, o7e.a);
        q54Var.a(bxd.class, t7e.a);
        q54Var.a(kif.class, gwe.a);
        q54Var.a(lif.class, lwe.a);
        q54Var.a(yif.class, rwe.a);
        q54Var.a(wwd.class, e7e.a);
        q54Var.a(rwd.class, j7e.a);
        q54Var.a(ejf.class, ixe.a);
        q54Var.a(fjf.class, kxe.a);
        q54Var.a(hjf.class, oxe.a);
        q54Var.a(ijf.class, rxe.a);
        q54Var.a(qxd.class, x7e.a);
        q54Var.a(lxd.class, c8e.a);
        q54Var.a(knf.class, j8f.a);
        q54Var.a(jnf.class, m8f.a);
        q54Var.a(uff.class, dre.a);
        q54Var.a(zff.class, nre.a);
        q54Var.a(wff.class, ire.a);
        q54Var.a(bgf.class, rre.a);
        q54Var.a(bmf.class, r5f.a);
        q54Var.a(dmf.class, x5f.a);
        q54Var.a(z2e.class, zde.a);
        q54Var.a(s2e.class, dee.a);
        q54Var.a(pnf.class, a9f.a);
        q54Var.a(vlf.class, a5f.a);
        q54Var.a(xlf.class, f5f.a);
        q54Var.a(m2e.class, ode.a);
        q54Var.a(f2e.class, sde.a);
        q54Var.a(lnf.class, p8f.a);
        q54Var.a(iif.class, que.a);
        q54Var.a(hif.class, bwe.a);
        q54Var.a(cif.class, pve.a);
        q54Var.a(bif.class, jve.a);
        q54Var.a(eif.class, sve.a);
        q54Var.a(fif.class, xve.a);
        q54Var.a(aif.class, fve.a);
        q54Var.a(vhf.class, lue.a);
        q54Var.a(yhf.class, bve.a);
        q54Var.a(xhf.class, wue.a);
        q54Var.a(ljf.class, tye.a);
        q54Var.a(xdf.class, vme.a);
        q54Var.a(kjf.class, lye.a);
        q54Var.a(njf.class, wye.a);
        q54Var.a(udf.class, rme.a);
        q54Var.a(aef.class, ane.a);
        q54Var.a(hnf.class, a8f.a);
        q54Var.a(fmf.class, b6f.a);
        q54Var.a(vnf.class, k9f.a);
        q54Var.a(tmf.class, k6f.a);
        q54Var.a(qmf.class, e6f.a);
        q54Var.a(snf.class, d9f.a);
        q54Var.a(a4e.class, hee.a);
        q54Var.a(q3e.class, oee.a);
        q54Var.a(tnf.class, g9f.a);
        q54Var.a(sdf.class, hme.a);
    }

    @Override // mkb
    public final int B(er4 er4Var) {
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
    public final Object C(ll4 ll4Var, yy2 yy2Var) {
        hu5 hu5Var;
        int i;
        ll4 ll4Var2;
        ?? r8;
        if (yy2Var instanceof hu5) {
            hu5Var = (hu5) yy2Var;
            int i2 = hu5Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                hu5Var.d = i2 - TLObject.FLAG_31;
                Object obj = hu5Var.b;
                i = hu5Var.d;
                String str = "";
                tz2 tz2Var = tz2.a;
                if (i != 0) {
                    j4f.b(obj);
                    kl4 kl4Var = (kl4) ll4Var;
                    Task f2 = kl4Var.f();
                    try {
                        f2.getClass();
                        hu5Var.a = kl4Var;
                        hu5Var.d = 1;
                        Object a = r6f.a(f2, hu5Var);
                        if (a != tz2Var) {
                            ll4Var = kl4Var;
                            obj = a;
                        }
                    } catch (Exception e2) {
                        ll4Var = kl4Var;
                        e = e2;
                        Log.w("FirebaseSessions", "Error getting authentication token.", e);
                        ll4Var2 = ll4Var;
                        r8 = "";
                        Task e3 = ((kl4) ll4Var2).e();
                        e3.getClass();
                        hu5Var.a = r8;
                        hu5Var.d = 2;
                        obj = r6f.a(e3, hu5Var);
                        ll4Var = r8;
                    }
                    return tz2Var;
                }
                if (i != 1) {
                    if (i != 2) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ?? r82 = (String) hu5Var.a;
                    j4f.b(obj);
                    ll4Var = r82;
                    String str2 = (String) obj;
                    ?? r83 = ll4Var;
                    if (str2 != null) {
                        str = str2;
                        r83 = ll4Var;
                    }
                    return new iu5(str, r83);
                }
                ll4 ll4Var3 = (ll4) hu5Var.a;
                j4f.b(obj);
                ll4Var = ll4Var3;
                String str3 = ((xa0) obj).a;
                str3.getClass();
                ll4 ll4Var4 = ll4Var;
                r8 = str3;
                ll4Var2 = ll4Var4;
                Task e32 = ((kl4) ll4Var2).e();
                e32.getClass();
                hu5Var.a = r8;
                hu5Var.d = 2;
                obj = r6f.a(e32, hu5Var);
                ll4Var = r8;
            }
        }
        hu5Var = new hu5(this, yy2Var);
        Object obj2 = hu5Var.b;
        i = hu5Var.d;
        String str4 = "";
        tz2 tz2Var2 = tz2.a;
        if (i != 0) {
        }
        String str32 = ((xa0) obj2).a;
        str32.getClass();
        ll4 ll4Var42 = ll4Var;
        r8 = str32;
        ll4Var2 = ll4Var42;
        Task e322 = ((kl4) ll4Var2).e();
        e322.getClass();
        hu5Var.a = r8;
        hu5Var.d = 2;
        obj2 = r6f.a(e322, hu5Var);
        ll4Var = r8;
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
    public final Object P(List list, r93 r93Var, yy2 yy2Var) {
        w83 w83Var;
        int i;
        List list2;
        Iterator it;
        zd9 zd9Var;
        Throwable th;
        if (yy2Var instanceof w83) {
            w83Var = (w83) yy2Var;
            int i2 = w83Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                w83Var.e = i2 - TLObject.FLAG_31;
                Object obj = w83Var.c;
                i = w83Var.e;
                Object obj2 = tz2.a;
                if (i != 0) {
                    j4f.b(obj);
                    ArrayList arrayList = new ArrayList();
                    y83 y83Var = new y83(list, arrayList, null);
                    w83Var.a = arrayList;
                    w83Var.e = 1;
                    if (r93Var.a(y83Var, w83Var) != obj2) {
                        list2 = arrayList;
                    }
                    return obj2;
                }
                if (i != 1) {
                    if (i != 2) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = w83Var.b;
                    zd9Var = (zd9) w83Var.a;
                    try {
                        j4f.b(obj);
                    } catch (Throwable th2) {
                        Object obj3 = zd9Var.a;
                        if (obj3 == null) {
                            zd9Var.a = th2;
                        } else {
                            gre.a((Throwable) obj3, th2);
                        }
                    }
                    while (it.hasNext()) {
                        nu4 nu4Var = (nu4) it.next();
                        w83Var.a = zd9Var;
                        w83Var.b = it;
                        w83Var.e = 2;
                        if (nu4Var.invoke(w83Var) == obj2) {
                            return obj2;
                        }
                    }
                    th = (Throwable) zd9Var.a;
                    if (th == null) {
                        return gfc.a;
                    }
                    throw th;
                }
                list2 = (List) w83Var.a;
                j4f.b(obj);
                zd9 zd9Var2 = new zd9();
                it = list2.iterator();
                zd9Var = zd9Var2;
                while (it.hasNext()) {
                }
                th = (Throwable) zd9Var.a;
                if (th == null) {
                }
            }
        }
        w83Var = new w83(this, yy2Var);
        Object obj4 = w83Var.c;
        i = w83Var.e;
        Object obj22 = tz2.a;
        if (i != 0) {
        }
        zd9 zd9Var22 = new zd9();
        it = list2.iterator();
        zd9Var = zd9Var22;
        while (it.hasNext()) {
        }
        th = (Throwable) zd9Var.a;
        if (th == null) {
        }
    }

    @Override // r22
    public final void R() {
        byte b2 = this.a;
    }

    @Override // ks2
    public final Object X(sn2 sn2Var) {
        switch (this.a) {
            case 3:
                return new f36((lhe) sn2Var.b(lhe.class), (s74) sn2Var.b(s74.class));
            default:
                return new dfd();
        }
    }

    @Override // f84
    public final Map b(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // r22
    public final void b0() {
        byte b2 = this.a;
    }

    @Override // b40
    public final void c(String str) {
        if (e21.a) {
            ve4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override // f84
    public final e84 d() {
        throw new IllegalStateException();
    }

    @Override // fea
    public final Object e() {
        return e;
    }

    @Override // r22
    public final void e0(Object obj) {
        byte b2 = this.a;
    }

    @Override // f84
    public final hu4 f(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // r22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override // f84
    public final byte[] g() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // e29
    public final Object get() {
        return oxb.a;
    }

    @Override // f84
    public final void h(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // mkb
    public final boolean k(er4 er4Var) {
        return false;
    }

    @Override // fea
    public final void m(Object obj, pec pecVar) {
        byte[] bytes = n06.d.b(yea.Companion.serializer(), (yea) obj).getBytes(ml1.a);
        bytes.getClass();
        pecVar.a.write(bytes);
    }

    @Override // r22
    public final void n(p1 p1Var) {
        byte b2 = this.a;
        p1Var.run();
    }

    @Override // f84
    public final byte[] o(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // r22
    public final void p0(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override // fea
    public final Object q(FileInputStream fileInputStream) {
        try {
            n06 n06Var = n06.d;
            String str = new String(t1e.b(fileInputStream), ml1.a);
            jqf jqfVar = n06Var.b;
            return (yea) n06Var.a(yea.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new xz2("Cannot parse session configs", e2);
        }
    }

    @Override // f84
    public final void r(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // b40
    public final void s(String str, Throwable th) {
        ve4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override // f84
    public final d84 t(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override // r22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override // f84
    public final int u() {
        return 1;
    }

    @Override // mkb
    public final okb w(er4 er4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // r22
    public final boolean x() {
        byte b2 = this.a;
        return false;
    }

    @Override // f84
    public final boolean z(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // r22
    public final boolean z0() {
        byte b2 = this.a;
        return false;
    }

    @Override // sje
    public final cme zzb(Class cls) {
        if (!kde.class.isAssignableFrom(cls)) {
            pf6.i("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (cme) kde.h(cls.asSubclass(kde.class)).d(3);
        } catch (Exception e2) {
            rkc.f("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    @Override // sje
    public final boolean zzc(Class cls) {
        return kde.class.isAssignableFrom(cls);
    }

    private final void J() {
    }

    private final void K() {
    }

    private final void N() {
    }

    private final void O() {
    }

    @Override // xz8
    public final void D() {
    }

    @Override // fmc
    public final void onFirstFrameRendered() {
    }

    @Override // fmc
    public final void p() {
    }

    @Override // f84
    public final void release() {
    }

    @Override // fmc
    public final void y() {
    }

    private final void G(TLRPC.User user) {
    }

    private final void H(TLRPC.User user) {
    }

    private final void L(Object obj) {
    }

    private final void M(Object obj) {
    }

    @Override // fmc
    public final void a(imc imcVar) {
    }

    @Override // f84
    public final void j(byte[] bArr) {
    }

    @Override // f84
    public final void l(rfd rfdVar) {
    }

    @Override // xz8
    public final void i(int i, Serializable serializable) {
    }

    @Override // f84
    public final void v(byte[] bArr, ol8 ol8Var) {
    }

    private final void Q(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void S(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void E(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void F(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
