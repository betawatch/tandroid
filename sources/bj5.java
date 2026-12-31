// default package

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import android.webkit.WebView;
import java.lang.reflect.Array;
import java.nio.ShortBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bj5 implements tx2, l8g, ar2, vlh, z40, m50, v19, vnf, ocg, um0, rta, ac2, jx7, tl1 {
    public static bj5 I;
    public final /* synthetic */ byte a;
    public static final /* synthetic */ bj5 b = new bj5(1);
    public static final String[] c = new String[0];
    public static final bj5 d = new bj5(3);
    public static final /* synthetic */ bj5 e = new bj5(4);
    public static final bj5 f = new bj5(5);
    public static final bj5 h = new bj5(6);
    public static final bj5 n = new bj5(7);
    public static final bj5 r = new bj5(8);
    public static final bj5 s = new bj5(9);
    public static final bj5 w = new bj5(10);
    public static final bj5 x = new bj5(11);
    public static final bj5 y = new bj5(12);
    public static final bj5 H = new bj5(13);

    public /* synthetic */ bj5(byte b2) {
        this.a = b2;
    }

    public static byte[][] E(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static il0 z(byte[][] bArr, int i) {
        if (i < 0) {
            qf6.j(loa.k(i, "Negative margin is not allowed: "));
            return null;
        }
        long j = i << 1;
        long length = bArr[0].length + j;
        long length2 = bArr.length + j;
        if (length > 2147483647L || length2 > 2147483647L) {
            qf6.j(loa.k(i, "Margin too large: "));
            return null;
        }
        int i2 = (int) length2;
        il0 il0Var = new il0((int) length, i2);
        Arrays.fill(il0Var.d, 0);
        int i3 = (i2 - i) - 1;
        int i4 = 0;
        while (i4 < bArr.length) {
            byte[] bArr2 = bArr[i4];
            for (int i5 = 0; i5 < bArr[0].length; i5++) {
                if (bArr2[i5] == 1) {
                    il0Var.d(i5 + i, i3);
                }
            }
            i4++;
            i3--;
        }
        return il0Var;
    }

    @Override // ac2
    public final boolean B0(long j) {
        return false;
    }

    public final void C(v44 v44Var) {
        v44Var.a(zii.class, yth.a);
        v44Var.a(gqi.class, obi.a);
        v44Var.a(cji.class, buh.a);
        v44Var.a(jji.class, nuh.a);
        v44Var.a(eji.class, huh.a);
        v44Var.a(hji.class, ruh.a);
        v44Var.a(dfi.class, umh.a);
        v44Var.a(afi.class, pmh.a);
        v44Var.a(ihi.class, wrh.a);
        v44Var.a(epi.class, g9i.a);
        v44Var.a(yei.class, jmh.a);
        v44Var.a(wei.class, emh.a);
        v44Var.a(sli.class, t1i.a);
        v44Var.a(kri.class, mqh.a);
        v44Var.a(xgi.class, yqh.a);
        v44Var.a(eog.class, gqh.a);
        v44Var.a(jei.class, z1i.a);
        v44Var.a(bpi.class, t8i.a);
        v44Var.a(cpi.class, x8i.a);
        v44Var.a(zoi.class, p8i.a);
        v44Var.a(sji.class, ewh.a);
        v44Var.a(iri.class, gih.a);
        v44Var.a(tji.class, iwh.a);
        v44Var.a(fmi.class, m3i.a);
        v44Var.a(umi.class, w3i.a);
        v44Var.a(imi.class, t3i.a);
        v44Var.a(hmi.class, q3i.a);
        v44Var.a(hni.class, w5i.a);
        v44Var.a(jni.class, a6i.a);
        v44Var.a(mni.class, h6i.a);
        v44Var.a(kni.class, c6i.a);
        v44Var.a(rji.class, awh.a);
        v44Var.a(nni.class, n6i.a);
        v44Var.a(pni.class, p6i.a);
        v44Var.a(qni.class, t6i.a);
        v44Var.a(sni.class, y6i.a);
        v44Var.a(yni.class, l7i.a);
        v44Var.a(wni.class, p7i.a);
        v44Var.a(gni.class, v4i.a);
        v44Var.a(qhi.class, vsh.a);
        v44Var.a(dni.class, f5i.a);
        v44Var.a(bni.class, z4i.a);
        v44Var.a(eni.class, s5i.a);
        v44Var.a(dpi.class, b9i.a);
        v44Var.a(pqi.class, ici.a);
        v44Var.a(wdi.class, wjh.a);
        v44Var.a(qdi.class, zih.a);
        v44Var.a(bdi.class, rih.a);
        v44Var.a(udi.class, ejh.a);
        v44Var.a(cei.class, jkh.a);
        v44Var.a(ydi.class, dkh.a);
        v44Var.a(eei.class, pkh.a);
        v44Var.a(ljf.class, vkh.a);
        v44Var.a(iei.class, alh.a);
        v44Var.a(kei.class, hlh.a);
        v44Var.a(mei.class, llh.a);
        v44Var.a(j7h.class, khh.a);
        v44Var.a(w7h.class, whh.a);
        v44Var.a(p7h.class, rhh.a);
        v44Var.a(mhi.class, lsh.a);
        v44Var.a(ffi.class, anh.a);
        v44Var.a(zxg.class, f8h.a);
        v44Var.a(txg.class, k8h.a);
        v44Var.a(lgi.class, iph.a);
        v44Var.a(iyg.class, q8h.a);
        v44Var.a(eyg.class, v8h.a);
        v44Var.a(i1h.class, vah.a);
        v44Var.a(k0h.class, yah.a);
        v44Var.a(tyg.class, z8h.a);
        v44Var.a(nyg.class, e9h.a);
        v44Var.a(l2h.class, zbh.a);
        v44Var.a(i2h.class, och.a);
        v44Var.a(i3h.class, kdh.a);
        v44Var.a(b3h.class, pdh.a);
        v44Var.a(d7h.class, ygh.a);
        v44Var.a(m6h.class, ehh.a);
        v44Var.a(u3h.class, vdh.a);
        v44Var.a(o3h.class, beh.a);
        v44Var.a(f4h.class, geh.a);
        v44Var.a(y3h.class, nfh.a);
        v44Var.a(ari.class, p9i.a);
        v44Var.a(rqi.class, fnh.a);
        v44Var.a(wqi.class, uvh.a);
        v44Var.a(vqi.class, nvh.a);
        v44Var.a(tqi.class, qqh.a);
        v44Var.a(zqi.class, n9i.a);
        v44Var.a(xqi.class, l9i.a);
        v44Var.a(bri.class, aai.a);
        v44Var.a(uqi.class, csh.a);
        v44Var.a(hri.class, pci.a);
        v44Var.a(fri.class, tci.a);
        v44Var.a(dri.class, lci.a);
        v44Var.a(gpi.class, fai.a);
        v44Var.a(khi.class, hsh.a);
        v44Var.a(shi.class, ath.a);
        v44Var.a(adi.class, lih.a);
        v44Var.a(ygi.class, drh.a);
        v44Var.a(ohi.class, psh.a);
        v44Var.a(ngi.class, zph.a);
        v44Var.a(kfi.class, snh.a);
        v44Var.a(mfi.class, xnh.a);
        v44Var.a(hfi.class, nnh.a);
        v44Var.a(pfi.class, doh.a);
        v44Var.a(oji.class, kvh.a);
        v44Var.a(mji.class, vuh.a);
        v44Var.a(nxg.class, b8h.a);
        v44Var.a(kqi.class, ybi.a);
        v44Var.a(nqi.class, eci.a);
        v44Var.a(lqi.class, bci.a);
        v44Var.a(xci.class, bih.a);
        v44Var.a(uei.class, amh.a);
        v44Var.a(rei.class, ulh.a);
        v44Var.a(pei.class, plh.a);
        v44Var.a(nli.class, d1i.a);
        v44Var.a(qli.class, n1i.a);
        v44Var.a(pli.class, j1i.a);
        v44Var.a(iv5.class, kah.a);
        v44Var.a(a0h.class, rah.a);
        v44Var.a(uli.class, c2i.a);
        v44Var.a(yli.class, s2i.a);
        v44Var.a(vli.class, i2i.a);
        v44Var.a(xli.class, o2i.a);
        v44Var.a(s1h.class, dbh.a);
        v44Var.a(o1h.class, jbh.a);
        v44Var.a(mpi.class, wai.a);
        v44Var.a(lpi.class, tai.a);
        v44Var.a(hqi.class, rbi.a);
        v44Var.a(iqi.class, vbi.a);
        v44Var.a(vmi.class, d4i.a);
        v44Var.a(ani.class, r4i.a);
        v44Var.a(xmi.class, h4i.a);
        v44Var.a(ymi.class, l4i.a);
        v44Var.a(chi.class, qrh.a);
        v44Var.a(u2h.class, vch.a);
        v44Var.a(p2h.class, bdh.a);
        v44Var.a(ahi.class, krh.a);
        v44Var.a(rgi.class, uqh.a);
        v44Var.a(ami.class, x2i.a);
        v44Var.a(emi.class, i3i.a);
        v44Var.a(cmi.class, e3i.a);
        v44Var.a(e2h.class, mbh.a);
        v44Var.a(a2h.class, tbh.a);
        v44Var.a(yki.class, xyh.a);
        v44Var.a(ali.class, bzh.a);
        v44Var.a(bli.class, fzh.a);
        v44Var.a(mzg.class, s9h.a);
        v44Var.a(gzg.class, x9h.a);
        v44Var.a(jki.class, iyh.a);
        v44Var.a(kki.class, nyh.a);
        v44Var.a(xki.class, tyh.a);
        v44Var.a(bzg.class, i9h.a);
        v44Var.a(wyg.class, n9h.a);
        v44Var.a(dli.class, kzh.a);
        v44Var.a(eli.class, mzh.a);
        v44Var.a(gli.class, qzh.a);
        v44Var.a(hli.class, tzh.a);
        v44Var.a(y9.class, bah.a);
        v44Var.a(rzg.class, gah.a);
        v44Var.a(ipi.class, lai.a);
        v44Var.a(hpi.class, nai.a);
        v44Var.a(uhi.class, fth.a);
        v44Var.a(zhi.class, pth.a);
        v44Var.a(whi.class, kth.a);
        v44Var.a(bii.class, tth.a);
        v44Var.a(zni.class, t7i.a);
        v44Var.a(boi.class, y7i.a);
        v44Var.a(d5h.class, dgh.a);
        v44Var.a(w4h.class, hgh.a);
        v44Var.a(npi.class, abi.a);
        v44Var.a(tni.class, b7i.a);
        v44Var.a(vni.class, g7i.a);
        v44Var.a(q4h.class, sfh.a);
        v44Var.a(j4h.class, wfh.a);
        v44Var.a(jpi.class, qai.a);
        v44Var.a(hki.class, swh.a);
        v44Var.a(gki.class, dyh.a);
        v44Var.a(ieh.class, rxh.a);
        v44Var.a(bki.class, lxh.a);
        v44Var.a(dki.class, uxh.a);
        v44Var.a(eki.class, zxh.a);
        v44Var.a(aki.class, hxh.a);
        v44Var.a(vji.class, nwh.a);
        v44Var.a(yji.class, dxh.a);
        v44Var.a(xji.class, ywh.a);
        v44Var.a(kli.class, v0i.a);
        v44Var.a(yfi.class, xoh.a);
        v44Var.a(jli.class, n0i.a);
        v44Var.a(mli.class, y0i.a);
        v44Var.a(vfi.class, toh.a);
        v44Var.a(bgi.class, cph.a);
        v44Var.a(fpi.class, cai.a);
        v44Var.a(doi.class, c8i.a);
        v44Var.a(tpi.class, lbi.a);
        v44Var.a(roi.class, m8i.a);
        v44Var.a(ooi.class, g8i.a);
        v44Var.a(qpi.class, ebi.a);
        v44Var.a(f6h.class, lgh.a);
        v44Var.a(v5h.class, sgh.a);
        v44Var.a(rpi.class, hbi.a);
        v44Var.a(tfi.class, joh.a);
    }

    @Override // um0
    public final int C0() {
        return 0;
    }

    @Override // um0
    public final float D0() {
        return -1.0f;
    }

    @Override // ac2
    public final boolean F1(pn pnVar) {
        return false;
    }

    @Override // ac2
    public final boolean H() {
        return false;
    }

    @Override // um0
    public final float H0() {
        return -1.0f;
    }

    @Override // ac2
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        return false;
    }

    @Override // tl1
    public final e I() {
        return null;
    }

    @Override // ac2
    public final boolean K() {
        return false;
    }

    @Override // ac2
    public final mj8 L1() {
        return null;
    }

    @Override // ac2
    public final int M() {
        return 0;
    }

    @Override // ac2
    public final boolean N1(long j) {
        return false;
    }

    @Override // ac2
    public final int O(hc2 hc2Var) {
        return 0;
    }

    @Override // ac2
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        return false;
    }

    @Override // ac2
    public final fv1 R() {
        return null;
    }

    @Override // ac2
    public final boolean R1(z77 z77Var) {
        return true;
    }

    @Override // ac2
    public final String S0(hc2 hc2Var) {
        return null;
    }

    @Override // vnf
    public final boolean T() {
        m60 m60Var = ave.X4;
        if (m60Var == null) {
            m60Var = new m60();
            ave.X4 = m60Var;
        }
        return m60Var.i != null;
    }

    @Override // tl1
    public final boolean T0(wl1 wl1Var, float f2, float f3) {
        return false;
    }

    @Override // ac2
    public final boolean U(hc2 hc2Var, toc tocVar) {
        return false;
    }

    @Override // ac2
    public final boolean U1(hc2 hc2Var) {
        return false;
    }

    @Override // ac2
    public final boolean X() {
        return false;
    }

    @Override // ac2
    public final CharacterStyle Y(hc2 hc2Var) {
        return null;
    }

    @Override // tl1
    public final long a() {
        return 0L;
    }

    @Override // um0
    public final int a0() {
        return 0;
    }

    @Override // tl1
    public final long b() {
        return 0L;
    }

    @Override // ac2
    public final boolean b0() {
        return false;
    }

    @Override // ac2
    public final boolean c() {
        return false;
    }

    @Override // um0
    public final float c1() {
        return 0.0f;
    }

    @Override // l8g
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // z40
    public final void d(String str) {
        if (n21.a) {
            qe4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override // ac2
    public final boolean d2(int i) {
        return false;
    }

    @Override // z40
    public final void e(String str, Throwable th) {
        qe4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override // jx7
    public final long f(ec3 ec3Var) {
        return -1L;
    }

    @Override // um0
    public final int f1() {
        return 0;
    }

    @Override // m50
    public final void g(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            m50.o.g(shortBuffer, i, shortBuffer2, i2, i3);
            return;
        }
        if (i > i2) {
            m50.m.g(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            qf6.j("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override // ac2
    public final boolean g1(hc2 hc2Var, p1d p1dVar, boolean z) {
        return false;
    }

    @Override // ac2
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        return false;
    }

    @Override // w19
    public final Object get() {
        return qye.a;
    }

    @Override // l8g
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // jx7
    public final a3a h() {
        return new ke0(-9223372036854775807L);
    }

    @Override // ac2
    public final boolean h1() {
        return false;
    }

    @Override // ac2, tl1
    public final boolean i() {
        byte b2 = this.a;
        return true;
    }

    @Override // ac2
    public final /* synthetic */ boolean i1(z77 z77Var) {
        return vp1.a(z77Var);
    }

    @Override // um0
    public final int j() {
        return 0;
    }

    @Override // ac2
    public final boolean j0(hc2 hc2Var, boolean z) {
        return false;
    }

    @Override // ac2
    public final boolean j1(hc2 hc2Var, int i) {
        return false;
    }

    @Override // ac2
    public final bte j2() {
        return null;
    }

    @Override // l8g
    public final String[] l0() {
        return c;
    }

    @Override // um0
    public final int o1() {
        return 0;
    }

    @Override // ar2
    public final Object p0(hm2 hm2Var) {
        return new w26((pjh) hm2Var.b(pjh.class), (w64) hm2Var.b(w64.class));
    }

    @Override // ac2
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        return false;
    }

    @Override // rta
    public final StackTraceElement[] r(StackTraceElement[] stackTraceElementArr) {
        int i;
        HashMap hashMap = new HashMap();
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTraceElementArr.length];
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < stackTraceElementArr.length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i2];
            Integer num = (Integer) hashMap.get(stackTraceElement);
            if (num != null) {
                int intValue = num.intValue();
                int i5 = i2 - intValue;
                if (i2 + i5 <= stackTraceElementArr.length) {
                    for (int i6 = 0; i6 < i5; i6++) {
                        if (stackTraceElementArr[intValue + i6].equals(stackTraceElementArr[i2 + i6])) {
                        }
                    }
                    int intValue2 = i2 - num.intValue();
                    if (i4 < 10) {
                        System.arraycopy(stackTraceElementArr, i2, stackTraceElementArr2, i3, intValue2);
                        i3 += intValue2;
                        i4++;
                    }
                    i = (intValue2 - 1) + i2;
                    hashMap.put(stackTraceElement, Integer.valueOf(i2));
                    i2 = i + 1;
                }
            }
            stackTraceElementArr2[i3] = stackTraceElementArr[i2];
            i3++;
            i4 = 1;
            i = i2;
            hashMap.put(stackTraceElement, Integer.valueOf(i2));
            i2 = i + 1;
        }
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i3];
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i3);
        return i3 < stackTraceElementArr.length ? stackTraceElementArr3 : stackTraceElementArr;
    }

    @Override // ac2
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        j4h.u(hc2Var.getContext(), str);
    }

    @Override // vnf
    public final void t0(boolean z, float[] fArr) {
        m60 m60Var = ave.X4;
        if (m60Var == null) {
            m60Var = new m60();
            ave.X4 = m60Var;
        }
        m60Var.d(z, fArr);
    }

    @Override // ac2
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        return false;
    }

    @Override // ac2
    public final String u(long j) {
        return null;
    }

    @Override // ac2
    public final boolean w0(hc2 hc2Var) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:172:0x02f0, code lost:
    
        r2 = r2 - r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0327, code lost:
    
        if (r2 != 0) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0329, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x032a, code lost:
    
        if (r25 == false) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x032c, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x033e, code lost:
    
        if (r0 != null) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0340, code lost:
    
        if (r2 == 1) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0346, code lost:
    
        r14 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0348, code lost:
    
        if (r14 != 0) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x034a, code lost:
    
        r1 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x034c, code lost:
    
        if (r25 == false) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x034e, code lost:
    
        q08.b(r3, 1, r1, r7, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0365, code lost:
    
        r3 = r3 + r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0352, code lost:
    
        q08.a(1, r1, r5, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0358, code lost:
    
        if (r25 == false) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x035a, code lost:
    
        q08.b(r3, r2, r14, r7, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0362, code lost:
    
        r14 = 1;
        r26 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x035e, code lost:
    
        q08.a(r0.length, r14, r5, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0356, code lost:
    
        r14 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0344, code lost:
    
        if (r0.length != 1) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x032f, code lost:
    
        r0 = r7.subSequence(r3, r3 + r2).toString().getBytes(r13);
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x05a0 A[LOOP:16: B:307:0x059e->B:308:0x05a0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0664  */
    @Override // ocg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final il0 x(String str, ug0 ug0Var, EnumMap enumMap) {
        int i;
        q44 q44Var;
        int i2;
        yu3 xt2Var;
        gl1 a;
        boolean z;
        String str2;
        long j;
        char c2;
        char c3;
        boolean z2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int[][] iArr;
        int i8;
        boolean z3;
        boolean z4;
        int i9;
        int i10;
        String str3;
        int i11;
        int i12;
        int i13;
        char charAt;
        if (ug0Var != ug0.c) {
            qf6.i(ug0Var, "Can only encode PDF_417, but got ");
            return null;
        }
        q44 q44Var2 = q44.d;
        boolean parseBoolean = enumMap.containsKey(q44Var2) ? Boolean.parseBoolean(enumMap.get(q44Var2).toString()) : false;
        q44 q44Var3 = q44.e;
        if (enumMap.containsKey(q44Var3)) {
            String obj = enumMap.get(q44Var3).toString();
            if (obj == null) {
                scg.i("Name is null");
            } else if (!obj.equals("AUTO")) {
                if (obj.equals("TEXT")) {
                    i = 2;
                } else if (obj.equals("BYTE")) {
                    i = 3;
                } else if (obj.equals("NUMERIC")) {
                    i = 4;
                } else {
                    qf6.j("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                }
                q44Var = q44.f;
                if (enumMap.containsKey(q44Var)) {
                    enumMap.get(q44Var).getClass();
                    v8f.e();
                    return null;
                }
                q44 q44Var4 = q44.c;
                if (enumMap.containsKey(q44Var4)) {
                    i2 = Integer.parseInt(enumMap.get(q44Var4).toString());
                    if (i2 < 0) {
                        qf6.j(loa.k(i2, "Negative margin is not allowed: "));
                        return null;
                    }
                } else {
                    i2 = 30;
                }
                q44 q44Var5 = q44.a;
                int parseInt = enumMap.containsKey(q44Var5) ? Integer.parseInt(enumMap.get(q44Var5).toString()) : 2;
                q44 q44Var6 = q44.b;
                Charset forName = enumMap.containsKey(q44Var6) ? Charset.forName(enumMap.get(q44Var6).toString()) : null;
                q44 q44Var7 = q44.h;
                boolean z5 = enumMap.containsKey(q44Var7) && Boolean.parseBoolean(enumMap.get(q44Var7).toString());
                String str4 = "Error correction level must be between 0 and 8!";
                if (parseInt < 0 || parseInt > 8) {
                    qf6.j("Error correction level must be between 0 and 8!");
                    return null;
                }
                int i14 = 1 << (parseInt + 1);
                byte[] bArr = q08.a;
                if (str.isEmpty()) {
                    throw new t50("Empty message not allowed");
                }
                int i15 = 0;
                char c4 = '\n';
                if (2 == i) {
                    int i16 = 0;
                    while (i16 < str.length()) {
                        char charAt2 = str.charAt(i16);
                        if (charAt2 != '\t' && charAt2 != c4 && charAt2 != '\r' && (charAt2 < ' ' || charAt2 > '~')) {
                            StringBuilder sb = new StringBuilder("Non-encodable character detected: ");
                            sb.append(charAt2);
                            sb.append(" (Unicode: ");
                            sb.append((int) charAt2);
                            sb.append(") at position #");
                            throw new t50(loa.l(sb, i16, " - Consider specifying Compaction.AUTO instead of Compaction.TEXT"));
                        }
                        i16++;
                        c4 = '\n';
                    }
                } else if (4 == i) {
                    for (int i17 = 0; i17 < str.length(); i17++) {
                        char charAt3 = str.charAt(i17);
                        if (!q08.h(charAt3)) {
                            StringBuilder sb2 = new StringBuilder("Non-encodable character detected: ");
                            sb2.append(charAt3);
                            sb2.append(" (Unicode: ");
                            sb2.append((int) charAt3);
                            sb2.append(") at position #");
                            throw new t50(loa.l(sb2, i17, " - Consider specifying Compaction.AUTO instead of Compaction.NUMERIC"));
                        }
                    }
                }
                if (forName == null && !z5) {
                    for (int i18 = 0; i18 < str.length(); i18++) {
                        if (str.charAt(i18) > 255) {
                            throw new t50("Non-encodable character detected: " + str.charAt(i18) + " (Unicode: " + ((int) str.charAt(i18)) + ") at position #" + i18 + " - Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
                        }
                    }
                }
                StringBuilder sb3 = new StringBuilder(str.length());
                if (z5) {
                    xt2Var = i == 4 ? new xt2(str, (byte) 3) : new vd1(str, forName);
                } else {
                    xt2Var = new xt2(str, (byte) 3);
                    Charset charset = q08.e;
                    if (forName == null) {
                        forName = charset;
                    } else if (!charset.equals(forName) && (a = gl1.a(forName)) != null) {
                        q08.e(a.a[0], sb3);
                    }
                }
                int length = xt2Var.length();
                int F = qp8.F(i);
                int i19 = 1;
                if (F != 1) {
                    if (F == 2) {
                        z = parseBoolean;
                        str2 = "Error correction level must be between 0 and 8!";
                        if (z5) {
                            q08.b(0, xt2Var.length(), 0, xt2Var, sb3);
                        } else {
                            byte[] bytes = xt2Var.toString().getBytes(forName);
                            i19 = 1;
                            q08.a(bytes.length, 1, sb3, bytes);
                        }
                    } else if (F != 3) {
                        int i20 = 0;
                        int i21 = 0;
                        int i22 = 0;
                        loop2: while (i20 < length) {
                            while (i20 < length) {
                                if (xt2Var.b(i20)) {
                                    q08.e(xt2Var.a(i20), sb3);
                                    i20++;
                                } else {
                                    int length2 = xt2Var.length();
                                    if (i20 < length2) {
                                        int i23 = i15;
                                        for (int i24 = i20; i24 < length2 && !xt2Var.b(i24) && q08.h(xt2Var.charAt(i24)); i24++) {
                                            i23++;
                                        }
                                        i8 = i23;
                                    } else {
                                        i8 = i15;
                                    }
                                    if (i8 >= 13) {
                                        sb3.append((char) 902);
                                        q08.c(xt2Var, i20, i8, sb3);
                                        i20 += i8;
                                        z3 = parseBoolean;
                                        z4 = z5;
                                        str3 = str4;
                                        i9 = i15;
                                        i22 = 2;
                                    } else {
                                        int length3 = xt2Var.length();
                                        z3 = parseBoolean;
                                        int i25 = i20;
                                        while (true) {
                                            z4 = z5;
                                            i9 = i21;
                                            if (i25 >= length3) {
                                                break;
                                            }
                                            int i26 = i15;
                                            while (true) {
                                                i13 = 13;
                                                if (i26 >= 13) {
                                                    break;
                                                }
                                                if (i25 >= length3 || xt2Var.b(i25) || !q08.h(xt2Var.charAt(i25))) {
                                                    break;
                                                }
                                                i26++;
                                                i25++;
                                            }
                                            i13 = 13;
                                            if (i26 >= i13) {
                                                i10 = (i25 - i20) - i26;
                                                break;
                                            }
                                            if (i26 <= 0) {
                                                if (xt2Var.b(i25) || ((charAt = xt2Var.charAt(i25)) != '\t' && charAt != '\n' && charAt != '\r' && (charAt < ' ' || charAt > '~'))) {
                                                    break;
                                                }
                                                i25++;
                                            }
                                            z5 = z4;
                                            i21 = i9;
                                        }
                                        i10 = i25 - i20;
                                        if (i10 < 5 && i8 != length) {
                                            Charset charset2 = z4 ? null : forName;
                                            CharsetEncoder newEncoder = charset2 == null ? null : charset2.newEncoder();
                                            int length4 = xt2Var.length();
                                            int i27 = i20;
                                            while (true) {
                                                if (i27 >= length4) {
                                                    str3 = str4;
                                                    break;
                                                }
                                                int i28 = i27;
                                                str3 = str4;
                                                int i29 = i15;
                                                while (i29 < 13 && !xt2Var.b(i28) && q08.h(xt2Var.charAt(i28)) && (i28 = i27 + (i29 = i29 + 1)) < length4) {
                                                }
                                                if (i29 >= 13) {
                                                    break;
                                                }
                                                if (newEncoder != null && !newEncoder.canEncode(xt2Var.charAt(i27))) {
                                                    char charAt4 = xt2Var.charAt(i27);
                                                    throw new t50("Non-encodable character detected: " + charAt4 + " (Unicode: " + ((int) charAt4) + ')');
                                                }
                                                i27++;
                                                str4 = str3;
                                            }
                                        } else {
                                            str3 = str4;
                                            i11 = i22;
                                            if (i11 != 0) {
                                                sb3.append((char) 900);
                                                i12 = 0;
                                                i11 = 0;
                                            } else {
                                                i12 = i9;
                                            }
                                            int d2 = q08.d(i20, i10, i12, xt2Var, sb3);
                                            i20 += i10;
                                            i9 = d2;
                                        }
                                        i22 = i11;
                                    }
                                    parseBoolean = z3;
                                    z5 = z4;
                                    i21 = i9;
                                    str4 = str3;
                                    i15 = 0;
                                }
                            }
                            break loop2;
                        }
                        z = parseBoolean;
                        str2 = str4;
                    } else {
                        z = parseBoolean;
                        str2 = "Error correction level must be between 0 and 8!";
                        sb3.append((char) 902);
                        q08.c(xt2Var, 0, length, sb3);
                    }
                    i19 = 1;
                } else {
                    z = parseBoolean;
                    str2 = "Error correction level must be between 0 and 8!";
                    q08.d(0, length, 0, xt2Var, sb3);
                }
                String sb4 = sb3.toString();
                int length5 = sb4.length();
                if (length5 + i14 + i19 > 928) {
                    throw new t50("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
                }
                float f2 = 0.0f;
                int i30 = 2;
                int[] iArr2 = null;
                int i31 = 2;
                while (i31 <= 30 && i31 <= 30) {
                    int i32 = length5 + 1 + i14;
                    int i33 = i32 / i31;
                    int i34 = i33 + 1;
                    if (i31 * i34 < i32 + i31) {
                        i33 = i34;
                    }
                    if (i33 < 3) {
                        j = 928;
                        break;
                    }
                    if (i33 <= 30 && i33 <= 90 && i31 * i33 <= 928) {
                        float f3 = (((i31 * 17) + 69) * 0.357f) / (i33 * 2.0f);
                        if (iArr2 == null || Math.abs(f3 - 3.0f) <= Math.abs(f2 - 3.0f)) {
                            iArr2 = new int[]{i31, i33};
                            f2 = f3;
                        }
                    }
                    int i35 = i31;
                    i31++;
                    i30 = i35;
                }
                j = 928;
                i31 = i30;
                if (iArr2 == null) {
                    int i36 = length5 + 1 + i14;
                    int i37 = i36 / i31;
                    int i38 = i37 + 1;
                    if (i31 * i38 < i36 + i31) {
                        i37 = i38;
                    }
                    if (i37 < 3) {
                        c2 = 0;
                        c3 = 1;
                        iArr2 = new int[]{2, 3};
                        if (iArr2 != null) {
                            throw new t50("Unable to fit message in columns");
                        }
                        int i39 = iArr2[c2];
                        int i40 = iArr2[c3];
                        if (i39 * i40 > j) {
                            throw new t50("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
                        }
                        int i41 = (i39 * i40) - i14 > length5 + 1 ? (r5 - length5) - 1 : 0;
                        int i42 = length5 + i41 + 1;
                        StringBuilder sb5 = new StringBuilder(i42);
                        sb5.append((char) i42);
                        sb5.append(sb4);
                        for (int i43 = 0; i43 < i41; i43++) {
                            sb5.append((char) 900);
                        }
                        String sb6 = sb5.toString();
                        if (parseInt < 0 || parseInt > 8) {
                            qf6.j(str2);
                            return null;
                        }
                        char[] cArr = new char[i14];
                        int length6 = sb6.length();
                        for (int i44 = 0; i44 < length6; i44++) {
                            int i45 = i14 - 1;
                            int charAt5 = (sb6.charAt(i44) + cArr[i45]) % 929;
                            while (true) {
                                iArr = ypg.a;
                                if (i45 >= 1) {
                                    cArr[i45] = (char) ((cArr[i45 - 1] + (929 - ((iArr[parseInt][i45] * charAt5) % 929))) % 929);
                                    i45--;
                                }
                            }
                            cArr[0] = (char) ((929 - ((charAt5 * iArr[parseInt][0]) % 929)) % 929);
                        }
                        StringBuilder sb7 = new StringBuilder(i14);
                        for (int i46 = i14 - 1; i46 >= 0; i46--) {
                            char c5 = cArr[i46];
                            if (c5 != 0) {
                                cArr[i46] = (char) (929 - c5);
                            }
                            sb7.append(cArr[i46]);
                        }
                        String sb8 = sb7.toString();
                        vg0 vg0Var = new vg0();
                        vg0Var.d = new wg0[i40];
                        for (int i47 = 0; i47 < i40; i47++) {
                            ((wg0[]) vg0Var.d)[i47] = new wg0(((i39 + 4) * 17) + 1);
                        }
                        vg0Var.c = i39 * 17;
                        vg0Var.b = i40;
                        vg0Var.a = -1;
                        String concat = sb6.concat(sb8);
                        int i48 = 0;
                        int i49 = 0;
                        while (i48 < i40) {
                            int i50 = i48 % 3;
                            vg0Var.a++;
                            tpg.a(130728, 17, vg0Var.b());
                            if (i50 == 0) {
                                i5 = (i48 / 3) * 30;
                                i3 = qp8.h(i40, 1, 3, i5);
                                i6 = i39 - 1;
                            } else if (i50 == 1) {
                                i5 = (i48 / 3) * 30;
                                int i51 = i40 - 1;
                                i3 = (i51 % 3) + (parseInt * 3) + i5;
                                i6 = i51 / 3;
                            } else {
                                int i52 = (i48 / 3) * 30;
                                i3 = (i39 - 1) + i52;
                                i4 = ((i40 - 1) % 3) + (parseInt * 3) + i52;
                                int[][] iArr3 = tpg.a;
                                tpg.a(iArr3[i50][i3], 17, vg0Var.b());
                                int i53 = i49;
                                for (i7 = 0; i7 < i39; i7++) {
                                    tpg.a(iArr3[i50][concat.charAt(i53)], 17, vg0Var.b());
                                    i53++;
                                }
                                if (z) {
                                    tpg.a(iArr3[i50][i4], 17, vg0Var.b());
                                    tpg.a(260649, 18, vg0Var.b());
                                } else {
                                    tpg.a(260649, 1, vg0Var.b());
                                }
                                i48++;
                                i49 = i53;
                            }
                            i4 = i6 + i5;
                            int[][] iArr32 = tpg.a;
                            tpg.a(iArr32[i50][i3], 17, vg0Var.b());
                            int i532 = i49;
                            while (i7 < i39) {
                            }
                            if (z) {
                            }
                            i48++;
                            i49 = i532;
                        }
                        byte[][] d3 = vg0Var.d(1, 4);
                        if (d3[0].length < d3.length) {
                            d3 = E(d3);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int min = Math.min(0 / d3[0].length, 0 / d3.length);
                        if (min <= 1) {
                            return z(d3, i2);
                        }
                        byte[][] d4 = vg0Var.d(min, min << 2);
                        if (z2) {
                            d4 = E(d4);
                        }
                        return z(d4, i2);
                    }
                }
                c2 = 0;
                c3 = 1;
                if (iArr2 != null) {
                }
            }
            i = 0;
            q44Var = q44.f;
            if (enumMap.containsKey(q44Var)) {
            }
        }
        i = 1;
        q44Var = q44.f;
        if (enumMap.containsKey(q44Var)) {
        }
    }

    @Override // ac2
    public final int x0() {
        return 0;
    }

    @Override // um0
    public final int y0() {
        return 0;
    }

    @Override // ac2
    public final boolean y1() {
        return false;
    }

    @Override // vlh
    public final eoh zzb(Class cls) {
        if (!ofh.class.isAssignableFrom(cls)) {
            qf6.j("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (eoh) ofh.h(cls.asSubclass(ofh.class)).d(3);
        } catch (Exception e2) {
            v8f.h("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    @Override // vlh
    public final boolean zzc(Class cls) {
        return ofh.class.isAssignableFrom(cls);
    }

    @Override // ac2
    public final void E1() {
    }

    @Override // ac2
    public final void W0() {
    }

    @Override // ac2
    public final void Z1() {
    }

    @Override // ac2
    public final void i2() {
    }

    @Override // ac2
    public final void m() {
    }

    @Override // ac2
    public final void s() {
    }

    @Override // ac2
    public final void s0() {
    }

    @Override // ac2
    public final void A(hc2 hc2Var) {
    }

    @Override // ac2
    public final void D(hc2 hc2Var) {
    }

    @Override // ac2
    public final void F0(hc2 hc2Var) {
    }

    @Override // tl1
    public final void J0(wl1 wl1Var) {
    }

    @Override // ac2
    public final void J1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void K1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void N(hc2 hc2Var) {
    }

    @Override // ac2
    public final void N0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void P(hc2 hc2Var) {
    }

    @Override // ac2
    public final void P1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void S(z77 z77Var) {
    }

    @Override // ac2
    public final void U0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void W(int i) {
    }

    @Override // ac2
    public final void X0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void Y0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void Z0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void a2(hc2 hc2Var) {
    }

    @Override // ac2
    public final void d0(z77 z77Var) {
    }

    @Override // ac2
    public final void e0(String str) {
    }

    @Override // ac2
    public final void e1(hc2 hc2Var) {
    }

    @Override // tl1
    public final void g0(long j) {
    }

    @Override // tl1
    public final void h0(kxb kxbVar) {
    }

    @Override // ac2
    public final void i0(hc2 hc2Var) {
    }

    @Override // tl1
    public final void k(wl1 wl1Var) {
    }

    @Override // ac2
    public final void k2(hc2 hc2Var) {
    }

    @Override // ac2
    public final void n1(w77 w77Var) {
    }

    @Override // tl1
    public final void o0(wl1 wl1Var) {
    }

    @Override // tl1
    public final void p(wl1 wl1Var) {
    }

    @Override // ac2
    public final void q(hc2 hc2Var) {
    }

    @Override // jx7
    public final void v(long j) {
    }

    @Override // ac2
    public final void w1(hc2 hc2Var) {
    }

    @Override // tl1
    public final void z0(wl1 wl1Var) {
    }

    @Override // ac2
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
    }

    @Override // ac2
    public final void E0(hc2 hc2Var, boolean z) {
    }

    @Override // ac2
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ac2
    public final void M1(String str, String str2) {
    }

    @Override // tl1
    public final void Q(wl1 wl1Var, int i) {
    }

    @Override // ac2
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // ac2
    public final void f0(hc2 hc2Var, int i) {
    }

    @Override // ac2
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // tl1
    public final void l(wl1 wl1Var, String str) {
    }

    @Override // ac2
    public final void m1(hc2 hc2Var, boolean z) {
    }

    @Override // ac2
    public final void q1(hc2 hc2Var, int i) {
    }

    @Override // ac2
    public final void t(hc2 hc2Var, gfc gfcVar) {
    }

    @Override // ac2
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
    }

    @Override // ac2
    public final void v0(hc2 hc2Var, long j) {
    }

    @Override // ac2
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // tl1
    public final void F(ha2 ha2Var, TLRPC.Document document, dbd dbdVar) {
    }

    @Override // ac2
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    @Override // ac2
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // tl1
    public final void O0(wl1 wl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // ac2
    public final void P0(hc2 hc2Var, float f2, float f3) {
    }

    @Override // ac2
    public final void X1(hc2 hc2Var, float f2, float f3) {
    }

    @Override // ac2
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override // ac2
    public final void d1(hc2 hc2Var, float f2, float f3) {
    }

    @Override // ac2
    public final void m0(hc2 hc2Var, int i, int i2) {
    }

    @Override // tl1
    public final void n(wl1 wl1Var, int i, int i2) {
    }

    @Override // ac2
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override // ac2
    public final void w(hc2 hc2Var, float f2, float f3) {
    }

    @Override // ac2
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    @Override // ac2
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f2, float f3) {
    }

    @Override // ac2
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    @Override // ac2
    public final void r0(hc2 hc2Var, float f2, float f3, boolean z) {
    }

    @Override // ac2
    public final void G(hc2 hc2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // ac2
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // ac2
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f2, float f3) {
    }

    @Override // tl1
    public final void y(wl1 wl1Var, rqc rqcVar, boolean z, float f2, float f3) {
    }

    @Override // ac2
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f2, float f3, boolean z) {
    }

    @Override // ac2
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
