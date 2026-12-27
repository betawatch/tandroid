// default package

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Trace;
import android.view.Surface;
import android.webkit.WebView;
import com.google.firebase.components.ComponentRegistrar;
import java.io.IOException;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class qr5 implements a23, y4f, dv2, qig, t50, i81, ev2, oia, wn0, r8b, g60, v63, nz6 {
    public static final /* synthetic */ qr5 a = new qr5();
    public static final String[] b = new String[0];
    public static final qr5 c = new qr5();
    public static final /* synthetic */ qr5 d = new qr5();
    public static final qr5 e = new qr5();
    public static final qr5 f = new qr5();
    public static final qr5 h = new qr5();
    public static final qr5 n = new qr5();
    public static final qr5 r = new qr5();
    public static final qr5 s = new qr5();
    public static final qr5 w = new qr5();
    public static final qr5 x = new qr5();
    public static final qr5 y = new qr5();

    public static MediaCodec g(dr drVar) {
        String str = ((sz6) drVar.a).a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;
    }

    @Override // wn0
    public final int D1() {
        return 0;
    }

    @Override // wn0
    public final int F0() {
        return 0;
    }

    @Override // g60
    public final void G(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            no6.j("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override // wn0
    public final float I0() {
        return -1.0f;
    }

    @Override // wn0
    public final float J0() {
        return -1.0f;
    }

    @Override // t50
    public final void a(String str) {
        if (z31.a) {
            lk4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override // nz6
    public final oz6 b(dr drVar) {
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = g(drVar);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) drVar.d;
            mediaCodec.configure((MediaFormat) drVar.b, surface, (MediaCrypto) drVar.e, (surface == null && ((sz6) drVar.a).h && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            return new qzb(mediaCodec, (jv6) drVar.f);
        } catch (IOException | RuntimeException e2) {
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e2;
        }
    }

    public final void c(ha4 ha4Var) {
        ha4Var.c(wfh.class, uqg.a);
        ha4Var.c(enh.class, k8h.a);
        ha4Var.c(zfh.class, xqg.a);
        ha4Var.c(ggh.class, jrg.a);
        ha4Var.c(bgh.class, drg.a);
        ha4Var.c(egh.class, nrg.a);
        ha4Var.c(zbh.class, pjg.a);
        ha4Var.c(wbh.class, kjg.a);
        ha4Var.c(feh.class, sog.a);
        ha4Var.c(cmh.class, c6h.a);
        ha4Var.c(ubh.class, ejg.a);
        ha4Var.c(sbh.class, zig.a);
        ha4Var.c(pih.class, pyg.a);
        ha4Var.c(ioh.class, ing.a);
        ha4Var.c(udh.class, ung.a);
        ha4Var.c(mdh.class, cng.a);
        ha4Var.c(qih.class, vyg.a);
        ha4Var.c(zlh.class, p5h.a);
        ha4Var.c(amh.class, u5h.a);
        ha4Var.c(xlh.class, l5h.a);
        ha4Var.c(ogh.class, atg.a);
        ha4Var.c(goh.class, bfg.a);
        ha4Var.c(pgh.class, etg.a);
        ha4Var.c(djh.class, i0h.a);
        ha4Var.c(sjh.class, s0h.a);
        ha4Var.c(gjh.class, p0h.a);
        ha4Var.c(fjh.class, m0h.a);
        ha4Var.c(fkh.class, s2h.a);
        ha4Var.c(hkh.class, x2h.a);
        ha4Var.c(kkh.class, e3h.a);
        ha4Var.c(ikh.class, z2h.a);
        ha4Var.c(gbh.class, wsg.a);
        ha4Var.c(lkh.class, k3h.a);
        ha4Var.c(nkh.class, m3h.a);
        ha4Var.c(okh.class, q3h.a);
        ha4Var.c(qkh.class, v3h.a);
        ha4Var.c(wkh.class, i4h.a);
        ha4Var.c(ukh.class, m4h.a);
        ha4Var.c(ekh.class, r1h.a);
        ha4Var.c(neh.class, rpg.a);
        ha4Var.c(bkh.class, b2h.a);
        ha4Var.c(zjh.class, v1h.a);
        ha4Var.c(ckh.class, o2h.a);
        ha4Var.c(bmh.class, x5h.a);
        ha4Var.c(nnh.class, e9h.a);
        ha4Var.c(sah.class, rgg.a);
        ha4Var.c(mah.class, ufg.a);
        ha4Var.c(x9h.class, mfg.a);
        ha4Var.c(qah.class, zfg.a);
        ha4Var.c(yah.class, ehg.a);
        ha4Var.c(uah.class, ygg.a);
        ha4Var.c(abh.class, khg.a);
        ha4Var.c(dbh.class, qhg.a);
        ha4Var.c(fbh.class, vhg.a);
        ha4Var.c(hbh.class, cig.a);
        ha4Var.c(jbh.class, gig.a);
        ha4Var.c(f4g.class, feg.a);
        ha4Var.c(s4g.class, reg.a);
        ha4Var.c(l4g.class, meg.a);
        ha4Var.c(jeh.class, hpg.a);
        ha4Var.c(bch.class, vjg.a);
        ha4Var.c(vuf.class, b5g.a);
        ha4Var.c(puf.class, g5g.a);
        ha4Var.c(idh.class, emg.a);
        ha4Var.c(evf.class, m5g.a);
        ha4Var.c(avf.class, r5g.a);
        ha4Var.c(dyf.class, r7g.a);
        ha4Var.c(gxf.class, u7g.a);
        ha4Var.c(pvf.class, v5g.a);
        ha4Var.c(jvf.class, a6g.a);
        ha4Var.c(gzf.class, v8g.a);
        ha4Var.c(dzf.class, k9g.a);
        ha4Var.c(d0g.class, fag.a);
        ha4Var.c(wzf.class, kag.a);
        ha4Var.c(z3g.class, tdg.a);
        ha4Var.c(h3g.class, zdg.a);
        ha4Var.c(p0g.class, qag.a);
        ha4Var.c(j0g.class, wag.a);
        ha4Var.c(a1g.class, bbg.a);
        ha4Var.c(t0g.class, icg.a);
        ha4Var.c(ynh.class, l6h.a);
        ha4Var.c(pnh.class, akg.a);
        ha4Var.c(unh.class, qsg.a);
        ha4Var.c(tnh.class, jsg.a);
        ha4Var.c(rnh.class, mng.a);
        ha4Var.c(xnh.class, j6h.a);
        ha4Var.c(vnh.class, h6h.a);
        ha4Var.c(znh.class, w6h.a);
        ha4Var.c(snh.class, yog.a);
        ha4Var.c(foh.class, l9h.a);
        ha4Var.c(doh.class, p9h.a);
        ha4Var.c(boh.class, h9h.a);
        ha4Var.c(emh.class, b7h.a);
        ha4Var.c(heh.class, dpg.a);
        ha4Var.c(peh.class, wpg.a);
        ha4Var.c(w9h.class, gfg.a);
        ha4Var.c(vdh.class, zng.a);
        ha4Var.c(leh.class, lpg.a);
        ha4Var.c(dbg.class, vmg.a);
        ha4Var.c(gch.class, nkg.a);
        ha4Var.c(ich.class, tkg.a);
        ha4Var.c(dch.class, ikg.a);
        ha4Var.c(lch.class, zkg.a);
        ha4Var.c(lgh.class, gsg.a);
        ha4Var.c(jgh.class, rrg.a);
        ha4Var.c(juf.class, x4g.a);
        ha4Var.c(inh.class, u8h.a);
        ha4Var.c(lnh.class, a9h.a);
        ha4Var.c(jnh.class, x8h.a);
        ha4Var.c(t9h.class, weg.a);
        ha4Var.c(rbh.class, vig.a);
        ha4Var.c(obh.class, pig.a);
        ha4Var.c(mbh.class, kig.a);
        ha4Var.c(kih.class, zxg.a);
        ha4Var.c(nih.class, jyg.a);
        ha4Var.c(mih.class, fyg.a);
        ha4Var.c(bxf.class, g7g.a);
        ha4Var.c(wwf.class, n7g.a);
        ha4Var.c(sih.class, yyg.a);
        ha4Var.c(wih.class, nzg.a);
        ha4Var.c(tih.class, ezg.a);
        ha4Var.c(vih.class, jzg.a);
        ha4Var.c(nyf.class, z7g.a);
        ha4Var.c(jyf.class, f8g.a);
        ha4Var.c(kmh.class, s7h.a);
        ha4Var.c(jmh.class, p7h.a);
        ha4Var.c(fnh.class, n8h.a);
        ha4Var.c(gnh.class, r8h.a);
        ha4Var.c(tjh.class, z0h.a);
        ha4Var.c(yjh.class, n1h.a);
        ha4Var.c(vjh.class, d1h.a);
        ha4Var.c(wjh.class, h1h.a);
        ha4Var.c(zdh.class, mog.a);
        ha4Var.c(pzf.class, r9g.a);
        ha4Var.c(kzf.class, x9g.a);
        ha4Var.c(xdh.class, gog.a);
        ha4Var.c(odh.class, qng.a);
        ha4Var.c(yih.class, szg.a);
        ha4Var.c(cjh.class, d0h.a);
        ha4Var.c(ajh.class, zzg.a);
        ha4Var.c(zyf.class, i8g.a);
        ha4Var.c(vyf.class, p8g.a);
        ha4Var.c(vhh.class, tvg.a);
        ha4Var.c(xhh.class, xvg.a);
        ha4Var.c(yhh.class, bwg.a);
        ha4Var.c(iwf.class, o6g.a);
        ha4Var.c(cwf.class, t6g.a);
        ha4Var.c(ghh.class, evg.a);
        ha4Var.c(hhh.class, jvg.a);
        ha4Var.c(uhh.class, pvg.a);
        ha4Var.c(xvf.class, e6g.a);
        ha4Var.c(svf.class, j6g.a);
        ha4Var.c(aih.class, gwg.a);
        ha4Var.c(bih.class, iwg.a);
        ha4Var.c(dih.class, mwg.a);
        ha4Var.c(eih.class, pwg.a);
        ha4Var.c(rwf.class, x6g.a);
        ha4Var.c(w9.class, c7g.a);
        ha4Var.c(gmh.class, g7h.a);
        ha4Var.c(fmh.class, i7h.a);
        ha4Var.c(reh.class, bqg.a);
        ha4Var.c(weh.class, lqg.a);
        ha4Var.c(teh.class, gqg.a);
        ha4Var.c(yeh.class, pqg.a);
        ha4Var.c(xkh.class, q4h.a);
        ha4Var.c(zkh.class, v4h.a);
        ha4Var.c(y1g.class, ycg.a);
        ha4Var.c(r1g.class, cdg.a);
        ha4Var.c(lmh.class, w7h.a);
        ha4Var.c(rkh.class, y3h.a);
        ha4Var.c(tkh.class, d4h.a);
        ha4Var.c(l1g.class, ncg.a);
        ha4Var.c(e1g.class, rcg.a);
        ha4Var.c(hmh.class, l7h.a);
        ha4Var.c(ehh.class, otg.a);
        ha4Var.c(dhh.class, zug.a);
        ha4Var.c(ygh.class, nug.a);
        ha4Var.c(xgh.class, hug.a);
        ha4Var.c(ahh.class, qug.a);
        ha4Var.c(bhh.class, vug.a);
        ha4Var.c(wgh.class, dug.a);
        ha4Var.c(rgh.class, jtg.a);
        ha4Var.c(ugh.class, ztg.a);
        ha4Var.c(tgh.class, utg.a);
        ha4Var.c(hih.class, rxg.a);
        ha4Var.c(uch.class, tlg.a);
        ha4Var.c(gih.class, jxg.a);
        ha4Var.c(jih.class, uxg.a);
        ha4Var.c(rch.class, plg.a);
        ha4Var.c(xch.class, ylg.a);
        ha4Var.c(dmh.class, y6h.a);
        ha4Var.c(blh.class, z4h.a);
        ha4Var.c(rmh.class, h8h.a);
        ha4Var.c(plh.class, i5h.a);
        ha4Var.c(mlh.class, c5h.a);
        ha4Var.c(omh.class, a8h.a);
        ha4Var.c(a3g.class, gdg.a);
        ha4Var.c(q2g.class, ndg.a);
        ha4Var.c(pmh.class, d8h.a);
        ha4Var.c(pch.class, flg.a);
    }

    @Override // y4f
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // ev2
    public final List d(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (pu2 pu2Var : componentRegistrar.getComponents()) {
            String str = pu2Var.a;
            if (str != null) {
                db2 db2Var = new db2((Object) str, (Object) pu2Var, (byte) 9);
                Set set = pu2Var.b;
                Set set2 = pu2Var.c;
                byte b2 = pu2Var.d;
                boolean z = pu2Var.e;
                pu2Var = new pu2(str, set, set2, b2, z ? 1 : 0, db2Var, pu2Var.g);
            }
            arrayList.add(pu2Var);
        }
        return arrayList;
    }

    @Override // i81
    public final byte[] e(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // t50
    public final void f(String str, Throwable th) {
        lk4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override // y4f
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    public Signature[] h(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public boolean i(CharSequence charSequence) {
        return false;
    }

    @Override // wn0
    public final int l() {
        return 0;
    }

    @Override // wn0
    public final int l0() {
        return 0;
    }

    @Override // wn0
    public final float n1() {
        return 0.0f;
    }

    @Override // r8b
    public final StackTraceElement[] o(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    @Override // wn0
    public final int o1() {
        return 0;
    }

    @Override // y4f
    public final String[] v() {
        return b;
    }

    @Override // dv2
    public final Object x(iq2 iq2Var) {
        return new ac6((kgg) iq2Var.a(kgg.class), (kc4) iq2Var.a(kc4.class));
    }

    @Override // wn0
    public final int y0() {
        return 0;
    }

    @Override // qig
    public final alg zzb(Class cls) {
        if (!jcg.class.isAssignableFrom(cls)) {
            no6.j("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (alg) jcg.h(cls.asSubclass(jcg.class)).d(3);
        } catch (Exception e2) {
            mvd.h("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    @Override // qig
    public final boolean zzc(Class cls) {
        return jcg.class.isAssignableFrom(cls);
    }
}
