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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jqf implements eea, js2, sje, a40, yy2, e84, c29, q22, vz8, lkb, emc {
    public static jqf b;
    public final /* synthetic */ byte a;
    public static final jqf c = new jqf(1);
    public static final jqf d = new jqf(2);
    public static final xea e = new xea(null, null, null, null, null);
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

    public static ub6 I(se9 se9Var) {
        gs5 listIterator = se9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((bx6) listIterator.next()).b == null) {
                return due.b(new UnsupportedOperationException());
            }
        }
        return due.c(se9Var);
    }

    public static synchronized void T() {
        synchronized (jqf.class) {
            if (b == null) {
                b = new jqf((byte) 0);
            }
        }
    }

    public final void A(p54 p54Var) {
        p54Var.a(zgf.class, wre.a);
        p54Var.a(iof.class, n9f.a);
        p54Var.a(chf.class, zre.a);
        p54Var.a(jhf.class, lse.a);
        p54Var.a(ehf.class, fse.a);
        p54Var.a(hhf.class, pse.a);
        p54Var.a(ddf.class, rke.a);
        p54Var.a(adf.class, mke.a);
        p54Var.a(iff.class, upe.a);
        p54Var.a(gnf.class, e7f.a);
        p54Var.a(ycf.class, gke.a);
        p54Var.a(wcf.class, bke.a);
        p54Var.a(tjf.class, rze.a);
        p54Var.a(mpf.class, koe.a);
        p54Var.a(yef.class, woe.a);
        p54Var.a(qef.class, eoe.a);
        p54Var.a(ujf.class, wze.a);
        p54Var.a(dnf.class, q6f.a);
        p54Var.a(enf.class, v6f.a);
        p54Var.a(bnf.class, n6f.a);
        p54Var.a(shf.class, cue.a);
        p54Var.a(kpf.class, cge.a);
        p54Var.a(thf.class, gue.a);
        p54Var.a(hkf.class, k1f.a);
        p54Var.a(wkf.class, u1f.a);
        p54Var.a(kkf.class, r1f.a);
        p54Var.a(jkf.class, o1f.a);
        p54Var.a(jlf.class, u3f.a);
        p54Var.a(llf.class, z3f.a);
        p54Var.a(olf.class, g4f.a);
        p54Var.a(mlf.class, b4f.a);
        p54Var.a(rhf.class, yte.a);
        p54Var.a(plf.class, m4f.a);
        p54Var.a(rlf.class, o4f.a);
        p54Var.a(slf.class, s4f.a);
        p54Var.a(ulf.class, x4f.a);
        p54Var.a(amf.class, j5f.a);
        p54Var.a(ylf.class, n5f.a);
        p54Var.a(ilf.class, t2f.a);
        p54Var.a(qff.class, tqe.a);
        p54Var.a(flf.class, d3f.a);
        p54Var.a(dlf.class, x2f.a);
        p54Var.a(glf.class, q3f.a);
        p54Var.a(fnf.class, z6f.a);
        p54Var.a(rof.class, iaf.a);
        p54Var.a(xld.class, the.a);
        p54Var.a(qbf.class, vge.a);
        p54Var.a(bbf.class, nge.a);
        p54Var.a(ubf.class, ahe.a);
        p54Var.a(bcf.class, gie.a);
        p54Var.a(xbf.class, aie.a);
        p54Var.a(dcf.class, mie.a);
        p54Var.a(gcf.class, sie.a);
        p54Var.a(icf.class, xie.a);
        p54Var.a(kcf.class, eje.a);
        p54Var.a(mcf.class, ije.a);
        p54Var.a(f5e.class, gfe.a);
        p54Var.a(s5e.class, sfe.a);
        p54Var.a(l5e.class, nfe.a);
        p54Var.a(mff.class, jqe.a);
        p54Var.a(fdf.class, xke.a);
        p54Var.a(uvd.class, b6e.a);
        p54Var.a(ovd.class, g6e.a);
        p54Var.a(lef.class, gne.a);
        p54Var.a(dwd.class, m6e.a);
        p54Var.a(zvd.class, r6e.a);
        p54Var.a(ezd.class, r8e.a);
        p54Var.a(gyd.class, u8e.a);
        p54Var.a(owd.class, v6e.a);
        p54Var.a(iwd.class, a7e.a);
        p54Var.a(h0e.class, v9e.a);
        p54Var.a(e0e.class, kae.a);
        p54Var.a(e1e.class, gbe.a);
        p54Var.a(x0e.class, lbe.a);
        p54Var.a(z4e.class, uee.a);
        p54Var.a(h4e.class, afe.a);
        p54Var.a(q1e.class, rbe.a);
        p54Var.a(k1e.class, xbe.a);
        p54Var.a(b2e.class, cce.a);
        p54Var.a(u1e.class, jde.a);
        p54Var.a(cpf.class, n7f.a);
        p54Var.a(tof.class, cle.a);
        p54Var.a(yof.class, ste.a);
        p54Var.a(xof.class, lte.a);
        p54Var.a(vof.class, ooe.a);
        p54Var.a(bpf.class, l7f.a);
        p54Var.a(zof.class, j7f.a);
        p54Var.a(dpf.class, y7f.a);
        p54Var.a(wof.class, aqe.a);
        p54Var.a(jpf.class, paf.a);
        p54Var.a(hpf.class, taf.a);
        p54Var.a(fpf.class, laf.a);
        p54Var.a(inf.class, d8f.a);
        p54Var.a(kff.class, fqe.a);
        p54Var.a(sff.class, yqe.a);
        p54Var.a(abf.class, hge.a);
        p54Var.a(zef.class, bpe.a);
        p54Var.a(off.class, nqe.a);
        p54Var.a(nef.class, xne.a);
        p54Var.a(jdf.class, ple.a);
        p54Var.a(ldf.class, vle.a);
        p54Var.a(ece.class, kle.a);
        p54Var.a(odf.class, bme.a);
        p54Var.a(ohf.class, ite.a);
        p54Var.a(mhf.class, tse.a);
        p54Var.a(ivd.class, x5e.a);
        p54Var.a(mof.class, x9f.a);
        p54Var.a(pof.class, daf.a);
        p54Var.a(nof.class, aaf.a);
        p54Var.a(xaf.class, xfe.a);
        p54Var.a(ucf.class, xje.a);
        p54Var.a(rcf.class, rje.a);
        p54Var.a(pcf.class, mje.a);
        p54Var.a(ojf.class, bze.a);
        p54Var.a(rjf.class, lze.a);
        p54Var.a(qjf.class, hze.a);
        p54Var.a(byd.class, g8e.a);
        p54Var.a(vxd.class, n8e.a);
        p54Var.a(wjf.class, zze.a);
        p54Var.a(akf.class, p0f.a);
        p54Var.a(xjf.class, f0f.a);
        p54Var.a(zjf.class, l0f.a);
        p54Var.a(ozd.class, z8e.a);
        p54Var.a(kzd.class, f9e.a);
        p54Var.a(onf.class, w8f.a);
        p54Var.a(nnf.class, t8f.a);
        p54Var.a(jof.class, q9f.a);
        p54Var.a(kof.class, u9f.a);
        p54Var.a(xkf.class, b2f.a);
        p54Var.a(clf.class, p2f.a);
        p54Var.a(zkf.class, f2f.a);
        p54Var.a(alf.class, j2f.a);
        p54Var.a(cff.class, ope.a);
        p54Var.a(q0e.class, rae.a);
        p54Var.a(l0e.class, xae.a);
        p54Var.a(jcf.class, ipe.a);
        p54Var.a(sef.class, soe.a);
        p54Var.a(ckf.class, u0f.a);
        p54Var.a(gkf.class, f1f.a);
        p54Var.a(ekf.class, b1f.a);
        p54Var.a(a0e.class, i9e.a);
        p54Var.a(wzd.class, p9e.a);
        p54Var.a(zif.class, vwe.a);
        p54Var.a(bjf.class, zwe.a);
        p54Var.a(cjf.class, dxe.a);
        p54Var.a(v9.class, o7e.a);
        p54Var.a(bxd.class, t7e.a);
        p54Var.a(kif.class, gwe.a);
        p54Var.a(lif.class, lwe.a);
        p54Var.a(yif.class, rwe.a);
        p54Var.a(wwd.class, e7e.a);
        p54Var.a(rwd.class, j7e.a);
        p54Var.a(ejf.class, ixe.a);
        p54Var.a(fjf.class, kxe.a);
        p54Var.a(hjf.class, oxe.a);
        p54Var.a(ijf.class, rxe.a);
        p54Var.a(qxd.class, x7e.a);
        p54Var.a(lxd.class, c8e.a);
        p54Var.a(knf.class, j8f.a);
        p54Var.a(jnf.class, m8f.a);
        p54Var.a(uff.class, dre.a);
        p54Var.a(zff.class, nre.a);
        p54Var.a(wff.class, ire.a);
        p54Var.a(bgf.class, rre.a);
        p54Var.a(bmf.class, r5f.a);
        p54Var.a(dmf.class, x5f.a);
        p54Var.a(z2e.class, zde.a);
        p54Var.a(s2e.class, dee.a);
        p54Var.a(pnf.class, a9f.a);
        p54Var.a(vlf.class, a5f.a);
        p54Var.a(xlf.class, f5f.a);
        p54Var.a(m2e.class, ode.a);
        p54Var.a(f2e.class, sde.a);
        p54Var.a(lnf.class, p8f.a);
        p54Var.a(iif.class, que.a);
        p54Var.a(hif.class, bwe.a);
        p54Var.a(cif.class, pve.a);
        p54Var.a(bif.class, jve.a);
        p54Var.a(eif.class, sve.a);
        p54Var.a(fif.class, xve.a);
        p54Var.a(aif.class, fve.a);
        p54Var.a(vhf.class, lue.a);
        p54Var.a(yhf.class, bve.a);
        p54Var.a(xhf.class, wue.a);
        p54Var.a(ljf.class, tye.a);
        p54Var.a(xdf.class, vme.a);
        p54Var.a(kjf.class, lye.a);
        p54Var.a(njf.class, wye.a);
        p54Var.a(udf.class, rme.a);
        p54Var.a(aef.class, ane.a);
        p54Var.a(hnf.class, a8f.a);
        p54Var.a(fmf.class, b6f.a);
        p54Var.a(vnf.class, k9f.a);
        p54Var.a(tmf.class, k6f.a);
        p54Var.a(qmf.class, e6f.a);
        p54Var.a(snf.class, d9f.a);
        p54Var.a(a4e.class, hee.a);
        p54Var.a(q3e.class, oee.a);
        p54Var.a(tnf.class, g9f.a);
        p54Var.a(sdf.class, hme.a);
    }

    @Override // lkb
    public final int B(cr4 cr4Var) {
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
    public final Object C(kl4 kl4Var, xy2 xy2Var) {
        fu5 fu5Var;
        int i;
        kl4 kl4Var2;
        ?? r8;
        if (xy2Var instanceof fu5) {
            fu5Var = (fu5) xy2Var;
            int i2 = fu5Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                fu5Var.d = i2 - TLObject.FLAG_31;
                Object obj = fu5Var.b;
                i = fu5Var.d;
                String str = "";
                sz2 sz2Var = sz2.a;
                if (i != 0) {
                    j4f.b(obj);
                    jl4 jl4Var = (jl4) kl4Var;
                    Task f2 = jl4Var.f();
                    try {
                        f2.getClass();
                        fu5Var.a = jl4Var;
                        fu5Var.d = 1;
                        Object a = r6f.a(f2, fu5Var);
                        if (a != sz2Var) {
                            kl4Var = jl4Var;
                            obj = a;
                        }
                    } catch (Exception e2) {
                        kl4Var = jl4Var;
                        e = e2;
                        Log.w("FirebaseSessions", "Error getting authentication token.", e);
                        kl4Var2 = kl4Var;
                        r8 = "";
                        Task e3 = ((jl4) kl4Var2).e();
                        e3.getClass();
                        fu5Var.a = r8;
                        fu5Var.d = 2;
                        obj = r6f.a(e3, fu5Var);
                        kl4Var = r8;
                    }
                    return sz2Var;
                }
                if (i != 1) {
                    if (i != 2) {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ?? r82 = (String) fu5Var.a;
                    j4f.b(obj);
                    kl4Var = r82;
                    String str2 = (String) obj;
                    ?? r83 = kl4Var;
                    if (str2 != null) {
                        str = str2;
                        r83 = kl4Var;
                    }
                    return new gu5(str, r83);
                }
                kl4 kl4Var3 = (kl4) fu5Var.a;
                j4f.b(obj);
                kl4Var = kl4Var3;
                String str3 = ((wa0) obj).a;
                str3.getClass();
                kl4 kl4Var4 = kl4Var;
                r8 = str3;
                kl4Var2 = kl4Var4;
                Task e32 = ((jl4) kl4Var2).e();
                e32.getClass();
                fu5Var.a = r8;
                fu5Var.d = 2;
                obj = r6f.a(e32, fu5Var);
                kl4Var = r8;
            }
        }
        fu5Var = new fu5(this, xy2Var);
        Object obj2 = fu5Var.b;
        i = fu5Var.d;
        String str4 = "";
        sz2 sz2Var2 = sz2.a;
        if (i != 0) {
        }
        String str32 = ((wa0) obj2).a;
        str32.getClass();
        kl4 kl4Var42 = kl4Var;
        r8 = str32;
        kl4Var2 = kl4Var42;
        Task e322 = ((jl4) kl4Var2).e();
        e322.getClass();
        fu5Var.a = r8;
        fu5Var.d = 2;
        obj2 = r6f.a(e322, fu5Var);
        kl4Var = r8;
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
    public final Object P(List list, q93 q93Var, xy2 xy2Var) {
        v83 v83Var;
        int i;
        List list2;
        Iterator it;
        yd9 yd9Var;
        Throwable th;
        if (xy2Var instanceof v83) {
            v83Var = (v83) xy2Var;
            int i2 = v83Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                v83Var.e = i2 - TLObject.FLAG_31;
                Object obj = v83Var.c;
                i = v83Var.e;
                Object obj2 = sz2.a;
                if (i != 0) {
                    j4f.b(obj);
                    ArrayList arrayList = new ArrayList();
                    x83 x83Var = new x83(list, arrayList, null);
                    v83Var.a = arrayList;
                    v83Var.e = 1;
                    if (q93Var.a(x83Var, v83Var) != obj2) {
                        list2 = arrayList;
                    }
                    return obj2;
                }
                if (i != 1) {
                    if (i != 2) {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = v83Var.b;
                    yd9Var = (yd9) v83Var.a;
                    try {
                        j4f.b(obj);
                    } catch (Throwable th2) {
                        Object obj3 = yd9Var.a;
                        if (obj3 == null) {
                            yd9Var.a = th2;
                        } else {
                            gre.a((Throwable) obj3, th2);
                        }
                    }
                    while (it.hasNext()) {
                        lu4 lu4Var = (lu4) it.next();
                        v83Var.a = yd9Var;
                        v83Var.b = it;
                        v83Var.e = 2;
                        if (lu4Var.invoke(v83Var) == obj2) {
                            return obj2;
                        }
                    }
                    th = (Throwable) yd9Var.a;
                    if (th == null) {
                        return ffc.a;
                    }
                    throw th;
                }
                list2 = (List) v83Var.a;
                j4f.b(obj);
                yd9 yd9Var2 = new yd9();
                it = list2.iterator();
                yd9Var = yd9Var2;
                while (it.hasNext()) {
                }
                th = (Throwable) yd9Var.a;
                if (th == null) {
                }
            }
        }
        v83Var = new v83(this, xy2Var);
        Object obj4 = v83Var.c;
        i = v83Var.e;
        Object obj22 = sz2.a;
        if (i != 0) {
        }
        yd9 yd9Var22 = new yd9();
        it = list2.iterator();
        yd9Var = yd9Var22;
        while (it.hasNext()) {
        }
        th = (Throwable) yd9Var.a;
        if (th == null) {
        }
    }

    @Override // q22
    public final void R() {
        byte b2 = this.a;
    }

    @Override // js2
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 3:
                return new d36((lhe) rn2Var.b(lhe.class), (r74) rn2Var.b(r74.class));
            default:
                return new dfd();
        }
    }

    @Override // e84
    public final Map b(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // q22
    public final void b0() {
        byte b2 = this.a;
    }

    @Override // a40
    public final void c(String str) {
        if (d21.a) {
            ue4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override // e84
    public final d84 d() {
        throw new IllegalStateException();
    }

    @Override // eea
    public final Object e() {
        return e;
    }

    @Override // q22
    public final void e0(Object obj) {
        byte b2 = this.a;
    }

    @Override // e84
    public final fu4 f(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // q22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override // e84
    public final byte[] g() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // d29
    public final Object get() {
        return oxb.a;
    }

    @Override // e84
    public final void h(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // lkb
    public final boolean k(cr4 cr4Var) {
        return false;
    }

    @Override // eea
    public final void m(Object obj, oec oecVar) {
        byte[] bytes = l06.d.b(xea.Companion.serializer(), (xea) obj).getBytes(ll1.a);
        bytes.getClass();
        oecVar.a.write(bytes);
    }

    @Override // q22
    public final void n(p1 p1Var) {
        byte b2 = this.a;
        p1Var.run();
    }

    @Override // e84
    public final byte[] o(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // q22
    public final void p0(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override // eea
    public final Object q(FileInputStream fileInputStream) {
        try {
            l06 l06Var = l06.d;
            String str = new String(t1e.b(fileInputStream), ll1.a);
            jqf jqfVar = l06Var.b;
            return (xea) l06Var.a(xea.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new wz2("Cannot parse session configs", e2);
        }
    }

    @Override // e84
    public final void r(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // a40
    public final void s(String str, Throwable th) {
        ue4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override // e84
    public final c84 t(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override // q22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override // e84
    public final int u() {
        return 1;
    }

    @Override // lkb
    public final nkb w(cr4 cr4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // q22
    public final boolean x() {
        byte b2 = this.a;
        return false;
    }

    @Override // e84
    public final boolean z(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // q22
    public final boolean z0() {
        byte b2 = this.a;
        return false;
    }

    @Override // sje
    public final cme zzb(Class cls) {
        if (!kde.class.isAssignableFrom(cls)) {
            nf6.i("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (cme) kde.h(cls.asSubclass(kde.class)).d(3);
        } catch (Exception e2) {
            qkc.f("Unable to get message info for ".concat(cls.getName()), e2);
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

    @Override // vz8
    public final void D() {
    }

    @Override // emc
    public final void onFirstFrameRendered() {
    }

    @Override // emc
    public final void p() {
    }

    @Override // e84
    public final void release() {
    }

    @Override // emc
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

    @Override // emc
    public final void a(hmc hmcVar) {
    }

    @Override // e84
    public final void j(byte[] bArr) {
    }

    @Override // e84
    public final void l(rfd rfdVar) {
    }

    @Override // vz8
    public final void i(int i, Serializable serializable) {
    }

    @Override // e84
    public final void v(byte[] bArr, nl8 nl8Var) {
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
